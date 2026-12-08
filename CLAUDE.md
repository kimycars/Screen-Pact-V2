# ScrollBan (antes ScreenPact): reglas del proyecto

App Android (Kotlin + Jetpack Compose): el reto de soltar el móvil con tus amigos o tu pareja, donde
solo ellos pueden darte más tiempo. El 28-10-2026 cambiaron el nombre (ScreenPact pasa a ScrollBan),
el posicionamiento y las funciones previstas (grupos, retos, tiempo ganado, pacto mixto con iPhone,
servidor en Supabase). El 05-11-2026 se renombró todo a ScrollBan (se escribe así, con B mayúscula; en direcciones e identificadores, `scrollban`): paquete `com.scrollban.app`, enlaces `scrollban://` y web `kimycars.com/scrollban`. Los enlaces antiguos (`screenpact://`, `/screenpact/…`) se siguen aceptando y la web redirige. Quedan con el nombre viejo a propósito, porque cambiarlos borraría datos o rompería pactos: los nombres de almacenamiento de la app (`screenpact.db`, `screenpact_*`), la etiqueta `screenpact-unlock:` de `PactKeys` y `pacto-ios.js`, las rutas del Blob (`sp-stats/`, `sp-licenses/`…), los ficheros de `Documents\claves` y la carpeta local del repo. Ver `Brand.kt`.
Antes de tocar producto, marca o precios, lee `docs/PRODUCTO.md` (sección 0: decisiones vigentes).
`docs/screenpact-resumen.html` es de la etapa ScreenPact y está desfasado. El plan de lanzamiento vigente (solo APK, sin Google Play) está en `docs/LANZAMIENTO.md`.

## Sistema de diseño: nada escrito a mano

- Todos los valores de diseño salen de `app/src/main/kotlin/com/scrollban/app/ui/theme/`:
  - `Theme.kt`: colores (`Sp.Tinta`, `Sp.Llave`…) y tipografía (`MaterialTheme.typography.*`).
  - `Tokens.kt`: espaciado (`Space`), tamaños (`Sizes`), trazos (`Strokes`), formas (`Shapes`) y estilos de la llave (`TextStyles`).
- Fuera de `ui/theme` no se escribe ningún número con `.dp`/`.sp` ni ningún `Color(0x…)`. La tarea de Gradle `checkDesignTokens` corre antes de cada build y lo hace fallar si pasa.
- Si falta un valor, se añade a `Tokens.kt` con un nombre que diga para qué sirve. No se añaden valores intermedios a la escala de `Space` sin motivo.
- La interfaz se construye con las piezas de `ui/components/Components.kt` (`PrimaryButton`, `OutlineButton`, `QuietButton`, `ChipButton`, `CardButton`, `IconAction`, `SpCard`, `ScreenTitle`, `BackButton`, `LogoTile`, `Avatar`, `UsageBar`, `SpTextField`, `CodeInput`, `PermissionCard`). Antes de escribir un botón, una tarjeta o un campo, usa la pieza que ya existe.
- Algo nuevo que se vaya a usar en más de un sitio nace como pieza compartida en `ui/components` (o en `ui/common` si lleva lógica, como `FriendCodeDialog` o `PermissionCards`).
- Si al tocar un fichero encuentras algo duplicado o hecho a mano, unifícalo en el mismo cambio.

## Reglas de producto que el código debe respetar

- Endurecer es libre, aflojar pide llave: añadir apps, bajar límites y reactivar son libres; subir límites, pausar, quitar apps y romper pactos piden la llave de un amigo (`FriendCodeDialog`).
- La única fuente de verdad para decidir si una llave vale es `data/FriendCodes.kt`. Vale la llave de un amigo con pacto o la de un grupo de 3 o más (24 h después de entrar en él). Salir de un grupo pide llave, como romper un pacto.
- Los pactos se sellan solo en `data/Pairing.kt` (en persona por QR o a distancia por enlace). Las llaves salen de Diffie-Hellman (`data/crypto/PactKeys.kt`): ni el QR ni el enlace llevan nada secreto. No se acepta una invitación propia ni una creada en el mismo móvil (apps clonadas), y un pacto a distancia espera siempre 24 h antes de poder dar llaves, aunque sea el primero. Un pacto con iPhone (la otra mitad la hace la página web `kimycars.com/scrollban/iphone`, con las mismas cuentas en `scrollban/pacto-ios.js` de la web) espera siempre 24 h, también en persona. Si se cambia `PactKeys.derive` o `PairingPayload`, hay que cambiar también `pacto-ios.js`.
- Las trampas se detectan en `util/TamperGuard.kt`. No añadir caminos que se salten ninguna de las dos cosas.
- Privacidad: los datos de la persona no salen del móvil salvo lo que ella active. Las conexiones a Internet son:
  - Estadísticas anónimas de `data/Stats.kt` (encendidas en la bienvenida, se apagan en Ajustes). La versión de pruebas y el emulador no mandan nada; las instalaciones internas de Kimy se filtran en el panel con `lib/scrollban-internos.js` de la web (si Kimy reinstala, su id nuevo se añade ahí).
  - Renovación de la licencia de Pro en `data/Pro.kt` (manda solo el id de licencia).
  - Aviso de versión nueva en `data/Updates.kt` (desde el 12-11-2026): lee una vez al día `kimycars.com/scrollban/version.json` y no manda nada. Desde la 1.0.2 (13-11-2026), «Actualizar» descarga el APK y lo instala desde la app (`data/SelfUpdate.kt`, `services/UpdateReceiver.kt`, permiso `REQUEST_INSTALL_PACKAGES`); Android pide confirmar y una notificación invita a reabrirla. Al publicar un APK nuevo: subir `versionCode`/`versionName` en `app/build.gradle.kts`, compilar el release, comprobar la firma, copiarlo a `scrollban/scrollban.apk` de la web, cambiar `versionCode` y `versionName` en `scrollban/version.json` (con sus campos `url` y `apk`) y la versión y el tamaño de `scrollban/instalar/`, desplegar y comprobar que el APK servido es el mismo (sha256).
  - Mensajes de Kimy a la gente (desde el 09-12-2026, entra con la 1.0.5): viajan en la lista `mensajes` del mismo `scrollban/version.json`, así que no hay conexión nueva ni se manda nada. `data/Messages.kt` decide en el móvil a quién se enseña (por id de estadísticas, plan, versión o fecha) y `ui/common/MessageDialog.kt` lo enseña una sola vez en Hoy. Formato de cada mensaje en el comentario de `Messages.kt`. Para elegir personas, los ids salen de `sp-stats/{día}/{sid}.json` del Blob. Antes de mandar uno a todos, probarlo con `"soloPruebas": true` en la versión de pruebas.
  - Ranking con amigos en Supabase (`data/cloud/`, desde el 05-11-2026): apagado de inicio. Desde la 1.0.1 (13-11-2026) se ofrece en un paso de la bienvenida y en Juntos, pero solo se enciende si la persona pulsa Activar: es su consentimiento, así que nunca puede venir encendido por defecto (Kimy lo pidió y se descartó por eso). Si se activa, suben los minutos por día de las apps con límite, las llaves usadas, la media de antes y el reto, y solo los ve la gente con la que hay pacto o grupo. Nunca suben nombres ni llaves en claro: en los grupos de 3 o más, el nombre y el id de instalación suben cifrados con el secreto del grupo, y el secreto viaja cifrado con la clave del pacto (`data/crypto/GroupKeys.kt`). Foto de perfil (desde la 1.0.4, 23-11-2026; Kimy eligió que viaje a los amigos): se elige en Ajustes y, con el ranking encendido, sube cifrada una vez por pacto y por grupo con una clave que sale del pacto o del secreto del grupo (`data/cloud/Photos.kt`, `GroupKeys.sealPhoto*`); el servidor no puede verla. Apagarlo borra todo del servidor. `data/cloud/Cloud.kt` es la única conexión con Supabase y la estructura del servidor está en `supabase/schema.sql`.
  Cualquier dato nuevo que se quiera enviar pasa por uno de esos sitios, se añade a la política de privacidad (kimycars.com/scrollban/privacidad, en la web de kimycars) y se habla antes con Kimy. La política se actualizó el 06-11-2026 con el ranking, los grupos cifrados, el pacto con iPhone y la referencia de compra (Supabase está en Irlanda, región eu-west-1).
- Precios: `data/Plans.kt` es la fuente dentro de la app; la landing y `docs/PRODUCTO.md` llevan los mismos.
- Pro: `data/Pro.kt` es la única fuente de verdad (`Pro.isPro`, `rememberIsPro()` en la interfaz). Las licencias las firma el servidor de kimycars.com (`api/scrollban-license.js`, que atiende también el webhook de Stripe con `lib/scrollban-webhook.js`, y `lib/scrollban-license.js`) con la clave privada de `Documents\claves\screenpact-license-private.pem`; la app solo lleva la pública. Las variables de Stripe de ScrollBan en Vercel llevan prefijo propio (`SCROLLBAN_STRIPE_SECRET_KEY`, `SCROLLBAN_STRIPE_WEBHOOK_SECRET`, `SCROLLBAN_LICENSE_PRIVATE_KEY`) porque `STRIPE_SECRET_KEY` ya es del cobro de webs de clientes (`api/pago.js`). Esas dos son las del modo real; `SCROLLBAN_STRIPE_TEST_SECRET_KEY` y `SCROLLBAN_STRIPE_TEST_WEBHOOK_SECRET` permiten seguir probando con el modo de prueba, que usa la versión de pruebas de la app (`Plans.kt`: `TEST_LINKS` en debug, `LIVE_LINKS` en release). En la versión de pruebas hay un interruptor "Pro de prueba" en Ajustes.
- Base de datos: cada cambio de estructura sube la versión de `AppDatabase` y lleva su `Migration`. Nunca `fallbackToDestructiveMigration`: borraría los pactos de la gente al actualizar.

## Commit y despliegue (Kimy, 05-11-2026)

Commit y push a GitHub (`origin main`) cada vez que se termina algo, sin preguntar. Mientras ScrollBan esté en pruebas y sin usuarios, lo de ScrollBan en la web de kimycars (`scrollban/`, `api/scrollban-*`, `lib/scrollban-*`) también se despliega sin esperar a Kimy (`npx vercel --prod --yes` en `Documentsweb kimy cars`; Kimy, 05-11-2026). Lo que se ejecuta en Supabase se guarda también en `supabase/schema.sql` en el mismo commit.

## Compilar

```bash
export JAVA_HOME="/c/Program Files/Eclipse Adoptium/jdk-17.0.18.8-hotspot"
./gradlew assembleDebug     # pruebas: app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease   # publicar: app/build/outputs/apk/release/app-release.apk (firmado)
```

- El release se firma con la clave fija de `C:\Users\Usuario\Documents\claves\screenpact-release.jks` (contraseñas en `screenpact-keystore.properties`, en la misma carpeta, fuera del repo). Perder esa clave = no poder actualizar la app nunca más: hay que tener copia de la carpeta `claves`.
- Instala siempre APK compilados en este PC: los de GitHub Actions se firman con una clave aleatoria y no se pueden actualizar encima.

## Norte (panel de proyectos de Kimy, 22-11-2026)

Cada correo preparado (con destinatario, asunto y cuerpo completos), cada decisión que espera a Kimy y cada entrega terminada que tenga que revisar se deja también en su bandeja de Norte (`norte_dejar`), además del `.md` si lo hay. Las tareas de ScrollBan en Norte se mantienen al día con `norte_tarea`. Nunca se ponen licencias ni claves en el cuerpo: se pone la ruta del fichero.
