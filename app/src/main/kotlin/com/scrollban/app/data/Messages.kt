package com.scrollban.app.data

import android.content.Context
import com.scrollban.app.BuildConfig
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate

/**
 * Mensajes de Kimy a la gente que usa la app (pedir una opinión, avisar de algo, invitar a una
 * encuesta). Llegan dentro de kimycars.com/scrollban/version.json, en la lista "mensajes", con la
 * misma lectura diaria de [Updates]: no hay conexión nueva y la app no manda nada. A quién va cada
 * mensaje se decide aquí, en el móvil, comparando con lo que el móvil ya sabe.
 *
 * Cada mensaje es un objeto con:
 * - "id" (obligatorio, único): cada id se enseña una sola vez.
 * - "titulo" y "texto" (obligatorios).
 * - "boton" y "enlace" (opcionales, van juntos): el botón abre el enlace, solo https.
 * - "para": lista de ids de estadísticas (los del panel). Si está, solo lo ven esas instalaciones.
 * - "soloPro" / "soloGratis": true para filtrar por plan.
 * - "desdeVersion" / "hastaVersion": versionCode mínimo y máximo.
 * - "hasta": fecha "AAAA-MM-DD"; a partir del día siguiente ya no se enseña.
 * - "soloPruebas": true para verlo solo en la versión de pruebas antes de mandarlo a todos.
 *
 * Una instalación con las estadísticas apagadas no tiene id, así que nunca recibe mensajes con "para".
 */
object Messages {
    private const val PREFS = "scrollban_messages"
    private const val KEY_LIST = "list"
    private const val KEY_SEEN = "seen"

    data class Message(val id: String, val title: String, val text: String, val button: String?, val link: String?)

    private fun prefs(context: Context) = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    /** Guarda la lista que trae version.json (o la borra si ya no hay ninguna). */
    internal fun store(context: Context, list: JSONArray?) {
        prefs(context).edit().apply {
            if (list == null || list.length() == 0) remove(KEY_LIST) else putString(KEY_LIST, list.toString())
        }.apply()
    }

    /** El primer mensaje que toca enseñar en este móvil, o null. */
    fun pending(context: Context): Message? {
        val raw = prefs(context).getString(KEY_LIST, null) ?: return null
        val list = runCatching { JSONArray(raw) }.getOrNull() ?: return null
        val seen = prefs(context).getStringSet(KEY_SEEN, emptySet()).orEmpty()
        for (i in 0 until list.length()) {
            val m = list.optJSONObject(i) ?: continue
            val message = parse(m) ?: continue
            if (message.id !in seen && isForThisPhone(context, m)) return message
        }
        return null
    }

    /** Se cerró o se pulsó el botón: no se vuelve a enseñar. */
    fun markSeen(context: Context, id: String) {
        val p = prefs(context)
        p.edit().putStringSet(KEY_SEEN, p.getStringSet(KEY_SEEN, emptySet()).orEmpty() + id).apply()
    }

    private fun parse(m: JSONObject): Message? {
        val id = m.optString("id").takeIf { it.isNotBlank() } ?: return null
        val title = m.optString("titulo").takeIf { it.isNotBlank() } ?: return null
        val text = m.optString("texto").takeIf { it.isNotBlank() } ?: return null
        val link = m.optString("enlace").takeIf { it.startsWith("https://") }
        val button = m.optString("boton").takeIf { it.isNotBlank() && link != null }
        return Message(id, title, text, button, if (button != null) link else null)
    }

    private fun isForThisPhone(context: Context, m: JSONObject): Boolean {
        if (m.optBoolean("soloPruebas") && !BuildConfig.DEBUG) return false
        val code = BuildConfig.VERSION_CODE
        if (m.has("desdeVersion") && code < m.optInt("desdeVersion")) return false
        if (m.has("hastaVersion") && code > m.optInt("hastaVersion")) return false
        m.optString("hasta").takeIf { it.isNotBlank() }?.let { date ->
            val last = runCatching { LocalDate.parse(date) }.getOrNull() ?: return false
            if (LocalDate.now().isAfter(last)) return false
        }
        val isPro = Pro.isPro(context)
        if (m.optBoolean("soloPro") && !isPro) return false
        if (m.optBoolean("soloGratis") && isPro) return false
        m.optJSONArray("para")?.let { ids ->
            val mine = Stats.currentId(context) ?: return false
            if ((0 until ids.length()).none { ids.optString(it) == mine }) return false
        }
        return true
    }
}
