# Contexto Del Proyecto

Este repositorio es la base del reto tecnico del curso de Serenity BDD.

La suite representa el estado funcional construido hasta la sesion 6: BDD con Cucumber, Page Objects, flujo de busqueda, flujo de compra y reporte Serenity.

## Stack

- Java 17 o superior
- Serenity BDD 5.3.3
- Cucumber con Serenity
- JUnit Platform
- Maven
- AssertJ

## Aplicacion Bajo Prueba

QA Store se ejecuta por defecto en:

```text
https://bdg-tech.github.io/qa-store/
```

La URL puede cambiarse en ejecucion con:

```powershell
mvn clean verify -Dqa.store.url=https://otra-url/
```

## Reglas De Automatizacion

- Priorizar atributos `data-test` para elementos estaticos.
- Usar CSS corto y expresivo cuando exista un atributo estable.
- Usar XPath relativo y contextual solo cuando aporte valor para relaciones entre elementos.
- No usar XPath absoluto.
- No usar posiciones numericas como estrategia principal.
- No usar `Thread.sleep()`.
- Mantener localizadores y acciones dentro de Page Objects.
- Mantener las aserciones en los Step Definitions o en una capa de validacion.
- No modificar comportamiento funcional sin explicar primero la razon.
- Antes de editar, presentar diagnostico y plan.
- Despues de editar, ejecutar `mvn clean verify`.

## Reglas BDD Y Cucumber

- Los escenarios Gherkin deben describir comportamiento de negocio, no detalles tecnicos de UI.
- Evitar pasos como "hago clic en el boton" si el lenguaje de negocio puede expresar mejor la intencion.
- `Given` prepara contexto, `When` ejecuta la accion principal y `Then` valida el resultado observable.
- Los Step Definitions traducen Gherkin a Java; no deben contener localizadores Selenium.
- Los Page Objects encapsulan interacciones y consultas de UI.
- Las aserciones viven fuera del Page Object.
- Preferir escenarios cortos, verificables y trazables.
- Si Cucumber reporta pasos indefinidos, revisar que el texto del `.feature` coincida con las anotaciones Java.

## Reglas Para IA

- Leer este archivo antes de proponer cambios.
- Analizar el flujo existente antes de editar.
- Proponer cambios alineados con la arquitectura `Feature -> Steps -> Page Objects -> Reporte`.
- No introducir nuevas dependencias sin justificarlo.
- No reemplazar Page Objects por Selenium directo en Step Definitions.
- No entregar codigo sin validar con `mvn clean verify`.

## Resultado Esperado De La Base

```text
mvn clean verify
2 tests
2 passed
0 failures
0 errors
Reporte Serenity generado
```

