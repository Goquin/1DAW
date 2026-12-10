# Práctica «INSCRIPCIÓN» · Formulario de inscripción responsive con tema claro y oscuro

**Módulo:** Lenguajes de Marcas y Sistemas de Gestión de Información (LMSGI) · 1.º DAW
**Unidad:** UT01 · HTML y CSS · Formularios y diseño responsive
**Resultado de aprendizaje:** RA2 · criterios b), c), e), g) y h)
**Modalidad:** individual
**Duración orientativa:** 3 horas

---

## 1. Qué tienes que construir

Vas a construir **desde cero** la página de **inscripción** de **DevIsla 2027**, unas jornadas ficticias de desarrollo web para estudiantes y profesionales: el HTML y la hoja de estilos. La página tiene una **cabecera** con logotipo y menú de cuatro opciones, un **formulario de inscripción** como contenido principal y un **pie** con enlaces a redes sociales.

Tiene que funcionar en **móvil** (todo en una sola columna) y en **escritorio** (desde 64rem, es decir, 1024 px), y en **tema claro y oscuro**.

| Móvil (390 px) | Escritorio (1280 px) |
|---|---|
| ![Resultado en móvil](capturas/captura-movil.png) | ![Resultado en escritorio](capturas/captura-escritorio.png) |

| Móvil, tema oscuro | Escritorio, tema oscuro |
|---|---|
| ![Móvil en tema oscuro](capturas/captura-movil-oscuro.png) | ![Escritorio en tema oscuro](capturas/captura-escritorio-oscuro.png) |

> El campo de fecha muestra el formato según el idioma del navegador: en un navegador en español verás `dd/mm/aaaa`, aunque en las capturas aparezca de otra forma.

Este enunciado **no te da código**: te describe con palabras cómo es cada elemento (su estructura, sus medidas, sus colores y su comportamiento). Traducir esas descripciones a HTML y CSS es tu trabajo.

---

## 2. Material

Recibes:

- **`paleta.css`**, con todos los colores del tema claro ya definidos como variables y los valores del tema oscuro preparados en un comentario. **No lo modifiques**: úsalo.
- La carpeta **`capturas/`**, con las capturas del resultado y los dos **modelos de cajas**.
- Este enunciado, con un anexo de **textos** de la página (anexo A).

### 2.1 Modelos de cajas

Los modelos muestran **qué cajas tiene la página y qué va dentro de cada una**. No llevan nombres de clase: los decides tú. Fíjate en lo que cambia entre móvil y escritorio: el orden de las cajas en el HTML es **el mismo**, solo cambia cómo se colocan.

| Móvil | Escritorio |
|---|---|
| ![Modelo de cajas en móvil](capturas/modelo-cajas-movil.png) | ![Modelo de cajas en escritorio](capturas/modelo-cajas-escritorio.png) |

### 2.2 Estructura de carpetas

```
inscripcion/
├── index.html
└── css/
    ├── paleta.css    ← te lo damos: no lo modifiques
    └── estilos.css   ← tu hoja de estilos
```

---

## 3. Normas de la práctica

1. **Tú eliges los nombres.** Las clases y los identificadores los decides tú. Tienen que estar en español, describir **qué es** el elemento (no cómo se ve) y seguir un mismo criterio en toda la hoja. Se recomienda la convención BEM: bloque, bloque y elemento, bloque y modificador.
2. **Móvil primero.** Todo lo de la fase 2 se escribe **sin ninguna media query**. Después hay **una sola** consulta de tamaño, la de escritorio, que contiene **solo lo que cambia**.
3. **Colores solo con las variables de `paleta.css`.** No escribas ningún color a mano en tu hoja.
4. **Unidades relativas.** Usa `rem` para tamaños de letra, márgenes, rellenos y separaciones. Los píxeles solo se usan para bordes y contornos.
5. **Prohibido:** frameworks CSS, `!important`, estilos en línea, y maquetar con tablas o con flotantes.
6. **Comprueba siempre con el modo dispositivo** de las herramientas de desarrollo (F12 y después Ctrl + Mayús + M), arrastrando el borde para recorrer todos los anchos.

---

## 4. Fase 1 · El HTML (45 min)

Escribe el HTML completo **antes** de empezar con el CSS, siguiendo el **modelo de cajas**. Usa en cada caso la etiqueta semántica adecuada. Los textos exactos están en el **anexo A**.

### 4.1 Cabecera del documento

- El documento está en **español** y usa la codificación **UTF-8**.
- Incluye la indicación para que los móviles usen su **ancho real de pantalla** sin zoom inicial.
- Título de la pestaña: «Inscripción · Jornadas DevIsla 2027».
- Carga desde Google Fonts la tipografía **Plus Jakarta Sans** con los pesos **400, 500, 600 y 700**.
- Enlaza **primero** `paleta.css` y **después** tu `estilos.css`. Piensa por qué importa el orden.

### 4.2 Cabecera de la página

- Una **cabecera de página** con un **contenedor** dentro. El contenedor lo reutilizarás en las tres franjas de la página.
- Dentro del contenedor, dos bloques:
  - El **logotipo**: un enlace al inicio que contiene el **monograma** (las iniciales «DI», que son decorativas y deben quedar ocultas para los lectores de pantalla) y un grupo de texto con el **nombre** y el **lema**, cada uno en su propio elemento en línea.
  - La **navegación principal**, con una etiqueta accesible que la identifique como «Principal». Dentro, una **lista** de cuatro enlaces: Inicio, Programa, Ponentes y Inscripción.
- El enlace **Inscripción** es la página en la que estamos. Márcalo **con el atributo de accesibilidad que indica a los lectores de pantalla que es la página actual**, no con una clase. (Búscalo en MDN si no lo recuerdas: lo usarás también desde el CSS.)

### 4.3 Contenido principal

Dentro de la zona de **contenido principal** del documento, un contenedor con dos bloques:

**Presentación**
- Un **antetítulo** (párrafo), el **título principal** de la página (el único de primer nivel) y un párrafo de **introducción**.

**Formulario**
- Un **formulario** que se envía por el método adecuado para mandar datos, a la dirección `#`.
- Dentro, primero un **grupo de campos**. Cada campo de texto, fecha, número, desplegable o área de texto es una **caja** que agrupa su **etiqueta** y su **control**. Cada etiqueta está **asociada a su control**, de forma que al pulsar en el texto se active el campo.

| Campo | Tipo de control | ¿Obligatorio? | Texto de ejemplo dentro del campo |
|---|---|---|---|
| Nombre | Texto de una línea | Sí | «Tu nombre» |
| Apellidos | Texto de una línea | Sí | «Tus apellidos» |
| Correo electrónico | Correo electrónico | Sí | «nombre@ejemplo.com» |
| Fecha de nacimiento | Fecha | No | — |
| Perfil | Lista desplegable con las opciones del anexo A | Sí | (primera opción vacía: «Elige tu perfil») |
| Centro de estudios o empresa | Texto de una línea | No | «Dónde estudias o trabajas» |
| Taller preferido | **Grupo de botones de opción**: Accesibilidad web, IA en el navegador y Ciberseguridad (solo se puede elegir uno) | Sí | — |
| ¿Por qué quieres asistir? | Área de texto de **4 filas** | No | «Cuéntanos qué esperas aprender en las jornadas» |
| Normas | Casilla de verificación, seguida del texto con enlaces a las normas de participación y a la política de privacidad | Sí | — |
| Novedades | Casilla de verificación, seguida del texto | No | — |

- **El grupo de botones de opción («Taller preferido»)** no es un campo normal: es un **conjunto de controles relacionados**. Agrúpalo con la etiqueta HTML pensada para agrupar controles de un formulario y dale un **título de grupo** con la etiqueta que le corresponde (no uses un párrafo ni un `label` para el título). Dentro, una caja con las opciones. Cada opción es una **etiqueta que envuelve** su botón de opción y su texto, de modo que se pueda pulsar en toda la opción. Todos los botones del grupo comparten el **mismo nombre**, para que solo se pueda elegir uno, y cada uno tiene su propio valor.
- Los campos **obligatorios** lo son **de verdad**: el navegador no deja enviar el formulario si están vacíos. En el grupo de opciones, basta con marcar como obligatorio uno de sus botones. Además, en su etiqueta o título llevan un **asterisco** dentro de su propio elemento en línea, oculto para los lectores de pantalla.
- Ayuda al navegador a **rellenar automáticamente** nombre, apellidos, correo, fecha de nacimiento y centro o empresa con los valores de autocompletado adecuados.
- Prepara el HTML para poder indicar desde el CSS que el **grupo de talleres**, **¿Por qué quieres asistir?** y las **dos casillas** ocupan todo el ancho en escritorio.
- Después del grupo de campos, un párrafo con la **nota** sobre los campos obligatorios.
- Por último, un **grupo de botones** con dos botones, por este orden:
  - **Borrar datos**: al pulsarlo, **vacía** el formulario.
  - **Enviar inscripción**: al pulsarlo, **envía** el formulario.

### 4.4 Pie

- Un **pie de página** con un contenedor dentro con, por este orden:
  - Una **lista de enlaces a redes sociales** (GitHub, LinkedIn, YouTube y Correo), con una etiqueta accesible que la identifique como «Redes sociales».
  - Un párrafo de **copyright**.

### 4.5 Comprueba

- [ ] Hay un solo título de primer nivel.
- [ ] Al pulsar en el texto de cualquier etiqueta o de cualquier opción, se activa su control.
- [ ] En el grupo de opciones solo se puede marcar una.
- [ ] Si pulsas «Enviar inscripción» con el formulario vacío, el navegador te avisa del primer campo obligatorio.
- [ ] «Borrar datos» vacía todos los campos.
- [ ] El documento pasa el validador <https://validator.w3.org> **sin errores**.

---

## 5. Fase 2 · El CSS móvil primero (75 min)

Escribe tu hoja **en el orden de este enunciado**. Recuerda que todos los colores salen de `paleta.css`.

### 5.1 La base (10 min)

**Todos los elementos** (y sus pseudoelementos anterior y posterior): su anchura y su altura **incluyen** el relleno y el borde.

**El cuerpo del documento:**
- Sin margen exterior.
- Tipografía Plus Jakarta Sans y, si no carga, la del sistema y después cualquier tipografía sin remates.
- Tamaño de letra de 1rem e interlineado de 1,6 veces el tamaño de letra.
- Color de texto principal sobre el color de fondo de la página.

**El título de primer nivel:**
- Sin margen salvo 0,75rem por debajo.
- Tamaño **fluido**: nunca menor de 2rem ni mayor de 3rem. Entre esos límites vale 1,5rem más el 2,5 % del ancho de la ventana.
- Interlineado de 1,15 y espaciado entre letras ligeramente negativo: −0,02 veces el tamaño de la letra.

**Los enlaces** usan el color primario.

**Foco del teclado:** cualquier elemento que reciba el foco **al navegar con el teclado** muestra un contorno continuo de 3 píxeles del color primario, separado 2 píxeles del elemento.

**El contenedor reutilizable:** su anchura es **la menor** entre todo el ancho disponible menos 2,5rem y 70rem, y está centrado horizontalmente.

### 5.2 Cabecera (15 min)

**La franja de la cabecera:** fondo de superficie y una línea inferior continua de 1 píxel del color de borde.

**El contenedor de dentro de la cabecera:** contenedor flexible con sus hijos **en columna** (logo arriba, navegación debajo), separados 0,75rem, y con un relleno de 1rem arriba y abajo.

**El logotipo (el enlace):** contenedor flexible con sus hijos centrados verticalmente y separados 0,75rem, en el color de texto principal y sin subrayado.

**El monograma:**
- Mide 2,75rem de ancho y 2,75rem de alto y es **completamente circular**.
- Es una **rejilla** con su contenido (las iniciales) **centrado en los dos ejes**.
- Fondo del color primario, texto en el color que va encima del primario y peso 700.

**El grupo de texto del logo:** contenedor flexible **en columna** (nombre arriba, lema debajo), con un interlineado de 1,25.

**El nombre:** tamaño de letra de 1,125rem y peso 700.

**El lema:** tamaño de letra de 0,875rem en el color de texto suave.

**La lista del menú:** contenedor flexible **en columna** (los cuatro enlaces uno debajo de otro), separados 0,25rem, sin márgenes, sin relleno y sin viñetas.

**Cada enlace del menú:**
- Se comporta como un **bloque**, así que ocupa todo el ancho y es fácil de tocar.
- Relleno de 0,6rem arriba y abajo y de 0,875rem a los lados.
- Esquinas redondeadas con el radio pequeño de la paleta.
- Color de texto principal, peso 500 y sin subrayado.

**El enlace de la página actual:** selecciónalo **por el atributo de accesibilidad** que pusiste en el HTML, sin crear ninguna clase. Tiene de fondo el color primario suave, el texto en color primario y peso 600.

### 5.3 Zona principal y presentación (10 min)

**La zona de contenido principal:** relleno de 2,5rem arriba y 3,5rem abajo.

**El antetítulo:**
- Sin margen salvo 0,5rem por debajo.
- Tamaño de letra de 0,875rem, peso 600, en **mayúsculas** y con un espaciado entre letras de 0,08 veces el tamaño de la letra.
- Color primario.

**El párrafo de introducción:** anchura máxima de 38rem, sin margen salvo 2rem por debajo, tamaño de letra de 1,125rem y color de texto suave.

### 5.4 Formulario (30 min)

**El formulario (la tarjeta):** relleno de 1,5rem en todos los lados, borde continuo de 1 píxel del color de borde, esquinas redondeadas con el radio grande de la paleta, fondo de superficie y la sombra de la paleta.

**El grupo de campos:** es una **rejilla de una sola columna** con una separación de 1,25rem entre sus elementos.

**Cada campo (la caja de etiqueta y control):** contenedor flexible **en columna** (etiqueta arriba, control debajo), con una separación de 0,4rem.

**Las etiquetas de los campos:** tamaño de letra de 0,95rem y peso 600.

**El asterisco de los obligatorios:** color primario.

**Los controles** (cuadros de texto, número, fecha, desplegable y área de texto):
- Ocupan **todo el ancho** de su campo.
- Relleno de 0,75rem arriba y abajo y de 0,875rem a los lados.
- Borde continuo de 1 píxel del color de borde de campo y esquinas con el radio pequeño.
- Fondo del color de campo y texto en el color principal.
- Por defecto, los controles de formulario **no heredan** la tipografía de la página: haz que hereden **toda** la tipografía (familia, tamaño, peso e interlineado) de su elemento padre.

**El área de texto**, además, tiene una altura mínima de 8rem, y el usuario solo puede cambiarla de tamaño **en vertical**.

**El texto de ejemplo** dentro de los cuadros de texto y del área de texto usa el color de texto suave.

**Cuando un control tiene el foco**, su borde pasa a ser del color primario.

**El grupo de opciones (el conjunto de controles):** los navegadores le ponen por defecto un borde, un relleno y un margen. Quítale **los tres**.

**El título del grupo de opciones:** sin relleno, con un margen inferior de 0,4rem, tamaño de letra de 0,95rem y peso 600, igual que las etiquetas de los campos.

**La caja de las opciones:** contenedor flexible **en columna** (una opción debajo de otra), con una separación de 0,5rem.

**Cada opción (la etiqueta que envuelve el botón y su texto):**
- Contenedor flexible en fila con sus hijos **centrados verticalmente** y separados 0,6rem.
- Relleno de 0,7rem arriba y abajo y de 0,875rem a los lados.
- Borde continuo de 1 píxel del color de borde de campo, esquinas con el radio pequeño y fondo del color de campo.
- Al pasar el ratón por encima, el puntero se convierte en una **mano**.

**El botón de opción:** mide 1,15rem de ancho y de alto, no tiene margen y su color de acento es el color primario.

**Cada casilla de verificación (la caja):**
- Contenedor flexible **en fila** (casilla a la izquierda, texto a la derecha), con los hijos alineados **arriba** y separados 0,75rem.
- Tamaño de letra de 0,95rem.

**La casilla en sí:**
- **Nunca se encoge**, aunque el texto de al lado sea largo.
- Mide 1,25rem de ancho y de alto.
- Margen de 0,15rem por arriba y ninguno en los demás lados, para alinearla con la primera línea del texto.
- Su color de acento, el de la marca que aparece al seleccionarla, es el color primario.

**La nota de campos obligatorios:** margen de 1,25rem arriba y abajo y ninguno a los lados, tamaño de letra de 0,875rem y color de texto suave.

**El grupo de botones:** contenedor flexible **en columna** (un botón debajo del otro, ocupando todo el ancho), con una separación de 0,75rem.

**Los dos botones (lo común):**
- Relleno de 0,8rem arriba y abajo y de 1,5rem a los lados.
- Borde continuo y **transparente** de 2 píxeles. Así, los dos botones miden lo mismo, aunque solo uno muestre el borde.
- Esquinas con el radio pequeño.
- Heredan toda la tipografía, igual que los controles, y van con peso 600.
- Al pasar el ratón por encima, el puntero se convierte en una **mano**.

**El botón «Enviar inscripción» (principal):** fondo y borde del color primario, y texto en el color que va encima del primario.

**El botón «Borrar datos» (secundario):** fondo transparente, borde del color de borde de campo y texto en el color principal.

### 5.5 Pie (10 min)

**La franja del pie:** relleno de 2rem arriba y abajo, una línea superior continua de 1 píxel del color de borde y fondo de superficie.

**El contenedor del pie:** contenedor flexible **en columna** con los hijos **centrados horizontalmente**, separados 1rem y con el texto centrado.

**La lista de redes:**
- Contenedor flexible **en columna**, con los enlaces separados 0,5rem.
- Ocupa todo el ancho, con una anchura máxima de 20rem.
- Sin márgenes, sin relleno y sin viñetas.

**Cada enlace de redes:**
- Se comporta como un bloque.
- Relleno de 0,5rem arriba y abajo y de 1rem a los lados.
- Borde continuo de 1 píxel del color de borde de campo y esquinas **completamente redondeadas**, en forma de píldora: usa un radio muy grande, por ejemplo 999px.
- Color de texto principal, tamaño de letra de 0,9rem, peso 500 y sin subrayado.

**El copyright:** sin margen, tamaño de letra de 0,875rem y color de texto suave.

✅ **Comprueba (diseño móvil terminado)** comparando con la captura de móvil:
- [ ] Todo en una sola columna: menú, campos, opciones, botones y redes.
- [ ] Sin scroll horizontal ni a 320 px.
- [ ] Los campos tienen la tipografía Plus Jakarta Sans, igual que el resto de la página.
- [ ] El grupo de opciones no tiene el borde que pone el navegador por defecto.
- [ ] El enlace «Inscripción» del menú aparece resaltado.
- [ ] **Todavía no has escrito ninguna media query.**

---

## 6. Fase 3 · Escritorio: desde 64rem de ancho (25 min)

Añade una consulta que se aplique **cuando la ventana tenga 64rem de ancho o más** y, dentro, escribe **solo estos cambios**:

**El contenedor de la cabecera:** sus hijos pasan a colocarse **en fila**, con todo el espacio sobrante **entre** el logo y la navegación, y **centrados verticalmente**.

**La lista del menú:** sus enlaces pasan a colocarse **en una sola fila**.

**La zona de contenido principal:** relleno de 4rem arriba y 5rem abajo.

**La presentación y el formulario:** los dos tienen una **anchura máxima de 52rem** y quedan **centrados horizontalmente** en la ventana.

**La presentación**, además, tiene el texto **centrado**, y su **párrafo de introducción** también queda centrado horizontalmente dentro de ella. Piensa por qué no basta con centrar el texto: el párrafo tiene una anchura máxima.

**El formulario:** su relleno pasa a 2,5rem en todos los lados.

**El grupo de campos:** la rejilla pasa a tener **dos columnas de igual ancho**, con una separación de 1,5rem.

**Los talleres, el área de texto y las dos casillas:** ocupan **las dos columnas**, desde la primera línea de la rejilla hasta la última.

**La caja de las opciones:** las opciones pasan a colocarse **en fila**, separadas 1rem.

**Cada opción:** crece para ocupar **la misma parte** del espacio disponible que las demás, de modo que las tres miden lo mismo.

**El grupo de botones:** los botones pasan a colocarse **en fila**, alineados a la **derecha** (al final del grupo).

**El contenedor del pie:** sus hijos pasan a colocarse **en fila**, con el espacio sobrante **entre** ellos.

**La lista de redes:**
- Sus enlaces pasan a colocarse **en una sola fila**.
- Ya no ocupa todo el ancho, sino lo que mida su contenido, y no tiene anchura máxima.
- Aunque en el HTML va **antes** que el copyright, en escritorio se **muestra después** (a la derecha): cambia su **orden visual**, sin tocar el HTML.

✅ **Comprueba** con la captura de escritorio (1280 px):
- [ ] Logo y menú en la misma fila.
- [ ] Nombre y apellidos en la misma fila; correo y fecha de nacimiento en la siguiente; perfil y centro en la tercera.
- [ ] Los tres talleres en una fila, ocupando el mismo ancho.
- [ ] Área de texto y casillas a todo el ancho.
- [ ] Botones a la derecha, con «Borrar datos» antes que «Enviar inscripción».
- [ ] El formulario centrado en la ventana.
- [ ] Recorre todos los anchos de 320 a 1600 px: el cambio se produce exactamente a 1024 px y no hay scroll horizontal.

---

## 7. Fase 4 · Tema oscuro (15 min)

Abre `paleta.css`: al final tienes, comentados, los **valores del tema oscuro**.

En tu `estilos.css`, añade una consulta que se aplique **cuando el sistema del usuario prefiera el tema oscuro**. Dentro, en la **raíz del documento**, vuelve a dar valor a **las mismas variables** con los valores oscuros de la paleta.

> 💡 **Piensa:** ¿has tenido que tocar alguna regla de la cabecera, del formulario o del pie? Si has usado siempre las variables, no.

**Para probarlo sin cambiar el tema de tu ordenador:** en las herramientas de desarrollo pulsa Ctrl + Mayús + P, escribe `dark` y elige *Emulate CSS prefers-color-scheme: dark*.

✅ **Comprueba** con las capturas de tema oscuro:
- [ ] Todo se lee bien.
- [ ] Los campos y las opciones tienen fondo oscuro, y el texto de ejemplo se distingue.
- [ ] Los botones de opción, las casillas, el calendario de la fecha y la flecha del desplegable también son oscuros. Esto lo consigue la primera línea de `paleta.css`: averigua qué hace.

---

## 8. Fase 5 · Interacción (10 min)

**Solo en dispositivos que permiten pasar el puntero por encima de los elementos y tienen un puntero preciso (un ratón):**
- Al pasar por encima de un **enlace del menú**, del **botón «Borrar datos»**, de un **enlace de redes** o de una **opción** del grupo, su fondo pasa a ser el color de superficie alterna.
- Al pasar por encima del **botón «Enviar inscripción»**, su fondo y su borde pasan al color primario de «pasar el ratón».

> Fíjate en que el enlace de la página actual **no** debe perder su fondo resaltado al pasar el ratón. Si lo pierde, revisa la **especificidad** de tus selectores.

**Solo si el usuario no ha pedido reducir el movimiento** en su sistema: los cambios de color de fondo y de borde de los enlaces del menú, de los botones, de los enlaces de redes y de las opciones se **animan** durante 0,2 segundos, empezando y terminando despacio.

---

## 9. Comprobación final y entrega (10 min)

- [ ] El HTML es semántico y pasa el validador sin errores.
- [ ] El CSS pasa el validador <https://jigsaw.w3.org/css-validator/> sin errores.
- [ ] Todas las etiquetas del formulario están asociadas a su control, el grupo de opciones está agrupado y titulado correctamente y los obligatorios lo son de verdad.
- [ ] Los nombres de clases e identificadores son descriptivos, están en español y siguen un mismo criterio.
- [ ] Los estilos del móvil están **fuera** de las media queries y la consulta de escritorio contiene **solo lo que cambia**.
- [ ] En `estilos.css` no hay ningún color escrito a mano.
- [ ] No hay scroll horizontal entre 320 y 1600 px.
- [ ] Móvil, escritorio y tema oscuro coinciden con las capturas.
- [ ] Puedes rellenar y enviar el formulario **solo con el teclado** (Tab, flechas para las opciones, espacio e Intro), y siempre ves dónde está el foco.

**Entrega:** comprime la carpeta `inscripcion/` en un archivo llamado `apellido1_nombre_inscripcion.zip` y súbelo a la tarea del aula virtual.

---

## 10. Criterios de calificación

| Criterio | Qué se comprueba | CE (RA2) | Puntos |
|---|---|---|---|
| HTML | Estructura semántica según el modelo de cajas, página actual marcada de forma accesible, viewport y orden de las hojas | b, c | 1,5 |
| Formulario (HTML) | Tipos de control adecuados, etiquetas asociadas, grupo de opciones agrupado y titulado, obligatorios reales, autocompletado y botones con su función | b, c | 1,5 |
| Diseño móvil | Fase 2 fiel a la descripción y **sin media queries**; todo en una columna | g | 2,5 |
| Escritorio | Consulta desde 64rem con solo lo que cambia: cabecera en fila, campos en dos columnas, opciones en fila, formulario centrado y pie en fila | g | 1,5 |
| Tema oscuro | Variables redefinidas en su consulta y todo legible | g | 1 |
| Interacción | Efectos solo con ratón, página actual sin perder su resalte y animación solo sin movimiento reducido | g | 0,5 |
| Nombres y organización | Clases e identificadores descriptivos y coherentes; hoja ordenada | g | 0,75 |
| Validación y herramientas | HTML y CSS sin errores; comprobación con el modo dispositivo | e, h | 0,75 |
| | | **Total** | **10** |

> Si la hoja no está escrita móvil primero (por ejemplo, si se parte del escritorio y se va deshaciendo con consultas de ancho máximo), el apartado de escritorio se califica con 0.

---

## Anexo A · Textos de la página

**Cabecera**
- Monograma: «DI»
- Nombre: «DevIsla 2027»
- Lema: «Jornadas de desarrollo web»
- Menú: «Inicio» · «Programa» · «Ponentes» · «Inscripción»

**Presentación**
- Antetítulo: «Inscripción gratuita»
- Título: «Apúntate a las jornadas»
- Introducción: «Dos días de charlas y talleres sobre desarrollo web para estudiantes y profesionales. Las plazas de los talleres son limitadas y se asignan por orden de inscripción.»

**Formulario**
- Etiquetas: «Nombre», «Apellidos», «Correo electrónico», «Fecha de nacimiento», «Perfil», «Centro de estudios o empresa», «¿Por qué quieres asistir?»
- Opciones del desplegable de perfil: «Elige tu perfil» (sin valor) · «Estudiante de FP» · «Estudiante universitario» · «Profesional del sector» · «Docente»
- Título del grupo de opciones: «Taller preferido»; opciones: «Accesibilidad web» · «IA en el navegador» · «Ciberseguridad»
- Casilla 1: «Acepto las normas de participación y la política de privacidad.» (los enlaces son «normas de participación» y «política de privacidad»)
- Casilla 2: «Quiero recibir novedades de próximas ediciones.»
- Nota: «Los campos marcados con * son obligatorios.»
- Botones: «Borrar datos» · «Enviar inscripción»

**Pie**
- Redes: «GitHub» · «LinkedIn» · «YouTube» · «Correo»
- Copyright: «© 2026 DevIsla · Proyecto ficticio de LMSGI»
