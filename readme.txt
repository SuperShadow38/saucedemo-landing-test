Proyecto: E2E_Script_NTT_DATA

Descripcion:
Proyecto Maven con Serenity BDD para automatizar una prueba funcional E2E del flujo de compra en:
https://www.saucedemo.com/

El flujo automatizado cubre:
- autenticacion con standard_user / secret_sauce
- agregar dos productos al carrito
- visualizar el carrito
- completar el formulario de compra
- finalizar la compra hasta la confirmacion del pedido

Tecnologias utilizadas:
- JDK 17
- Maven 3.9.x
- Serenity BDD 5.2.2
- JUnit 6.0.1
- Selenium WebDriver 4.39.0
- Microsoft Edge

Archivos principales:
- pom.xml
- serenity.properties
- src\test\java\ntt\e2e\tests\SauceDemoPurchaseFlowIT.java
- src\test\java\ntt\e2e\steps\SauceDemoPurchaseSteps.java
- src\test\java\ntt\e2e\pages\
- src\test\java\ntt\e2e\webdriver\CustomEdgeDriverSource.java
- conclusiones.txt

Paso a paso para ejecutar:
1. Abrir una terminal de Windows PowerShell.

2. Ir a la carpeta del proyecto:
   Set-Location "$HOME\Documents\Reto*DATA\E2E_Script_NTT_DATA"

3. Verificar Java:
   java -version

   Debe mostrar una version 17.x.

4. Verificar Maven:
   mvn -version

   Debe mostrar Maven 3.9.x y Java 17.

5. Confirmar que estas en la carpeta correcta:
   Get-ChildItem

   Debes ver, entre otros archivos:
   - pom.xml
   - serenity.properties
   - src
   - conclusiones.txt

6. Ejecutar la suite completa:
   mvn clean verify

7. Esperar a que la ejecucion finalice.
   Si todo sale bien, al final debe aparecer:
   BUILD SUCCESS

8. Revisar el reporte principal de Serenity:
   target\site\serenity\index.html

9. Revisar el resultado del runner de Maven/Failsafe:
   target\failsafe-reports

Notas utiles:
- La primera ejecucion puede tardar mas porque Maven descarga dependencias.
- El proyecto usa un driver provisto personalizado para Edge:
  ntt.e2e.webdriver.CustomEdgeDriverSource
  Esto se hizo para evitar un problema del proveedor interno de Edge de Serenity en esta version.
- El navegador se ejecuta en modo headless desde el driver personalizado.
- Selenium Manager resuelve automaticamente el EdgeDriver la primera vez que se ejecuta la prueba.
- Se requiere acceso a Internet para abrir SauceDemo y para descargar dependencias si no estan en cache local.

Reporte generado:
- Serenity HTML:
  target\site\serenity\index.html

Comando validado localmente:
- mvn clean verify
