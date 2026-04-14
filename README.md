# E2E Script NTT DATA

Proyecto Maven con **Serenity BDD** para automatizar una prueba funcional E2E del flujo de compra en [SauceDemo](https://www.saucedemo.com/).

## Objetivo

Automatizar el flujo solicitado en el ejercicio E2E:

- autenticarse con `standard_user` / `secret_sauce`
- agregar dos productos al carrito
- visualizar el carrito
- completar el formulario de compra
- finalizar la compra hasta la confirmacion del pedido

## Stack Tecnologico

- JDK `17`
- Maven `3.9.x`
- Serenity BDD `5.2.2`
- JUnit `6.0.1`
- Selenium WebDriver `4.39.0`
- Microsoft Edge

## Estructura del Proyecto

- `pom.xml`: configuracion Maven, Serenity, Failsafe y validacion de versiones.
- `serenity.properties`: configuracion principal de Serenity y del driver provisto.
- `src/test/java/ntt/e2e/tests/SauceDemoPurchaseFlowIT.java`: prueba principal del flujo E2E.
- `src/test/java/ntt/e2e/steps/SauceDemoPurchaseSteps.java`: step library con las acciones y validaciones.
- `src/test/java/ntt/e2e/pages/`: page objects del flujo de compra.
- `src/test/java/ntt/e2e/webdriver/CustomEdgeDriverSource.java`: driver provisto personalizado para Edge.
- `readme.txt`: instrucciones planas paso a paso para entrega.
- `conclusiones.txt`: hallazgos y conclusiones de la implementacion.

## Prerequisitos

1. Tener instalado **JDK 17** y verificarlo:

```powershell
java -version
```

2. Tener instalado **Maven 3.9.x** y verificarlo:

```powershell
mvn -version
```

3. Tener **Microsoft Edge** disponible en el equipo.

## Ejecucion

Ubicarse en la carpeta del proyecto:

```powershell
Set-Location "$HOME\Documents\Reto*DATA\E2E_Script_NTT_DATA"
```

Ejecutar la suite completa:

```powershell
mvn clean verify
```

Si todo sale correctamente, Maven debe terminar con:

```text
BUILD SUCCESS
```

## Reportes

Al finalizar la ejecucion se genera el reporte principal de Serenity en:

```text
target\site\serenity\index.html
```

Tambien puedes revisar los resultados de Failsafe en:

```text
target\failsafe-reports
```

## Notas Tecnicas

- El proyecto usa un `provided driver` personalizado para Edge en `CustomEdgeDriverSource`.
- Este enfoque se uso para evitar un problema del proveedor interno de Edge de Serenity `5.2.2` en este entorno.
- El navegador esta configurado en modo `headless` para dejar la ejecucion estable y adecuada para entrega.
- Selenium Manager resuelve automaticamente el `EdgeDriver` cuando es necesario.
- La validacion del mensaje final normaliza mayusculas y signos de puntuacion para comprobar el mismo mensaje funcional pedido en el ejercicio.

## Ejecucion Validada

Comando validado localmente:

```powershell
mvn clean verify
```

Resultado obtenido:

- `1` escenario ejecutado
- `1` escenario exitoso
- `BUILD SUCCESS`

## Archivos de Entrega

- [readme.txt](./readme.txt)
- [conclusiones.txt](./conclusiones.txt)
