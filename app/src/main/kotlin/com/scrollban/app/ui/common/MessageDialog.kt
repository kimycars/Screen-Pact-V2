package com.scrollban.app.ui.common

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.scrollban.app.data.Messages
import com.scrollban.app.ui.theme.Sb
import com.scrollban.app.util.openUrl

/**
 * Un mensaje de Kimy ([Messages]). Se enseña una sola vez: al pulsar el botón o al cerrarlo
 * queda visto. Si no trae botón, solo se puede cerrar.
 */
@Composable
fun MessageDialog(message: Messages.Message, onDone: () -> Unit) {
    val context = LocalContext.current
    val close = { Messages.markSeen(context, message.id); onDone() }
    AlertDialog(
        onDismissRequest = close,
        title = { Text(message.title) },
        text = { Text(message.text, color = Sb.TextoSuave) },
        confirmButton = {
            if (message.button != null && message.link != null) {
                TextButton(onClick = { close(); openUrl(context, message.link) }) { Text(message.button) }
            } else {
                TextButton(onClick = close) { Text("Entendido") }
            }
        },
        dismissButton = if (message.button != null) {
            { TextButton(onClick = close) { Text("Ahora no", color = Sb.TextoSuave) } }
        } else null
    )
}
