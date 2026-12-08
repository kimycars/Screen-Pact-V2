# ScrollBan: plan de lanzamiento

Rehecho el 09-11-2026. Sustituye al plan de la etapa ScreenPact (queda en el historial de git). Las fechas son orientativas: lo único que lleva calendario es lo que depende de otras personas.

## Decisión de distribución (Kimy, 09-11-2026)

Google Play queda fuera hasta nuevo aviso. Quien vende en la UE se declara comerciante y su dirección sale en la ficha, y Kimy no tiene más dirección que la de su casa. ScrollBan se distribuye como APK.

Ventaja: Pro se sigue cobrando con Stripe, sin la comisión ni la obligación de usar el sistema de pagos de Google.

Si algún día se vuelve a Play: una dirección virtual o un apartado postal podrían resolver lo del domicilio. Falta comprobar que Google los acepta.

Confirmado el 08-12-2026: las tiendas (Play y App Store) esperan hasta que los otros negocios paguen una domiciliación. Mientras, la web sigue con el APK como botón principal para Android, y se añade una lista de espera («Avísame cuando llegue») para iPhone y para quien prefiera esperar a Google Play. Guardar correos es un dato nuevo: antes de publicarla, Kimy aprueba el texto de privacidad. Pendiente de construir.

## Dónde se descarga

| Sitio | Para qué | Estado |
|---|---|---|
| `kimycars.com/scrollban` (APK directo) | Canal principal; a él apuntan todos los enlaces | Falta el botón y el fichero |
| Uptodown | Tienda de APK de empresa española, con consola de desarrolladores gratuita | Falta comprobar sus requisitos dentro de la consola |
| Zapstore | Público pequeño, pero Kimy ya lo usa con Vestiarium | Pendiente |

Product Hunt, G2 y los directorios de SaaS o IA no encajan (app de consumo, en español y sin tienda oficial). De directorios, solo AlternativeTo, como alternativa a Opal y a StayFree.

## El problema real: instalar un APK

Cada paso es un sitio donde se pierde gente: descargar, aviso del navegador, permitir orígenes desconocidos, aviso de Play Protect, instalar y, en Android 13 o superior, «Permitir ajustes restringidos» antes de poder dar los permisos que la app necesita.

Respuesta: **instalar con el amigo delante.** ScrollBan necesita a otra persona, así que el momento natural es en persona. Quien ya la tiene se la pasa por Quick Share o enseña el QR de descarga, le ayuda con los permisos y sellan el pacto por QR en ese momento (en persona no hay espera de 24 h). Toda la comunicación empuja a esto: «instaládla juntos».

Objeción esperada, «¿por qué no está en Play?». Respuesta honesta y corta en la web: lo hace un chaval de 17 años solo y Play obliga a publicar la dirección de casa. Además, la huella de la firma publicada para comprobar que el APK es el bueno.

## Riesgo: verificación de desarrolladores de Android (2027)

Google exige desde el 30-09-2026 en Brasil, Indonesia, Singapur y Tailandia que las apps vengan de un desarrollador verificado, y lo extenderá a todo el mundo en 2027. No hay fecha para España.

Sin verificar, instalar o actualizar pedirá activar el modo desarrollador, reiniciar y esperar un día: para este público equivale a no instalar. Con desarrollador verificado, la persona no nota ningún cambio.

Salida prevista: cuenta Full Distribution en la Android Developer Console, sin publicar en Play. Cuesta 25 $ una vez y pide documento de identidad y justificante de domicilio. Se registra `com.scrollban.app` con la huella de la firma.

Sin confirmar en la documentación de Google: si esa dirección se hace pública y si hay edad mínima. La cuenta gratuita limitada no sirve (entre 20 y 50 dispositivos; la documentación se contradice). Hacerlo antes de que llegue a España, con los primeros ingresos.

## Fases

### 0. Dejarlo listo (ahora)

Código y web (horas, Claude):
- Aviso de versión nueva dentro de la app. Sin Play no hay actualizaciones automáticas: hoy, un fallo publicado se queda para siempre. Es una conexión nueva, así que necesita el visto bueno de Kimy y una línea en la política de privacidad.
- La landing pasa de «Apúntame» a «Descargar». Se corrige la pregunta frecuente de dónde se descarga.
- Página `/scrollban/instalar`: pasos con capturas, ajustes restringidos, marcas conflictivas y huella de la firma.
- La página del pacto a distancia lleva a la descarga directa y explica que hay que volver al enlace.
- APK release 1.0.0 subido a la web.

Kimy:
- Compra real de comprobación (ver `docs/STRIPE.md`).
- Prueba en dos móviles reales, con al menos una marca distinta (Samsung o Xiaomi).
- Cuentas de ScrollBan en Instagram y TikTok.
- Grupo de Telegram para la beta.

### 1. Beta con gente conocida (unas 2 semanas)

10-15 parejas o grupos que se conozcan. Mensaje personal, sin publicar nada. Kimy instala con los primeros en persona y apunta dónde se atascan.

Pasa de fase si más del 50 % tiene un pacto activo a los 7 días y no queda ningún fallo grave abierto. Se recogen testimonios con permiso y una grabación de pantalla real.

### 2. Lanzamiento suave (principios de diciembre)

Descarga abierta, Uptodown, Zapstore, AlternativeTo y una publicación honesta en Reddit (r/nosurf, r/digitalminimalism), pidiendo opiniones y no votos. Publicaciones de Kimy en sus redes.

### 3. Reto de enero (el empujón grande)

En enero mucha gente se propone usar menos el móvil. «Enero sin scroll»: un reto con fecha, con la función de retos que ya existe, para hacer con tu grupo.

- Colaboraciones con quien ya le habla a este público; es el canal elegido en `docs/PRODUCTO.md`.
- Prensa de Android y tecnología en español. Ángulo: un chaval de 17 años que hace la app porque el móvil le robaba horas.

## Qué se mide

Con las estadísticas anónimas y el panel de `/admin`:
- Bienvenidas completadas.
- Pactos sellados (objetivo 40 % de los que instalan).
- Pactos activos a los 7 días (objetivo 30 %).
- Fallos de permisos por marca.
- Compras de Pro.

El objetivo de 500 instalaciones en 90 días se fijó pensando en una tienda. Con APK será más difícil; se revisa con los datos de la beta.

## Lo que no se hace

- Anuncios de pago: gasto cero hasta que haya ingresos.
- Abrir la descarga antes de que la instalación esté probada en dos marcas.
- Pedir valoraciones en directorios sin usuarios reales.

## Pendiente legal

Antes de abrir las ventas al público hay que aclarar quién figura como titular y qué domicilio aparece. El aviso legal de kimycars.com solo dice «Kimy», y la ley española de servicios de internet (LSSI) pide nombre, domicilio y NIF a quien vende por una web. Es el mismo problema de la dirección que con Play, y conviene consultarlo con alguien que sepa (gestoría) junto con el titular de la cuenta de Stripe.

## Estado del código (12-11-2026)

Fase 0 de código terminada y desplegada:
- Aviso de versión nueva en la app (`data/Updates.kt`, tarjeta en Hoy), probado en el emulador: sale con una versión más nueva, «Ahora no» la quita y la lectura real de `version.json` funciona.
- APK release 1.0.0 en `kimycars.com/scrollban/scrollban.apk` (firma comprobada, se descarga como ScrollBan.apk, sin caché) y `scrollban/version.json`.
- Página `kimycars.com/scrollban/instalar`: paso a paso, por qué no está en Play, actualizaciones, huella de la firma, QR si se abre desde el ordenador.
- Landing: botones «Descargar», sin lista de espera, preguntas de descarga, iPhone y datos al día, grupos y ranking en Gratis.
- Página del pacto a distancia: lleva a instalar.
- Política de privacidad con el aviso de versión nueva (12-11-2026).

Cómo publicar una versión nueva: ver la regla en `CLAUDE.md` (Privacidad, aviso de versión nueva).

Queda de Kimy: compra real de comprobación, prueba con dos móviles de marcas distintas, Uptodown y Zapstore, cuentas de redes, grupo de Telegram y la consulta legal.

## Idea en marcha: Empantallados (18-11-2026)

Empantallados (plataforma para padres sobre educación digital, de Fomento de Centros de Enseñanza) grabó una docuserie con Kimy en su colegio. En el preestreno contaron que tienen un premio de Orange y acuerdos con Orange y la Universidad Villanueva (dicho por ellos, sin comprobar).

Plan acordado con Kimy:
1. Correo corto: agradecer la docuserie, presentar ScrollBan y ofrecer que su equipo la pruebe. Sin precio.
2. Su equipo la usa dos o tres semanas con Pro regalado. Las licencias se firman a mano como la de Kimy (ver `docs/STRIPE.md`) mientras no haya códigos canjeables.
3. Si les convence: piloto de un trimestre en 2 o 3 colegios de su red, con resultados medidos (ideal con Villanueva). Se presenta como programa, no como pack de licencias. Rango orientativo de 1.000 a 3.000 euros, o gratis a cambio de visibilidad.

Decisiones:
- Kimy no va a los colegios. La instalación se explica con un vídeo grabado en el emulador (más un trozo grabado en su Xiaomi para los ajustes restringidos) y una ficha para el profesor. El vídeo va también en `/scrollban/instalar`.
- Antes del piloto en colegios: códigos de licencia canjeables, etiqueta de programa en las estadísticas (dato nuevo, pasa por la política de privacidad), autorización de los padres para menores de 14 y resolver quién factura.
- Límite a contar desde el principio: ScrollBan solo funciona en Android; con iPhone solo se hace la otra mitad del pacto.

Estado (19-11-2026): correo enviado. Les interesa, pero no podrán probarla hasta después de Navidad. Su móvil de empresa es un iPhone, así que harán falta un Android (de alguien del equipo o de un hijo) y el iPhone como quien da las llaves. Se les mandan ya dos licencias de por vida (no caducan). En enero, si no han escrito, Kimy les pregunta qué tal.
