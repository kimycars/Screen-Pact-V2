# ScrollBan en redes: investigación y tres propuestas

Hecho el 08-12-2026 a petición de Kimy. Pendiente de que elija propuesta. Nada de esto se ha publicado ni se ha abierto ninguna cuenta.

Contexto que condiciona todo: Kimy no quería cuentas propias de Instagram o TikTok (lo intentó con Kimycars y con Vestiarium sin resultado) y la estrategia de crecimiento aprobada (`CRECIMIENTO.md`) prioriza las colaboraciones. Este documento revisa esa decisión con datos, no la da por cambiada.

## 1. Lo que ya sabemos en casa

**Vestiarium probó redes y fracasó** (`vestiarium/docs/CRECIMIENTO.md`): 49 vídeos en TikTok e Instagram entre agosto y septiembre, 2,78 s de visionado medio, cero comentarios, 2.839 visualizaciones en Instagram para 1 clic. Eran vídeos de marca animados por código (Remotion), publicados de forma automática en cuentas nuevas. Los mensajes directos a influencers dieron 1 respuesta de unos 20.

Lectura: el fallo no fue la herramienta. Fue el tipo de pieza. Un vídeo animado de marca se ve como un anuncio, y en 2-3 segundos la gente pasa. Nada en esos vídeos mostraba a una persona, un número real ni una historia.

**Lo que sí sabemos hacer bien** (proyectos de vídeo de Kimy):

- `btcconsulting360/investigacion-video/` (copia de `investigacion-video-epico`): ocho estudios de cine, montaje y títulos, con síntesis aplicables. Útil para piezas de marca largas, no para TikTok. Lo que sí sirve en corto: abrir con algo que pare, una frase = un plano, el texto susurra (fundido, sin rebotes), ningún fotograma quieto, un solo color de acento con significado, revisar fotograma a fotograma antes de entregar.
- `remotion-studio` y las reglas de los shorts de WOB: subtítulos encima de cada recurso, un recurso nuevo cada 2-4 s, nunca el mismo elemento dos veces, zonas seguras.
- Herramientas que ya funcionan en este PC: Remotion (con la gráfica, `--gl=angle`), HyperFrames y la skill `brag`, FFmpeg con NVENC, la skill `watch` (yt-dlp + fotogramas + transcripción) para estudiar vídeos ajenos, y la búsqueda de stock de Pexels sin repetir.

## 2. Lo que dice fuera (vídeos vistos y páginas leídas)

Casos con números. Todos los da el propio interesado, ninguno está auditado:

- **Puff Count** (app para dejar el vapeo, el caso más parecido a ScrollBan). Su creador cuenta en una entrevista ([vídeo](https://www.youtube.com/watch?v=6-90uqGV1yo)) que llegó a casi 300.000 descargas solo con TikTok orgánico, sin anuncios. Su segundo vídeo tuvo 80.000 vistas y unas 3.000 descargas. Un vídeo grabado en su piso en 30 segundos con una tendencia: 1,5 millones de vistas y unas 8.000 descargas. Una entrevista en la calle («¿cuántas caladas le das al día?» y luego enseñar el número real): 5,8 millones y número 1 en su categoría.
  - Su método: buscar en TikTok la palabra del problema («quit vaping»), ordenar por más gustados de siempre, copiar a una hoja los 20-50 mejores y estudiar gancho, historia y llamada a la acción. Publicar al menos uno al día. Usar comentarios como ideas para el siguiente vídeo. Hashtags del tema, porque TikTok funciona como buscador y los vídeos viejos siguen trayendo visitas.
  - Dato clave: solo un 20 % entra al perfil y pulsa el enlace. El resto busca la app por su nombre. Para ScrollBan, que no está en tiendas, buscar «ScrollBan» en Google tiene que llevar a la web.
- **Carruseles de fotos en TikTok** ([vídeo con siete formatos](https://www.youtube.com/watch?v=mpb9c_Mit1k)): baratos de producir y con alcance alto para apps. Formatos: cuadrícula, infografía con estilo propio, historia del creador, lista, hueco de curiosidad («Esto me contestó después de...»), apoyarse en un experto («lo que me dijo mi profesor...»), transformación (antes y después). Aviso del autor: TikTok castiga las imágenes demasiado parecidas a otras, así que tienen que ser propias. Lo vende una herramienta de pago.
- **Carruseles automatizados** ([Postiz](https://postiz.com/blog/automate-tiktok-slideshow-marketing-ai-agents-postiz)): 3 diapositivas (gancho, valor, cierre), 3 publicaciones al día, menos de 5 hashtags. Publican con un móvil controlado por ordenador para que TikTok no lo detecte. Eso es saltarse las normas de la plataforma: no lo haremos.
- **Apps de tiempo de pantalla**: one sec despegó con una simple grabación de pantalla que se hizo viral en Twitter ([RevenueCat](https://www.revenuecat.com/blog/growth/frederik-riedel-expected-12-his-app-cut-screen-time-by-57.md)). Brainrot creció con vídeos diarios de su creador contando cómo la construía ([Starter Story](https://www.starterstory.com/businesses/brainrot-screen-time-control/growth-channels)). Una agencia de creadores recomienda enseñar momentos concretos (estudiar sin mirar el móvil, cortar el scroll de la noche) y reírse de la ironía de anunciar una app para dejar el móvil en el móvil ([8x](https://www.8x.social/en/blog/ugc-for-focus-apps-how-to-market-less-screen-time-on-tiktok); vende ese servicio).
- **Persona frente a animación**: una agencia dice que los vídeos con «el móvil en la mano» funcionan mejor que la grabación de pantalla sola, y que casi la mitad de sus mejores vídeos empiezan con «Odio ___» ([Airbridge](https://www.airbridge.io/en/blog/cracking-the-first-10-000-app-installs-using-tiktok); también vende).
- **Hacer vídeos con Claude** ([HyperFrames + Claude](https://www.youtube.com/watch?v=CvH-kvhToNA), [cortos animados con Claude](https://www.youtube.com/watch?v=SHzo1TJgKqM)):
  - Estudiar referencias primero: capturas para tipografía y color, y el vídeo entero para el movimiento, con un desglose escena a escena.
  - Por cada escena, proponer cuatro opciones visuales y elegir antes de generar.
  - Construir escena a escena, con una prueba de 5 segundos antes del render largo.
  - Medir, no solo mirar: en seis cortos de 1,6 a 32 millones de vistas, la cámara casi nunca se paraba (2 % de fotogramas quietos como mucho, ninguna pausa de más de un tercio de segundo). Lo que se ve sigue a lo que se oye. Todos abren con una afirmación rara y concreta. Comparando los 10 cortos con más vistas de un canal con otros 10, el ritmo (3,7 palabras por segundo) y la duración eran iguales: lo que separaba los éxitos era la primera frase.
  - Las mediciones pillaron un fallo que en las capturas no se veía (los efectos se habían congelado tras el primer fotograma).
- **Ganchos** ([dev.to](https://dev.to/urgrue/the-first-15-seconds-decide-your-video-heres-how-to-make-claude-write-them-5d71)): un gancho hace una de tres cosas: abre una pregunta, contradice algo que se da por cierto o pone algo en juego. Prohibido «En este vídeo...». Escribir tres ganchos con mecanismos distintos y elegir uno.

## 3. Cómo haremos los vídeos (reglas de la casa)

1. **Investigar antes de hacer.** Para cada formato, buscar en TikTok «tiempo de pantalla», «dejar el móvil», «adicción al móvil», «screen time», ordenar por más gustados, y estudiar los 20 mejores con `watch`. Guardar lo aprendido aquí.
2. **La primera frase lo es todo.** Concreta y rara, con un número o una situación real («Mi novia tiene la llave de mi Instagram»). Texto en pantalla, voz y primera imagen dicen lo mismo en el primer segundo.
3. **Personas y números reales, nada de anuncio animado.** Manos, móvil, la cara si Kimy quiere, capturas reales de tiempo de pantalla. La animación por código solo para remates (el contador de minutos, la llave), nunca como pieza entera.
4. **Nada quieto.** Un cambio en pantalla cada 2-3 s en vídeo, y lo que se ve sigue a lo que se dice.
5. **Subtítulos siempre**, palabra a palabra para TikTok y Reels, blanco con borde oscuro, en la zona segura.
6. **Medir el borrador** con una prueba de 5 s, una hoja de contactos y la revisión fotograma a fotograma antes de dar nada por hecho.
7. **Una música distinta por vídeo** en cada tanda.
8. **Llamada a la acción con el nombre**, no con «enlace en la bio»: «busca ScrollBan».
9. **Publicar a mano.** Nada de bots ni de trucos para engañar a la plataforma.
10. **Cifras honestas.** Nunca inventar testimonios, horas ni resultados. Si sale el tiempo de pantalla de alguien, es real y con su permiso.

## 4. Tres propuestas

### A. «La llave»: el reto real de Kimy y su amigo

Una serie en cuenta propia que cuenta un reto de verdad: Kimy y su amigo sellan el pacto y durante 30 días se piden minutos el uno al otro. Momentos que dan para vídeo: pedir 10 minutos más y que te digan que no, el número del domingo, quién va ganando, la recaída.

- **Formato:** vídeo con el móvil en la mano y capturas reales. Cara opcional: con manos, voz y pantallas también funciona. Claude monta, subtitula y pone los remates (contador, llave).
- **Ritmo:** 1 al día del 27-12 al 31-01, coincidiendo con «Enero sin scroll».
- **Tiempo de Kimy:** unos 20-30 minutos al día (grabar 2-3 tomas y publicar), más la paciencia del amigo.
- **Por qué podría funcionar:** es el patrón de Puff Count y de Brainrot. Persona real, problema real y número real. El gancho de ScrollBan («solo tu amigo puede darte más tiempo») ya es una historia.
- **Riesgo:** depende de que el amigo se preste a salir (aunque sea de espaldas) y de la constancia de Kimy. Es la que más tiempo pide.

### B. Carruseles de fotos hechos por Claude

Cuenta propia de TikTok e Instagram solo con carruseles, que Claude prepara en tandas semanales y Kimy publica a mano con un sonido de moda.

- **Formatos:** hueco de curiosidad («Le pedí 15 minutos a mi novio. Esto me contestó»), transformación (tiempo de pantalla antes y después, con capturas reales), lista («5 cosas que hice en enero en vez de scrollear») e infografía con estilo propio (qué hace el scroll a tu atención, con fuente). Fotos propias o hechas para la ocasión, nunca de bancos repetidos.
- **Ritmo:** 1-2 al día durante 3 semanas de prueba.
- **Tiempo de Kimy:** unos 10 minutos al día.
- **Por qué podría funcionar:** es el formato barato que más usan ahora las apps pequeñas, y lo puedo producir casi entero.
- **Riesgo:** se parece a lo que falló en Vestiarium (cuenta nueva sin personas). Diferencias: formato nativo de la plataforma, ganchos sacados de los más gustados del tema y textos que parecen de una persona, no de una marca. Por eso va con regla de parada.

### C. Sin cuenta propia: que lo cuenten otros

Ninguna cuenta nuestra. Se prepara un kit «Enero sin scroll» para creadores y medios (Empantallados, cuentas de bienestar digital, de parejas y de estudiantes). El kit lleva la idea del vídeo, tres ganchos, códigos de Pro para ellos y sus seguidores, y la imagen final del reto que genera la app. Las imágenes para compartir que ya están en la lista (podio, días del reto, tiempo recuperado) hacen de canal: cada persona que comparte su resultado es un anuncio.

- **Ritmo:** correos en la segunda quincena de diciembre (ya está en la tarea 19 de Norte), y las imágenes para compartir antes del 27-12.
- **Tiempo de Kimy:** revisar y enviar correos; el contenido lo hacen otros.
- **Por qué podría funcionar:** es lo ya aprobado y no depende de crecer una cuenta desde cero.
- **Riesgo:** depende de que contesten. En Vestiarium, 1 de 20 por mensaje directo. Por correo, corto y con un reto con fecha debería ir mejor, pero no hay datos.

### Recomendación

C se hace sí o sí: ya está aprobada y las imágenes para compartir sirven a las tres. Encima, A frente a B:

- Si Kimy y su amigo se prestan a salir, aunque sea sin cara, **A**. Es lo que más se parece a los casos que funcionaron.
- Si no, **B**, como prueba de 3 semanas con regla de parada.

**Regla de parada para A o B:** si tras 21 publicaciones ninguna pasa de 5.000 vistas y la página de descarga no recibe visitas desde TikTok, se cierra la cuenta y se vuelve solo a C. Para medirlo, los vídeos dirigen a una dirección propia (por ejemplo `kimycars.com/scrollban/enero`), que cuenta visitas sin datos personales.

## 5. Antes de publicar nada

- Comprobar que buscar «ScrollBan» en Google lleva a la web, porque la mayoría buscará el nombre.
- Las imágenes para compartir de la app, terminadas antes del 27-12.
- La dirección de medición, solo con recuento de visitas. Si se quisiera guardar algo más, antes pasa por la política de privacidad y por Kimy.

## Notas técnicas de la investigación

- `watch.sh` funciona en este PC. La advertencia de yt-dlp sobre «impersonation» no impide la descarga. Si se lanzan varios a la vez en segundo plano desde la herramienta, mueren al cerrarse el comando: hay que lanzarlos en un solo comando en segundo plano.
- En Windows, FFmpeg no admite `-pattern_type glob`. Para hacer hojas de contactos, crear una lista con `file x.jpg` por línea y usar `-f concat -safe 0 -i lista.txt -vf "scale=400:-1,tile=6x4"`.
- Los subtítulos automáticos de YouTube vienen triplicados: limpiar con `awk 'NF && !seen[$0]++'`.

## 6. Elegido: B y C (Kimy, 08-12-2026). Primeras piezas, en curso

Kimy eligió B (carruseles y vídeos en cuenta propia) y C (kit para creadores). Pidió empezar con 3 propuestas de vídeo y 3 de carrusel. Los textos de la app citados están comprobados en el código (`BlockedOverlay.kt`, `FriendCodeDialog.kt`, `AppLimitsScreen.kt`, `TamperGuard.kt`).

Vídeos (9:16, 12-20 s, HyperFrames en `marketing/`, partiendo de `marketing/demo-video`, que ya recrea la pantalla de bloqueo):

1. **«POV: tu novia tiene la llave de tu Instagram».** Pantalla «Se acabó Instagram por hoy» y una conversación inventada en tono de sketch: «dame 5 min porfa», «¿para qué?», «no». Al final llega la llave. Cierre: «Solo tu pareja o tu amigo puede darte más tiempo. Busca ScrollBan». Es un POV, no un testimonio.
2. **«Intenté hacerle trampa a mi propia app».** Tres trampas, todas reales, y todas fallan: subir el límite pide llave («Hace falta una llave»); poner la hora en manual bloquea todas las apps con límite; quitarle el permiso deja el pacto en pausa («Algo ha tocado tu pacto.») hasta que un amigo dé su llave. Cierre: «La única salida es pedírsela a tu amigo».
3. **«La app que no me deja subir mi propio límite».** Cómo se hace un pacto en 10 segundos: QR entre dos móviles, límite de 30 min, y subirlo ya pide su llave. No prometer el reto de enero dentro de la app hasta que exista.

Carruseles (1080×1350, 4-6 diapositivas):

1. **«POV: tu novia tiene la llave de tu TikTok»** (hueco de curiosidad), con la conversación diapositiva a diapositiva.
2. **«5 cosas que hacer en enero en vez de scrollear»** (lista), con la app en la última diapositiva.
3. **«Cómo funciona ScrollBan en 4 diapositivas»**, con capturas reales: pacto, límite, llave y reto.

Estado (08-12-2026, tarde): hechos los tres vídeos y los tres carruseles, pendientes de que Kimy los revise.

- Fuentes en `marketing/redes/`: una carpeta de HyperFrames por pieza (`pov`, `trampa`, `limite`, `carruseles`) y las piezas comunes en `_comun` (estilos, fuentes, ayudas de animación y el cierre). Antes de tocar o renderizar, ejecutar `bash marketing/redes/preparar.sh`, que copia `_comun` dentro de cada carpeta. Render con la gráfica: `npx --yes hyperframes@0.8.174 render --gpu --quality looks --output renders/<nombre>.mp4` dentro de cada carpeta.
- Salidas (no van a git): `marketing/redes/<vídeo>/renders/<vídeo>.mp4` y `marketing/redes/carruseles/salida/<carrusel>-<n>.png`.
- Todas las pantallas son capturas reales del emulador. Cambios frente al plan: el POV usa YouTube en vez de Instagram/TikTok (el emulador no tiene esas apps y la pantalla de bloqueo es real); el vídeo de trampas tiene cuatro (la cuarta, inventarse la llave: «Esa llave no vale»); el QR del pacto va emborronado; las cifras de Juntos («8 h 15») son datos de prueba y solo se enseñan como pantalla.
- El cierre dice «Gratis para Android · enlace en la bio», porque no hay ficha en tiendas.
- Al probar la trampa del permiso salió un fallo real: sin permiso de superposición la app se cerraba en bucle. Arreglado en `OverlayService` (commit eea57af); entra en el próximo APK.
## 7. Contenido a largo plazo (Kimy, 09-12-2026)

Kimy revisó la primera tanda: los tres vídeos se pueden publicar tal cual. El apunte es que todo sale con el mismo estilo (móvil en el centro, fondo azul degradado, amarillo), y se nota más en los carruseles. Decisiones:

- **Nada de plantillas.** Cada pieza se diseña por su cuenta; se comparten solo las piezas técnicas (fuentes, tokens, cierre), no la composición. Variar encuadre, fondo, ritmo y tipografía de una pieza a otra.
- **Estilos permitidos:** producto (móvil y capturas), texto a pantalla completa (frase grande sobre color, sin móvil) y nativo (Notas, chat, pantalla de tiempo de uso, con aspecto de captura y no de anuncio). **Descartado el estilo real** (cara, manos o cámara de Kimy): no quiere grabar nada.
- **Temas, todos válidos:** cómo funciona, dolor, humor y POV, datos con fuente real.
- **Descartado el reto «30 días» con un amigo** (antes propuesta A): no hay amigo dispuesto. La prueba social no puede venir de Kimy; hay que buscarla fuera (ver abajo).
- **Voz en off:** Kimy propuso ElevenLabs por la web con el plan gratis. Problema: según la ayuda oficial de ElevenLabs, el plan gratis no tiene licencia comercial y exige citar a ElevenLabs; un vídeo que promociona una app cuenta como uso comercial. Opciones: un plan de pago de ElevenLabs (incluye licencia comercial) o una voz local con licencia libre (Kokoro, Apache 2.0, con voces en español, por la gráfica). Pendiente de que Kimy elija.
