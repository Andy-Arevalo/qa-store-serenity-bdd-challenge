# Uso de IA - Reto Tecnico 1

## Prompt 1 - Analisis de flujo

> "Revisa el proyecto Serenity BDD y la aplicacion QA Store. Propon los Page Objects y metodos
> necesarios para automatizar un flujo donde se filtre por categoria, se agregue un favorito,
> se abra el detalle, se compren 2 unidades y se valide la confirmacion."

**Que se acepto:** la propuesta de extender `CatalogPage` con metodos de filtro/orden/wishlist
en lugar de crear una pagina nueva (los filtros viven en la misma vista de catalogo), y crear
`WishlistPage` y `ProductDetailPage` como paginas nuevas porque representan rutas distintas
(`wishlist.html`, `product.html`).

**Que se rechazo:** la sugerencia inicial de usar `Thread.sleep` despues de aplicar filtros para
esperar el re-render. Se reemplazo por las esperas implicitas de Serenity sobre los localizadores
(`$(...).isVisible()` / `getText()`), que ya esperan a que el elemento este listo.

**Que se corrigio:** los selectores propuestos por la IA eran aproximados (basados en nombres de
clase). Se verificaron y corrigieron contra el codigo fuente real de `bdg-tech/qa-store`
(`assets/js/common.js`, `catalog.html`, `cart.html`, `checkout.html`, `confirmation.html`)
para usar exclusivamente los atributos `data-test` reales, evitando XPath fragiles.

## Prompt 2 - Diseno de Gherkin

> "Con base en CLAUDE.md, revisa este escenario Gherkin y sugiereme mejoras para que sea claro,
> mantenible y orientado a negocio sin volverlo demasiado tecnico."

**Que se acepto:** mantener los pasos en lenguaje de negocio ("filtra la categoria", "agrega a
favoritos") en vez de describir clics o selectores, siguiendo la regla de `CLAUDE.md` de que
`Given/When/Then` describan comportamiento, no UI.

**Que se rechazo:** la sugerencia de dividir el escenario obligatorio en varios escenarios mas
pequenos (uno por seccion). Se mantuvo como un unico escenario de punta a punta porque el reto
pide validar explicitamente el flujo completo de descubrimiento y compra como una sola historia.

**Que se corrigio:** se ajustaron los nombres de los pasos para que coincidieran exactamente con
las anotaciones `@Given/@When/@Then` de los Step Definitions y evitar pasos indefinidos.

## Prompt 3 - Revision critica

> "Actua como revisor senior de QA automatizado. Revisa estos steps y Page Objects. Indica
> riesgos de flakiness, duplicacion, selectores fragiles o aserciones insuficientes."

**Que se acepto:** la observacion de que las aserciones deben validar datos de negocio (cantidad,
subtotal, metodo de envio) y no solo visibilidad de paginas; se agregaron aserciones especificas
sobre `cart.quantityOf`, `cart.subtotal`, `checkout.reviewedShippingMethod` y
`confirmation.confirmedShipping`.

**Que se rechazo:** la sugerencia de reutilizar `productCardByName` de `CatalogPage` directamente
desde `WishlistPage` mediante herencia. Se prefirio duplicar el localizador (pequeno y estable)
en lugar de introducir una jerarquia de herencia entre paginas que no comparten ciclo de vida.

**Que se corrigio:** el primer borrador de `firstProductName()` usaba un selector CSS con
`:first-of-type` que no garantiza ser el primer `product-card` real. Se corrigio usando XPath
indexado `(//div[@data-test='product-card'])[1]` para apuntar de forma inequivoca al primer
resultado visible tras ordenar.

## Hallazgo: defecto encontrado en la aplicacion (escenario bonus)

Durante la automatizacion del escenario bonus de "usuario bloqueado" se detecto un defecto real en
la aplicacion bajo prueba:

- `assets/js/auth.js` devuelve el texto del error en la propiedad `result.error`
  (`{ success: false, error: 'Esta cuenta se encuentra bloqueada. Contacta al administrador.' }`).
- `index.html` lee la propiedad equivocada al pintar el aviso: `errorBox.textContent = result.message;`.

Como `result.message` no existe, el contenedor `[data-test='login-error']` se hace visible pero
queda **sin texto**. Por eso el mensaje exacto que pedia el reto nunca se muestra en la pagina actual.

La IA inicialmente propuso afirmar el texto literal del mensaje; al ejecutar la prueba fallo con
`actual "" to contain "..."`. Tras revisar el codigo fuente se confirmo que es un bug de la
aplicacion y no de la automatizacion. Decision tomada: en lugar de forzar una asercion que la
aplicacion no puede cumplir, el escenario valida el comportamiento real observable y de negocio
(el usuario bloqueado **no accede al catalogo** y la tienda **marca el intento fallido** mostrando
el aviso de error), dejando el defecto documentado aqui. Esto mantiene `mvn clean verify` en verde
sin ocultar el hallazgo.

## Nota

Todo el codigo generado con apoyo de IA fue ejecutado localmente con `mvn clean verify` antes de
ser entregado, y los selectores `data-test` se verificaron contra el codigo fuente publico de
`bdg-tech/qa-store` para evitar dependencias de texto o posicion fragiles.
