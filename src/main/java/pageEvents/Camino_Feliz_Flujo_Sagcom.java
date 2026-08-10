package main.java.pageEvents;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import main.java.pageObjects.CC_Localizadores_Flujo_Sagcom;
import main.java.pageObjects.CC_Localizadores_Enfermo_Terminal;
import main.java.utils.CC_Parametros;
import main.java.utils.GG_ElementFetch;
import main.java.utils.GG_Eventos;
import main.java.utils.GG_Utils;
import main.java.utils.GG_Validations;
import test.java.previred.CC_Test;
import java.io.File; // Importa la clase File para manejar rutas de archivo
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

//En esta clase se ejecutan los Pasos de la Pagina.
public class Camino_Feliz_Flujo_Sagcom extends CC_Test {

	public Camino_Feliz_Flujo_Sagcom(WebDriver driver) {
		CC_Test.driver = driver;
	}

	public static void iniciarSesion(String usuario, String contrasena, String xNumero) {

		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

		try {
			GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

			WebDriverWait wait = new WebDriverWait(driver, 50);
			GG_ElementFetch elementFetch = new GG_ElementFetch();

			Thread.sleep(1000);

			// Se escribe el Nombre del Usuario
			WebElement inputNombreUsuarioElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputUsuario);
			wait.until(ExpectedConditions.visibilityOf(inputNombreUsuarioElement));
			GG_Eventos.writeOnInput(inputNombreUsuarioElement, usuario);

			Thread.sleep(300);

			// Se escribe la Contrasena
			WebElement inputContrasenaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputContrasena);
			wait.until(ExpectedConditions.visibilityOf(inputContrasenaElement));
			GG_Eventos.writeOnInput(inputContrasenaElement, contrasena);

			Thread.sleep(300);

			// Click en boton ingresar
			WebElement buttonIniciarSesionElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnIngresar);
			wait.until(ExpectedConditions.elementToBeClickable(buttonIniciarSesionElement));
			GG_Eventos.clickButton(buttonIniciarSesionElement);

			Thread.sleep(200);

			// Verifica si se llego a la segunda pantalla.
			WebElement labelPaginaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.validaLoginExitoso);
			wait.until(ExpectedConditions.visibilityOf(labelPaginaElement));
			String textoPagina = labelPaginaElement.getText();

			GG_Validations.trueBooleanCondition(
					textoPagina.equalsIgnoreCase("Sistema de Apoyo a la Gestión de las Comisiones Médicas"),
					"Se ha ingresado correctamente a la pagina: " + textoPagina,
					"No se ha ingresado correctamente a la pagina: ", currentEvent);

		} catch (Exception e) {
			GG_Utils.eventFailed(currentEvent, e.getMessage());
		}
	}
	
	public static void iniciarSesionAdministrativo(String adm, String pass, String xNumero) {

			String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

			try {
				GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

				WebDriverWait wait = new WebDriverWait(driver, 50);
				GG_ElementFetch elementFetch = new GG_ElementFetch();

				Thread.sleep(1000);

				// Se escribe el Nombre del Usuario
				WebElement inputNombreUsuarioElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputUsuario);
				wait.until(ExpectedConditions.visibilityOf(inputNombreUsuarioElement));
				GG_Eventos.writeOnInput(inputNombreUsuarioElement, adm);

				Thread.sleep(300);

				// Se escribe la Contrasena
				WebElement inputContrasenaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputContrasena);
				wait.until(ExpectedConditions.visibilityOf(inputContrasenaElement));
				GG_Eventos.writeOnInput(inputContrasenaElement, pass);

				Thread.sleep(300);

				// Click en boton ingresar
				WebElement buttonIniciarSesionElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnIngresar);
				wait.until(ExpectedConditions.elementToBeClickable(buttonIniciarSesionElement));
				GG_Eventos.clickButton(buttonIniciarSesionElement);

				Thread.sleep(200);

				// Verifica si se llego a la segunda pantalla.
				WebElement labelPaginaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.validaLoginExitosoFlujoAdm);
				wait.until(ExpectedConditions.visibilityOf(labelPaginaElement));
				String textoPagina = labelPaginaElement.getText();

				GG_Validations.trueBooleanCondition(
						textoPagina.equalsIgnoreCase("Perfil Administrativo"),
						"Se ha ingresado correctamente a la pagina: " + textoPagina,
						"No se ha ingresado correctamente a la pagina: ", currentEvent);

			} catch (Exception e) {
				GG_Utils.eventFailed(currentEvent, e.getMessage());
			}
	}

	public static void iniciarSesionMedicoPresidente(String medicopresidente, String password,String xNumero) {
		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();

		try {
			GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

			WebDriverWait wait = new WebDriverWait(driver, 50);
			GG_ElementFetch elementFetch = new GG_ElementFetch();

			Thread.sleep(1000);

			// Se escribe el Nombre del Usuario Medico
			WebElement inputMedicoElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputUsuario);
			wait.until(ExpectedConditions.visibilityOf(inputMedicoElement));
			GG_Eventos.writeOnInput(inputMedicoElement, medicopresidente);

			Thread.sleep(300);

			// Se escribe la Contrasena
			WebElement inputContrasenaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputContrasena);
			wait.until(ExpectedConditions.visibilityOf(inputContrasenaElement));
			GG_Eventos.writeOnInput(inputContrasenaElement, password);

			Thread.sleep(300);

			// Click en boton ingresar
			WebElement buttonIniciarSesionElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnIngresar);
			wait.until(ExpectedConditions.elementToBeClickable(buttonIniciarSesionElement));
			GG_Eventos.clickButton(buttonIniciarSesionElement);

			Thread.sleep(200);

			// Verifica si se llego a la segunda pantalla.
			WebElement labelPaginaElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.validaLoginExitosoFlujoMedico);
			wait.until(ExpectedConditions.visibilityOf(labelPaginaElement));
			String textoPagina = labelPaginaElement.getText();

			GG_Validations.trueBooleanCondition(
					textoPagina.equalsIgnoreCase("Perfil Médico Presidente"),
					"Se ha ingresado correctamente a la pagina: " + textoPagina,
					"No se ha ingresado correctamente a la pagina: ", currentEvent);

		} catch (Exception e) {
			GG_Utils.eventFailed(currentEvent, e.getMessage());
		}
	}
				// Ingresar a nueva solicitud flujo sagcom
	public static void iniciarSolicitud(String rut, String ninstitucion, String nombressoli,
							String primerapesoli, String segundoapesoli, String fechanac, String profesion, String nmovil,
							String direccion, String nrodire, String fechainafp, String personavalidaafiliado,
							String administradoradelseguro, String afeccionoenfermedad, String correo, 
							String rutEmplea, String razon,String xNumero) {
		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
		try {
							GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);

							WebDriverWait wait = new WebDriverWait(driver, 50);
							GG_ElementFetch elementFetch = new GG_ElementFetch();

							// Se ingresa el rut del Usuario
							WebElement inputrutsolElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.inputRutSolicitante);
							wait.until(ExpectedConditions.visibilityOf(inputrutsolElement));
							GG_Eventos.writeOnInput(inputrutsolElement, rut);

							Thread.sleep(200);

							// Click en boton comenzar
							WebElement buttoncomenzarElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnComenzar);
							wait.until(ExpectedConditions.elementToBeClickable(buttoncomenzarElement));
							GG_Eventos.clickButton(buttoncomenzarElement);

							Thread.sleep(200);

							// Verifica si se llego a pantalla. Ingresar una solicitud
							WebElement labelPaginasolicitudElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.validaCrearNuevaSolicitud);
							wait.until(ExpectedConditions.visibilityOf(labelPaginasolicitudElement));
							String textoPagina = labelPaginasolicitudElement.getText();

							GG_Validations.trueBooleanCondition(textoPagina.equalsIgnoreCase("Ingreso de Nueva Solicitud"),
									"Se ha ingresado correctamente a la pagina: " + textoPagina,
									"No se ha ingresado correctamente a la pagina: ", currentEvent);

							Thread.sleep(200);

							// Ingresar informacion del solicitante

							// click para elegir tipo de solicitud
							WebElement tiposolicitud = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.clickOptTipoSolicitud);
							wait.until(ExpectedConditions.visibilityOf(tiposolicitud));
							GG_Eventos.clickButton(tiposolicitud);

							// Selecciona opcion tipo solicitud
							WebElement tiposolicitudopcion = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optTipoSolicitud);
							wait.until(ExpectedConditions.visibilityOf(tiposolicitudopcion));
							GG_Eventos.clickButton(tiposolicitudopcion);

							// Thread.sleep(1000);

							// Se escribe el Nº Interno Institución
							WebElement inputninstitucionElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.nroInstitucion);
							wait.until(ExpectedConditions.visibilityOf(inputninstitucionElement));
							GG_Eventos.writeOnInput(inputninstitucionElement, ninstitucion);

							// Click en boton buscar
							WebElement buttonbuscarrSesionElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnBuscar);
							wait.until(ExpectedConditions.elementToBeClickable(buttonbuscarrSesionElement));
							GG_Eventos.clickButton(buttonbuscarrSesionElement);
							
							Thread.sleep(3000);

							// Click en botón Enfermo Terminal
							WebElement buttonenfermoterminal = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optEnfermoTerminal);
							wait.until(ExpectedConditions.elementToBeClickable(buttonenfermoterminal));
							GG_Eventos.clickButton(buttonenfermoterminal);
							
							Thread.sleep(1000);

							// Obtener la fecha de hoy con formato "dd/MM/yyyy"
							String fecharecep = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

							// Esperar y encontrar el elemento
							WebElement fecharecepElement = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.fechaRecepcionAfp);
							wait.until(ExpectedConditions.visibilityOf(fecharecepElement));

							// Escribir la fecha en el input
							GG_Eventos.writeOnInput(fecharecepElement, fecharecep);
							
							Thread.sleep(1000);

							// Se ingresa Nombres
							WebElement nombressoliElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.nombreSolicitante);
							wait.until(ExpectedConditions.visibilityOf(nombressoliElement));
							GG_Eventos.writeOnInput(nombressoliElement, nombressoli);
							
							Thread.sleep(1000);

							// Se ingresa Primer Apellido
							WebElement primerapesoliElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.primerApellidoSolicitante);
							wait.until(ExpectedConditions.visibilityOf(primerapesoliElement));
							GG_Eventos.writeOnInput(primerapesoliElement, primerapesoli);
							
							Thread.sleep(1000);

							// Se ingresa Segundo Apellido
							WebElement segundoapesoliElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.segundoApellidoSolicitante);
							wait.until(ExpectedConditions.visibilityOf(segundoapesoliElement));
							GG_Eventos.writeOnInput(segundoapesoliElement, segundoapesoli);
							
							Thread.sleep(1000);

							// Se ingresa Fecha de nacimiento
							WebElement fechanacElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.fechaNacimiento);
							wait.until(ExpectedConditions.visibilityOf(fechanacElement));
							GG_Eventos.writeOnInput(fechanacElement, fechanac);
							GG_Eventos.actionEnterOnElement(driver, fechanacElement);

							Thread.sleep(300);

							// clickeamos sexo
							WebElement tiposex = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptTipoSexo);
							wait.until(ExpectedConditions.visibilityOf(tiposex));
							GG_Eventos.clickButton(tiposex);
							
							Thread.sleep(1000);

							// Seleccionar masculino_femenino
							WebElement tiposexo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optTipoSexo);
							wait.until(ExpectedConditions.visibilityOf(tiposexo));
							GG_Eventos.clickButton(tiposexo);
							
							Thread.sleep(1000);

							// clickeamos Estado Civil
							WebElement estadocivil = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.clickOptEstadoCivil);
							wait.until(ExpectedConditions.visibilityOf(estadocivil));
							GG_Eventos.clickButton(estadocivil);
							
							Thread.sleep(1000);

							WebElement tipoestadocivil = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optEstadoCivil);
							wait.until(ExpectedConditions.visibilityOf(tipoestadocivil));
							GG_Eventos.clickButton(tipoestadocivil);

							// Se ingresa Profesión o actividad
							WebElement profesionElement = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.profesion);
							wait.until(ExpectedConditions.visibilityOf(profesionElement));
							GG_Eventos.writeOnInput(profesionElement, profesion);

							// Click Ingrese correo electrónico
							WebElement btnmail = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optEmailSi);
							wait.until(ExpectedConditions.visibilityOf(btnmail));
							GG_Eventos.clickButton(btnmail);
							
							//Se ingresa correo
							WebElement inputcorreoElement = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optEmailInput);
							wait.until(ExpectedConditions.visibilityOf(inputcorreoElement));
							GG_Eventos.writeOnInput(inputcorreoElement, correo);
							
							WebElement inputcorreo2Element = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optEmailInputCon);
							wait.until(ExpectedConditions.visibilityOf(inputcorreo2Element));
							GG_Eventos.writeOnInput(inputcorreo2Element, correo);
							
							WebElement btnmailPersonal = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optEmailPersonal);
							wait.until(ExpectedConditions.visibilityOf(btnmail));
							GG_Eventos.clickButton(btnmailPersonal);
							
							Thread.sleep(1000);

							// Se ingresa Teléfono móvil
							WebElement numovil = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.numeroMovil);
							wait.until(ExpectedConditions.visibilityOf(numovil));
							GG_Eventos.writeOnInput(numovil, nmovil);

							//Se clickea checkbox que no tiene
							WebElement checkboxLabel = driver.findElement(By.xpath(CC_Localizadores_Flujo_Sagcom.numeroFijoCheckNo));
							checkboxLabel.click();


							// Nivel Educacional
							WebElement educa = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.clickOptNivelEducacional);
							wait.until(ExpectedConditions.visibilityOf(educa));
							GG_Eventos.clickButton(educa);

							WebElement educa2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optNivelEducacionalSuperior);
							wait.until(ExpectedConditions.visibilityOf(educa2));
							GG_Eventos.clickButton(educa2);

							// Region
							WebElement region = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptRegion);
							wait.until(ExpectedConditions.visibilityOf(region));
							GG_Eventos.clickButton(region);

							WebElement regionopcion = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optRegion);
							wait.until(ExpectedConditions.visibilityOf(regionopcion));
							GG_Eventos.clickButton(regionopcion);

							// Provincia
							WebElement provincia = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptProvincia);
							wait.until(ExpectedConditions.visibilityOf(provincia));
							GG_Eventos.clickButton(provincia);
							;

							WebElement provinciaopcion = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optProvincia);
							wait.until(ExpectedConditions.visibilityOf(provinciaopcion));
							GG_Eventos.clickButton(provinciaopcion);

							// Comuna
							WebElement comuna = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptComuna);
							wait.until(ExpectedConditions.visibilityOf(comuna));
							GG_Eventos.clickButton(comuna);

							GG_Eventos.actionScroll(driver,16);

							// Se activa el Scroll hasta llegar a Rancagua
							WebElement opcComuna = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optComuna);
							GG_Eventos.scrollToElementAndClick(driver, opcComuna);

							// Se ingresa Dirección; Calle
							WebElement dire = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.direccion);
							wait.until(ExpectedConditions.visibilityOf(dire));
							GG_Eventos.writeOnInput(dire, direccion);

							// Se ingresa numeral de la dirección
							WebElement nrodir = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.nroDireccion);
							wait.until(ExpectedConditions.visibilityOf(nrodir));
							GG_Eventos.writeOnInput(nrodir, nrodire);

							// Click en boton continuar
							WebElement btncontinuar1 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnContinuar);
							wait.until(ExpectedConditions.elementToBeClickable(btncontinuar1));
							GG_Eventos.clickButton(btncontinuar1);
							
							// Situación laboral
							WebElement situlaboral = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.clickSituacionLaboral);
							wait.until(ExpectedConditions.elementToBeClickable(situlaboral));
							GG_Eventos.clickButton(situlaboral);
							
							//Trabajador dependiente - Funcionario de Atención Primaria de Salud Municipal
							WebElement situlaboral1 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optSituacionLaboralDepeFunAtencion);
							GG_Eventos.scrollToElementAndClick(driver, situlaboral1);
							
							//Se ingresa rut empleador
							WebElement rutEmpleador = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.rutEmpleadorInput);
							wait.until(ExpectedConditions.visibilityOf(rutEmpleador));
							GG_Eventos.writeOnInput(rutEmpleador, rutEmplea);
							
							WebElement razonSocial = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.razonsocialInput);
							wait.until(ExpectedConditions.visibilityOf(razonSocial));
							GG_Eventos.writeOnInput(razonSocial, razon);
							
							// Region
							WebElement region2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptRegionEmpleador);
							wait.until(ExpectedConditions.visibilityOf(region2));
							GG_Eventos.clickButton(region2);

							WebElement regionopcion2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optRegionEmpleador);
							wait.until(ExpectedConditions.visibilityOf(regionopcion2));
							GG_Eventos.clickButton(regionopcion2);

							// Provincia
							WebElement provincia2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptProvinciaEmpleador);
							wait.until(ExpectedConditions.visibilityOf(provincia2));
							GG_Eventos.clickButton(provincia2);
							

							WebElement provinciaopcion2 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optProvinciaEmpleador);
							wait.until(ExpectedConditions.visibilityOf(provinciaopcion2));
							GG_Eventos.clickButton(provinciaopcion2);

							// Comuna
							WebElement comuna2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptComunaEmpleador);
							wait.until(ExpectedConditions.visibilityOf(comuna2));
							GG_Eventos.clickButton(comuna2);

							GG_Eventos.actionScroll(driver,16);

							// Se activa el Scroll hasta llegar a Rancagua
							WebElement opcComuna2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optComunaEmpleador);
							GG_Eventos.scrollToElementAndClick(driver, opcComuna2);

							// Se ingresa Dirección; Calle
							WebElement dire2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.direccionEmpleador);
							wait.until(ExpectedConditions.visibilityOf(dire2));
							GG_Eventos.writeOnInput(dire2, direccion);

							// Se ingresa numeral de la dirección
							WebElement nrodir2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.nroDireccionEmpleador);
							wait.until(ExpectedConditions.visibilityOf(nrodir2));
							GG_Eventos.writeOnInput(nrodir2, nrodire);

							WebElement buttonArchivo1SesionElement = elementFetch.getWebElement("XPATH",
									CC_Localizadores_Flujo_Sagcom.doccobersis1);
							wait.until(ExpectedConditions.elementToBeClickable(buttonArchivo1SesionElement));
							GG_Eventos.clickButton(buttonArchivo1SesionElement);
							Thread.sleep(3000);
							// Enviar ruta del archivo (REEMPLAZA con ruta válida en tu entorno local)
							try {
							    Robot robot = new Robot();

							    // 1️⃣ Esperar a que aparezca el diálogo de archivos
							    Thread.sleep(2000);

							    // 2️⃣ Ruta de la carpeta (desde CC_Parametros)
							    String rutaCarpeta = new File(CC_Parametros.gloDir).getAbsolutePath();

							    // Copiar ruta al portapapeles
							    StringSelection seleccionRuta = new StringSelection(rutaCarpeta);
							    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccionRuta, null);

							    // 3️⃣ Ctrl + L para seleccionar barra de dirección
							    robot.keyPress(KeyEvent.VK_CONTROL);
							    robot.keyPress(KeyEvent.VK_L);
							    robot.keyRelease(KeyEvent.VK_L);
							    robot.keyRelease(KeyEvent.VK_CONTROL);
							    Thread.sleep(300);

							    // 4️⃣ Ctrl + V para pegar la ruta
							    robot.keyPress(KeyEvent.VK_CONTROL);
							    robot.keyPress(KeyEvent.VK_V);
							    robot.keyRelease(KeyEvent.VK_V);
							    robot.keyRelease(KeyEvent.VK_CONTROL);
							    Thread.sleep(300);

							    // 5️⃣ Enter para ir a la carpeta
							    robot.keyPress(KeyEvent.VK_ENTER);
							    robot.keyRelease(KeyEvent.VK_ENTER);
							    System.out.println("Ruta abierta: " + rutaCarpeta);

							    // 6️⃣ Esperar carga de carpeta
							    Thread.sleep(1500);

							    // 7️⃣ Nombre del archivo
							    String nombreArchivo = "Documento.pdf";
							    StringSelection seleccionArchivo = new StringSelection(nombreArchivo);
							    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccionArchivo, null);
							    // 8️⃣ Mover el foco al campo "Nombre de archivo"
							    // Si el foco está en la lista de archivos, bastan 2 TABs
							    for (int i = 0; i < 7; i++) {
							        robot.keyPress(KeyEvent.VK_TAB);
							        robot.keyRelease(KeyEvent.VK_TAB);
							        Thread.sleep(200);
							    }

							    // 9️⃣ Pegar el nombre del archivo
							    robot.keyPress(KeyEvent.VK_CONTROL);
							    robot.keyPress(KeyEvent.VK_V);
							    robot.keyRelease(KeyEvent.VK_V);
							    robot.keyRelease(KeyEvent.VK_CONTROL);
							    Thread.sleep(300);

							    // 🔟 Enter para abrir el archivo
							    robot.keyPress(KeyEvent.VK_ENTER);
							    robot.keyRelease(KeyEvent.VK_ENTER);

							    System.out.println("Archivo cargado: " + nombreArchivo);

							} catch (AWTException | InterruptedException e) {
							    e.printStackTrace();
							}
							Thread.sleep(3000);

							// Institución de salud
							WebElement instsalud = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.clickInstitucionSalud);
							wait.until(ExpectedConditions.elementToBeClickable(instsalud));
							GG_Eventos.clickButton(instsalud);
							
							WebElement instsalud1 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optInstitucionSaludConsalud);
							wait.until(ExpectedConditions.elementToBeClickable(instsalud1));
							GG_Eventos.clickButton(instsalud1);

							// Se ingresa Fecha de afiliación al sistema AFP
							WebElement fechaafp = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.fechaAfiliacionAfp);
							wait.until(ExpectedConditions.visibilityOf(fechaafp));
							GG_Eventos.writeOnInput(fechaafp, fechainafp);
							GG_Eventos.actionEnterOnElement(driver, fechaafp);
							Thread.sleep(300);

							// Click ¿Ha realizado cambio de AFP el afiliado?
							WebElement cambioafp = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcCambioAfp);
							wait.until(ExpectedConditions.elementToBeClickable(cambioafp));
							GG_Eventos.clickButton(cambioafp);

							// Click Se encuentra pensionado por la ley 16.744
							WebElement ley16744 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMutualidad);
							wait.until(ExpectedConditions.elementToBeClickable(ley16744));
							GG_Eventos.clickButton(ley16744);


							WebElement buttonArchivo2SesionElement = elementFetch.getWebElement("XPATH",
									CC_Localizadores_Flujo_Sagcom.doccobersis);
							wait.until(ExpectedConditions.elementToBeClickable(buttonArchivo2SesionElement));
							GG_Eventos.clickButton(buttonArchivo2SesionElement);
							
							Thread.sleep(3000);
							// Enviar ruta del archivo (REEMPLAZA con ruta válida en tu entorno local)
							try {
							    Robot robot = new Robot();

							    // Espera breve para asegurar que se abra el diálogo de archivos
							    Thread.sleep(2000);

							    // Nombre del archivo a cargar (puede ser solo el nombre si ya estás en el directorio correcto)
							    String nombreArchivo1 = "Documento.pdf";  // o la ruta completa

							    // Copiar al portapapeles
							    StringSelection seleccion1 = new StringSelection(nombreArchivo1);
							    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(seleccion1, null);

							    // Ctrl + V
							    robot.keyPress(KeyEvent.VK_CONTROL);
							    robot.keyPress(KeyEvent.VK_V);
							    Thread.sleep(200);
							    robot.keyRelease(KeyEvent.VK_V);
							    robot.keyRelease(KeyEvent.VK_CONTROL);

							    Thread.sleep(500);

							    // Presionar Enter
							    robot.keyPress(KeyEvent.VK_ENTER);
							    robot.keyRelease(KeyEvent.VK_ENTER);

							    System.out.println("Archivo cargado automáticamente: " + nombreArchivo1);

							} catch (AWTException | InterruptedException e) {
							    e.printStackTrace();
							}
							
							Thread.sleep(3000);

							//Compañia Aseguradora
							WebElement companiaAseguradora = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptCompaniaContrato);
							wait.until(ExpectedConditions.visibilityOf(companiaAseguradora ));
							GG_Eventos.clickButton(companiaAseguradora );

							WebElement companiaAsegura = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.optCompaniaContrato);
							wait.until(ExpectedConditions.visibilityOf(companiaAsegura));
							GG_Eventos.clickButton(companiaAsegura);
							
						    WebElement compañiaEsp = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.clickOptCompaniaEspecificar);
						    wait.until(ExpectedConditions.visibilityOf(compañiaEsp));
						    GG_Eventos.clickButton(compañiaEsp);
						    
						    GG_Eventos.actionScroll(driver,10);
							
							WebElement companiaEspecificar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.optCompaniaEspecificar);
							GG_Eventos.scrollToElementAndClick(driver, companiaEspecificar);

							
							// Click ¿Está actualmente acogido a una licencia médica el solicitante?
							WebElement limed = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.conLicencia);
							wait.until(ExpectedConditions.elementToBeClickable(limed));
							GG_Eventos.clickButton(limed);

							// Click btn continuar paso 2
							WebElement btnContinuar2 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnContinuarPaso2);
							wait.until(ExpectedConditions.elementToBeClickable(btnContinuar2));
							GG_Eventos.clickButton(btnContinuar2);
							Thread.sleep(500);
							
							//¿Beneficiario o afiliado incapacitado para comparecer en CM?
							WebElement compafrecerCm = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.comparecerCm);
							wait.until(ExpectedConditions.elementToBeClickable(compafrecerCm));
							GG_Eventos.clickButton(compafrecerCm);

							// Nombre de la persona que verificó la identidad del afiliado en AFP
							WebElement inputPersonaValidaAfiliado = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.nombrePerVerificaIdentidadAfiliado);
							wait.until(ExpectedConditions.visibilityOf(inputPersonaValidaAfiliado));
							GG_Eventos.writeOnInput(inputPersonaValidaAfiliado, personavalidaafiliado);

							// ¿Requiere representación de un tercero?
							WebElement representanteTercero = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.requiereTercero);
							wait.until(ExpectedConditions.elementToBeClickable(representanteTercero));
							GG_Eventos.clickButton(representanteTercero);

							// profesionales que se encuentre adscrito el solicitante
							WebElement nombreAdministradoraSeguro = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.adminDelSeguro);
							wait.until(ExpectedConditions.visibilityOf(nombreAdministradoraSeguro));
							GG_Eventos.writeOnInput(nombreAdministradoraSeguro, administradoradelseguro);

							// Ha sufrido algún accidente del trabajo o enfermedad profesional
							WebElement accidente = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.accidenteTrabajorEnfermedadProfesional);
							wait.until(ExpectedConditions.elementToBeClickable(accidente));
							GG_Eventos.clickButton(accidente);

							// Principal afección o enfermedad por la que solicita este beneficio
							WebElement principalAfeccionOenfermedad = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.afeccionOenfermedad);
							wait.until(ExpectedConditions.visibilityOf(principalAfeccionOenfermedad));
							GG_Eventos.writeOnInput(principalAfeccionOenfermedad, afeccionoenfermedad);

							// establecido por el D.F.L. Nº1, de 2005
							WebElement porcentaje = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.porcentajeAfiliado20);
							wait.until(ExpectedConditions.elementToBeClickable(porcentaje));
							GG_Eventos.clickButton(porcentaje);

							// Click btn continuar paso 3
							WebElement btnContinuar3 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnContinuarPaso3);
							GG_Eventos.clickWithJS(driver, btnContinuar3);
							Thread.sleep(500);

							// Incorporar otros antecedentes
							WebElement masAntecedentes = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.incorporarAntecedentes);
							wait.until(ExpectedConditions.elementToBeClickable(masAntecedentes));
							GG_Eventos.clickButton(masAntecedentes);

							// Click btn continuar paso 4
							WebElement btnContinuar4 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnContinuarPaso4);
							wait.until(ExpectedConditions.elementToBeClickable(btnContinuar4));
							GG_Eventos.clickButton(btnContinuar4);
							
							Thread.sleep(500);

							// Click btn finalizar paso 5
							WebElement btnFinalizar5 = elementFetch.getWebElement("XPATH",CC_Localizadores_Flujo_Sagcom.btnFinalizarPaso5);
							GG_Eventos.clickWithJS(driver, btnFinalizar5);
							
							Thread.sleep(100000);

						} catch (Exception e) {
							GG_Utils.eventFailed(currentEvent, e.getMessage());
						}
					}
			

	public static void Flujo8_AnalisisAdmisibilidad(String rutSolicitante, String xNumero) {
		String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Paso 1: Ir al menú "Mi Trabajo Administrativo"
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajoAdministrativo);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        GG_Eventos.clickButton(miTrabajo);

	        // Paso 2: Seleccionar "Análisis de admisibilidad"
	        WebElement analisis = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.analisisAdmisibilidad);
	        wait.until(ExpectedConditions.elementToBeClickable(analisis));
	        GG_Eventos.clickButton(analisis);

	        // Paso 3: Seleccionar tipo de prioridad "Regular"
	        WebElement prioridadRegular = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.expedienteTipoPrioridad);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", prioridadRegular);
	        wait.until(ExpectedConditions.elementToBeClickable(prioridadRegular));
	        GG_Eventos.clickJavaScript(driver, prioridadRegular);

	        Thread.sleep(3000);

	        // Paso 4: Ingresar el rut del solicitante
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.rutSolicitanteBuscar);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", inputRut);
	        wait.until(ExpectedConditions.visibilityOf(inputRut));
	        wait.until(ExpectedConditions.elementToBeClickable(inputRut));
	        GG_Eventos.writeOnInput(inputRut, rutSolicitante);
	        
	        Thread.sleep(3000);

	        // Paso 5: Click en la lupa para buscar
	        WebElement lupa = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionLupaBuscar);
	        wait.until(ExpectedConditions.elementToBeClickable(lupa));
	        GG_Eventos.clickButton(lupa);

	        Thread.sleep(8000);

	        // Paso 6: Click en "Ver más"
	        WebElement verMas = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionVerMas);
	        wait.until(ExpectedConditions.elementToBeClickable(verMas));
	        GG_Eventos.clickButton(verMas);

	        Thread.sleep(5000);

	        // Scroll para asegurar que todos los elementos se carguen
	        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
	        Thread.sleep(2000);

	     // Click en Admisibilidad del caso - 1er Documento - Si, Aprobar
			WebElement opcclicksiprobar1 = elementFetch.getWebElement("XPATH",
					CC_Localizadores_Flujo_Sagcom.clicksiprobar1);
			wait.until(ExpectedConditions.elementToBeClickable(opcclicksiprobar1));
			GG_Eventos.clickButton(opcclicksiprobar1);
			Thread.sleep(300);

			// Click en Admisibilidad del caso - 2do Documento - Si, Aprobar
			WebElement opcclicksiprobar2 = elementFetch.getWebElement("XPATH",
					CC_Localizadores_Flujo_Sagcom.clicksiprobar2);
			wait.until(ExpectedConditions.elementToBeClickable(opcclicksiprobar2));
			GG_Eventos.clickButton(opcclicksiprobar2);
			Thread.sleep(300);


	        Thread.sleep(5000);
	        
	        // Paso 8: Seleccionar "Aceptar" (en admisibilidad)
	        WebElement radioAceptar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.radioAdmisibilidadAceptar_F8);
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(CC_Localizadores_Flujo_Sagcom.radioAdmisibilidadAceptar_F8)));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", radioAceptar);
	        GG_Eventos.clickJavaScript(driver, radioAceptar);
	        GG_Utils.outputInfo("[o]Se hizo clic en el radio 'Aceptar'.");
	        
	        Thread.sleep(5000);


	        // Paso 9: Confirmar la acción
	        WebElement confirmar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnConfirmar);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", confirmar);
	        wait.until(ExpectedConditions.elementToBeClickable(confirmar));
	        GG_Eventos.clickJavaScript(driver, confirmar);

	        Thread.sleep(100000);

	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
   }
	
	public static void asignarMedicoAlCaso(String rutSolicitante, String nombreMedico, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 1: Ir a "Mi trabajo"
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajo);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        GG_Eventos.clickButton(miTrabajo);
	
	        // Paso 2: Scroll hasta “Mis expedientes”
	        GG_Eventos.actionScroll(driver, 15);
	        Thread.sleep(1000);
	
	        // Paso 3: Ir a "Asignar Médico"
	        WebElement asignarMedico = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionAsignarMedico);
	        wait.until(ExpectedConditions.elementToBeClickable(asignarMedico));
	        GG_Eventos.clickButton(asignarMedico);
	        Thread.sleep(1000);
	
	        // Paso 4: Seleccionar prioridad "Regular"
	        WebElement prioridadRegular = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionRegular);
	        wait.until(ExpectedConditions.elementToBeClickable(prioridadRegular));
	        GG_Eventos.clickButton(prioridadRegular);
	        Thread.sleep(3000);
	
	        // Paso 5: Buscar solicitante por RUT
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.inputBuscarRutSolicitante);
	        wait.until(ExpectedConditions.visibilityOf(inputRut));
	        GG_Eventos.writeOnInput(inputRut, rutSolicitante);
	        Thread.sleep(3000);
	
	        // Paso 6: Clic en lupa
	        WebElement btnBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnLupaBuscarMedico);
	        wait.until(ExpectedConditions.elementToBeClickable(btnBuscar));
	        GG_Eventos.clickButton(btnBuscar);
	        Thread.sleep(4000);
	
	        // Paso 7: Clic en acciones
	        WebElement btnAcciones = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnAccionesSolicitante);
	        wait.until(ExpectedConditions.elementToBeClickable(btnAcciones));
	        GG_Eventos.clickButton(btnAcciones);
	
	        // Paso 8: Clic en "Modificar"
	        WebElement btnModificar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnModificar);
	        wait.until(ExpectedConditions.elementToBeClickable(btnModificar));
	        GG_Eventos.clickButton(btnModificar);
	        Thread.sleep(5000); 
	        // Paso 9: Scroll hasta pestaña “Gestión del expediente”
	        GG_Eventos.actionScroll(driver, 10);
	
	        Thread.sleep(1000);
	
	        // Paso 10: Esperar campo de búsqueda de médico
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(CC_Localizadores_Flujo_Sagcom.inputBuscarMedicoPorNombre)));
	        GG_Eventos.actionScroll(driver, 5);
	        Thread.sleep(1000);
	
	        WebElement inputBuscarMedico = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.inputBuscarMedicoPorNombre);
	        wait.until(ExpectedConditions.visibilityOf(inputBuscarMedico));
	        wait.until(ExpectedConditions.elementToBeClickable(inputBuscarMedico));
	
	        if (inputBuscarMedico.isDisplayed() && inputBuscarMedico.isEnabled()) {
	            GG_Eventos.writeOnInput(inputBuscarMedico, nombreMedico);
	        } else {
	            GG_Utils.eventFailed(currentEvent, "El campo de búsqueda de médico no está habilitado o visible.");
	            return;
	        }
	
	        // Paso 11: Clic en lupa
	        WebElement btnLupa = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnLupaBuscarMedico);
	        wait.until(ExpectedConditions.elementToBeClickable(btnLupa));
	        GG_Eventos.clickButton(btnLupa);
	        Thread.sleep(3000);
	
	        // Paso 12: Seleccionar médico propuesto por nombre
	        String xpathRadio = String.format(CC_Localizadores_Flujo_Sagcom.radioSeleccionarMedicoPorNombre, nombreMedico);
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpathRadio)));
	        Thread.sleep(5000);
	        
	        WebElement radioMedico = elementFetch.getWebElement("XPATH", xpathRadio);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", radioMedico);
	        Thread.sleep(5000);
	
	        // Forzar clic si no está seleccionado
	        if (!radioMedico.isSelected()) {
	            GG_Eventos.clickJavaScript(driver, radioMedico);
	            Thread.sleep(5000);
	
	            // Verificar selección
	            if (radioMedico.isSelected()) {
	                GG_Utils.outputInfo("Se ha seleccionado al médico: " + nombreMedico);
	            } else {
	                GG_Utils.eventFailed(currentEvent, "El médico '" + nombreMedico + "' no fue marcado tras el clic.");
	                return;
	            }
	        } else {
	            GG_Utils.outputInfo("El médico ya estaba previamente seleccionado: " + nombreMedico);
	        }
	
	        // Paso 13: Confirmar médico
	        WebElement btnConfirmar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnConfirmarMedico);
	        wait.until(ExpectedConditions.elementToBeClickable(btnConfirmar));
	        GG_Eventos.clickButton(btnConfirmar);
	        GG_Utils.outputInfo("Confirmación enviada para el médico: " + nombreMedico);
	    
	        Thread.sleep(100000);
	        
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}

	public static void flujo11_parte1(String rutSolicitante, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 1: Ir a “Mi trabajo administrativo”
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajoAdministrativo);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        GG_Eventos.clickButton(miTrabajo);
	
	        // Paso 2: Ir a “Citaciones”
	        WebElement citaciones = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionCitaciones);
	        wait.until(ExpectedConditions.elementToBeClickable(citaciones));
	        GG_Eventos.clickButton(citaciones);
	
	        // Paso 3: Seleccionar prioridad “Regular”
	        WebElement prioridad = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.expedienteTipoPrioridad1);
	        GG_Eventos.validaObjetoIsSelect(driver, prioridad);
	        Thread.sleep(3000);
	
	        // Paso 4: Buscar por RUT
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.rutSolicitanteBuscar);
	        wait.until(ExpectedConditions.visibilityOf(inputRut));
	        GG_Eventos.writeOnInput(inputRut, rutSolicitante);
	
	        WebElement lupaBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionLupaBuscar);
	        wait.until(ExpectedConditions.elementToBeClickable(lupaBuscar));
	        GG_Eventos.clickButton(lupaBuscar);
	        Thread.sleep(3000);
	
	        // Paso 5: Buscar botón “Acciones” del médico Lautaro
	        String nombreMedicoBuscado = "Lautaro Martinez Perez";
	        String xpathAcciones = String.format("//table/tbody/tr[td[5][normalize-space(text())='%s']]//button[contains(., 'Acciones')]", nombreMedicoBuscado);
	        WebElement btnAcciones = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathAcciones)));
	
	        // Hover para desplegar menú
	        Actions hover = new Actions(driver);
	        hover.moveToElement(btnAcciones).perform();
	        Thread.sleep(1000);
	        btnAcciones.click();
	
	        // Paso 6: Click en “Reasignar”
	        WebElement reasignar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcClickReasignar);
	        wait.until(ExpectedConditions.elementToBeClickable(reasignar));
	        GG_Eventos.clickButton(reasignar);
	        Thread.sleep(300);
	
	        // Paso 7: Seleccionar médico “Gustavo Guerra Soto”
	        WebElement medicoLista = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(CC_Localizadores_Flujo_Sagcom.clickOptMedico)));
	        medicoLista.click();
	
	        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".ant-select-dropdown")));
	        WebElement medico = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(CC_Localizadores_Flujo_Sagcom.optMedico)));
	        medico.click();
	
	        // Paso 8: Seleccionar primer turno
	        List<WebElement> radioButtons = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(CC_Localizadores_Flujo_Sagcom.primerTurno)));
	        if (!radioButtons.isEmpty()) {
	            WebElement primerRadioButton = radioButtons.get(0);
	            if (primerRadioButton.isDisplayed() && primerRadioButton.isEnabled()) {
	                primerRadioButton.click();
	            }
	        }
	
	        // Paso 9: Motivo de reasignación
	        WebElement motivoTextarea = wait.until(ExpectedConditions.elementToBeClickable(By.id("motivoCambioTurno")));
	        motivoTextarea.clear();
	        motivoTextarea.sendKeys("Sin tiempo para asistir");
	
	        // Paso 10: Confirmar
	        WebElement confirmarReasignar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.confirmarReasignar);
	        wait.until(ExpectedConditions.elementToBeClickable(confirmarReasignar));
	        GG_Eventos.clickButton(confirmarReasignar);
	
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(CC_Localizadores_Flujo_Sagcom.confirmarReasignar)));
	
	        Thread.sleep(10000);
	        
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}

	public static void flujo11_parte2(String rutSolicitante, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();

	        // Paso 3: Buscar botón “Acciones” del médico Gustavo Guerra Soto
	        String nombreMedicoAsignado = "Gustavo Guerra Soto";
	        String xpathAcciones = String.format("//table/tbody/tr[td[5][normalize-space(text())='%s']]//button[contains(., 'Acciones')]", nombreMedicoAsignado);
	        WebElement acciones = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathAcciones)));
	        GG_Eventos.clickButton(acciones);
	
	        // Paso 4: Click en “Gestionar citación”
	        WebElement gestionarCitacion = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.gestionarCitacion);
	        wait.until(ExpectedConditions.elementToBeClickable(gestionarCitacion));
	        GG_Eventos.clickButton(gestionarCitacion);
	
	        // Paso 5: Scroll hacia arriba para visibilidad
	        GG_Eventos.actionScroll(driver, -300);
	        Thread.sleep(1000);
	
	        // Paso 6: Verificar y marcar checkbox “Entrevista telefónica” si es necesario
	        WebElement checkboxEntrevista = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.checkboxEntrevistaTelefonica);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkboxEntrevista);
	        boolean isChecked = checkboxEntrevista.getAttribute("checked") != null;
	        if (isChecked) {
	            GG_Utils.outputInfo("El checkbox 'Entrevista telefónica' ya está marcado.");
	        } else {
	            GG_Utils.outputInfo("El checkbox 'Entrevista telefónica' NO está marcado. Se procederá a marcarlo.");
	            checkboxEntrevista.click();
	            Thread.sleep(1000);
	            GG_Utils.outputInfo("Checkbox marcado exitosamente.");
	        }
	
	        // Paso 7: Click en “Previsualizar Carta”
	        WebElement btnPrevisualizar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnPrevisualizarCarta);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btnPrevisualizar);
	        wait.until(ExpectedConditions.elementToBeClickable(btnPrevisualizar));
	        btnPrevisualizar.click();
	        Thread.sleep(1000);
	
	        // Paso 8: Scroll hacia abajo y esperar
	        GG_Eventos.actionScroll(driver, 10);
	        Thread.sleep(1000);
	
	        // Paso 9: Click en “Descargar documento”
	        WebElement btnDescargar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnDescargarDocumento);
	        wait.until(ExpectedConditions.elementToBeClickable(btnDescargar));
	        btnDescargar.click();
	
	        // Paso 10: Click en “Confirmar Cita”
	        WebElement btnConfirmarCita = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnConfirmarCita);
	        wait.until(ExpectedConditions.elementToBeClickable(btnConfirmarCita));
	        btnConfirmarCita.click();
	
	        Thread.sleep(100000);
	
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}

	public static void flujo12_parte1(String rutAfiliado, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 1: Ir a “Mi trabajo administrativo”
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajoAdministrativo_F12);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        GG_Eventos.clickButton(miTrabajo);
	        Thread.sleep(1000);
	
	        // Paso 2: Ir a “Confirmar asistencia a evaluaciones médicas”
	        GG_Eventos.actionScroll(driver, 10);
	        WebElement asistencia = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.asistenciaEvaluacionesMedicas_F12);
	        wait.until(ExpectedConditions.elementToBeClickable(asistencia));
	        GG_Eventos.clickButton(asistencia);
	        Thread.sleep(1000);
	
	        // Paso 3: Verificar “Comisiones” = “Rancagua”
	        WebElement comisiones = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.comisionRancagua_F12);
	        wait.until(ExpectedConditions.visibilityOf(comisiones));
	        String textoComision = comisiones.getText();
	        GG_Validations.trueBooleanCondition(
	            textoComision.equalsIgnoreCase("Rancagua"),
	            "Comisión seleccionada correctamente: " + textoComision,
	            "Comisión incorrecta: " + textoComision,
	            currentEvent
	        );
	        Thread.sleep(1000);
	
	        // Paso 4: Verificar “Modalidad de evaluación médica” = “Telefónica”
	        WebElement modalidad = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.modalidadTelefonica_F12);
	        GG_Eventos.clickButton(modalidad);
	        Thread.sleep(2000);
	
	        // Paso 5: Buscar al solicitante por Rut
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.inputBuscarRut_F12);
	        GG_Eventos.writeOnInput(inputRut, rutAfiliado);
	        Thread.sleep(5000);
	
	        WebElement lupaBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnBuscarRut_F12);
	        GG_Eventos.clickButton(lupaBuscar);
	        Thread.sleep(5000);
	
	        // Paso 6: Acciones → Inasistencia médica
	        WebElement acciones = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnAccionesTabla_F12);
	        wait.until(ExpectedConditions.elementToBeClickable(acciones));
	        Actions action = new Actions(driver);
	        action.moveToElement(acciones).perform();
	        Thread.sleep(4000);
	
	        WebElement inasistencia = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionInasistenciaMedica_F12);
	        wait.until(ExpectedConditions.visibilityOf(inasistencia));
	        GG_Eventos.clickButton(inasistencia);
	        Thread.sleep(4000);
	
	        // Paso 7: Reagendar evaluación médica
	        WebElement radioHora = wait.until(ExpectedConditions.presenceOfElementLocated(
	            By.xpath(CC_Localizadores_Flujo_Sagcom.radioPrimeraHoraDisponible_F12)
	        ));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", radioHora);
	        Thread.sleep(5000);
	        GG_Eventos.clickButton(radioHora);
	        Thread.sleep(5000);
	
	        WebElement btnGuardar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnGuardarReagendamiento_F12);
	        GG_Eventos.clickButton(btnGuardar);
	        Thread.sleep(5000);
	        
	        Thread.sleep(10000);
	
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	} 

	public static void flujo12_parte2(String rutAfiliado, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 1: Ir a “Mi trabajo administrativo”
	        GG_Eventos.actionScroll(driver, -300); // scroll hacia arriba
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajoAdministrativo_F12);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        GG_Eventos.clickButton(miTrabajo);
	        Thread.sleep(1000);
	
	        // Paso 2: Ir a “Citaciones”
	        WebElement citaciones = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.menuCitaciones_F12);
	        GG_Eventos.clickButton(citaciones);
	        Thread.sleep(4000);
	
	        // Paso 3: Marcar “Regular” si no está seleccionada
	        WebElement prioridad = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.prioridadRegular_F12);
	        wait.until(ExpectedConditions.visibilityOf(prioridad));
	        WebElement labelPadre = prioridad.findElement(By.xpath("./.."));
	        String clase = labelPadre.getAttribute("class");
	        boolean isSelected = clase != null && clase.contains("ant-radio-button-wrapper-checked");
	        if (!isSelected) {
	            GG_Utils.outputInfo("La opción 'Regular' no está seleccionada. Se procederá a seleccionarla.");
	            GG_Eventos.clickButton(prioridad);
	            Thread.sleep(2000);
	        } else {
	            GG_Utils.outputInfo("La opción 'Regular' ya está seleccionada. No se requiere acción.");
	        }
	
	        // Paso 4: Buscar al solicitante por Rut
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.inputBuscarRut_F12);
	        GG_Eventos.writeOnInput(inputRut, rutAfiliado);
	        Thread.sleep(5000);
	
	        WebElement lupaBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnBuscarRut_F12);
	        GG_Eventos.clickButton(lupaBuscar);
	        Thread.sleep(5000);
	
	        // Paso 5: Buscar botón “Acciones” del médico Gustavo Guerra Soto
	        String nombreMedicoAsignado = "Gustavo Guerra Soto";
	        String xpathAcciones = String.format("//table/tbody/tr[td[5][normalize-space(text())='%s']]//button[contains(., 'Acciones')]", nombreMedicoAsignado);
	        WebElement accionesReagendar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathAcciones)));
	
	        // Hover para desplegar menú
	        Actions hoverReagendar = new Actions(driver);
	        hoverReagendar.moveToElement(accionesReagendar).perform();
	        Thread.sleep(1000);
	
	        // Paso 6: Click en “Reagendar”
	        WebElement opcionReagendar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionReagendarDropdown_F12);
	        wait.until(ExpectedConditions.visibilityOf(opcionReagendar));
	        GG_Eventos.clickButton(opcionReagendar);
	        Thread.sleep(3000);
	
	        // Paso 7: Seleccionar nueva hora y confirmar
	        WebElement radioHora2 = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.radioPrimeraHoraDisponible_F12);
	        GG_Eventos.clickButton(radioHora2);
	
	        WebElement confirmarHora = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnConfirmarHora_F12);
	        GG_Eventos.clickButton(confirmarHora);
	        Thread.sleep(4000);
	        
	        Thread.sleep(10000);
	
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}

	public static void flujo12_parte3(String rutAfiliado, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 3: Marcar “Regular” si no está seleccionada
	        WebElement prioridad = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.prioridadRegular_F12);
	        wait.until(ExpectedConditions.visibilityOf(prioridad));
	        WebElement labelPadre = prioridad.findElement(By.xpath("./.."));
	        String clase = labelPadre.getAttribute("class");
	        boolean isSelected = clase != null && clase.contains("ant-radio-button-wrapper-checked");
	        if (!isSelected) {
	            GG_Utils.outputInfo("La opción 'Regular' no está seleccionada. Se procederá a seleccionarla.");
	            GG_Eventos.clickButton(prioridad);
	            Thread.sleep(2000);
	        }
	
	        // Paso 4: Rebuscar el RUT para refrescar la tabla
	        GG_Utils.outputInfo("Esperando que el sistema actualice la tabla después del reagendamiento...");
	        Thread.sleep(10000);
	        GG_Utils.outputInfo("Rebuscando el RUT para refrescar la tabla de citaciones.");
	        WebElement inputRut = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.inputBuscarRut_F12);
	        wait.until(ExpectedConditions.visibilityOf(inputRut));
	        GG_Eventos.writeOnInput(inputRut, rutAfiliado);
	        WebElement lupaBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnBuscarRut_F12);
	        wait.until(ExpectedConditions.elementToBeClickable(lupaBuscar));
	        GG_Eventos.clickButton(lupaBuscar);
	        Thread.sleep(5000);
	
	
	     // Paso 5: Buscar botón “Acciones” del médico Gustavo Guerra Soto
	             String nombreMedicoAsignado = "Gustavo Guerra Soto";
	             String xpathAcciones = String.format("//table/tbody/tr[td[5][normalize-space(text())='%s']]//button[contains(., 'Acciones')]", nombreMedicoAsignado);
	             WebElement acciones = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathAcciones)));
	             GG_Eventos.clickButton(acciones);
	
	             // Paso 6: Click en “Gestionar citación”
	             WebElement gestionar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcionGestionarCitacion_F12);
	             wait.until(ExpectedConditions.elementToBeClickable(gestionar));
	             GG_Eventos.clickButton(gestionar);
	
	             // Paso 7: Verificar y marcar checkbox “Entrevista telefónica”
	             GG_Utils.outputInfo("Verificando el estado del checkbox 'Entrevista telefónica'.");
	             GG_Eventos.actionScroll(driver, -300);
	             WebElement checkbox = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.checkboxEntrevistaTelefonica_F12);
	             boolean isChecked = checkbox.getAttribute("checked") != null;
	             if (isChecked) {
	                 GG_Utils.outputInfo("El checkbox 'Entrevista telefónica' ya está marcado.");
	             } else {
	                 GG_Utils.outputInfo("El checkbox 'Entrevista telefónica' NO está marcado. Se procederá a marcarlo.");
	                 GG_Eventos.clickButton(checkbox);
	                 Thread.sleep(1000);
	                 GG_Utils.outputInfo("Checkbox marcado exitosamente.");
	             }
	             GG_Validations.trueBooleanCondition(
	                 checkbox.getAttribute("checked") != null,
	                 "Checkbox 'Entrevista telefónica' está marcado.",
	                 "Checkbox no está marcado.",
	                 currentEvent
	             );
	
	             // Paso 8: Previsualizar carta
	             WebElement previsualizar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnPrevisualizarCarta_F12);
	             wait.until(ExpectedConditions.elementToBeClickable(previsualizar));
	             GG_Eventos.clickButton(previsualizar);
	             Thread.sleep(9000);
	             
	
	             //Paso 8.1: Descargar el archivo
	             WebElement btnDescargar = driver.findElement(By.xpath("//*[@id='root']/div/section/main/div/div/div/div[2]/div/div/div[1]/button"));
	             wait.until(ExpectedConditions.elementToBeClickable(btnDescargar));
	             GG_Eventos.clickButton(btnDescargar);
	             Thread.sleep(3000);
	
	
	             // Paso 9: Confirmar cita
	             WebElement confirmarCita = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnConfirmarCita_F12);
	             wait.until(ExpectedConditions.elementToBeClickable(confirmarCita));
	             GG_Eventos.clickButton(confirmarCita);
	             Thread.sleep(9000);
	             
	             Thread.sleep(100000);
	
	         } catch (Exception e) {
	             GG_Utils.eventFailed(currentEvent, e.getMessage());
	         }
	}

	public static void flujo13(String rutAfiliado, String xNumero) {
	    String currentEvent = new Throwable().getStackTrace()[0].getMethodName();
	    try {
	        GG_Utils.outputInfo(xNumero + ") PASO FUNCIONAL iniciado: " + currentEvent);
	        WebDriverWait wait = new WebDriverWait(driver, 50);
	        GG_ElementFetch elementFetch = new GG_ElementFetch();
	
	        // Paso 1: Ir a “Mi trabajo administrativo”
	        WebElement miTrabajo = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.opcMiTrabajoAdministrativo_F13);
	        wait.until(ExpectedConditions.elementToBeClickable(miTrabajo));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", miTrabajo);
	        GG_Eventos.clickJavaScript(driver, miTrabajo);
	        Thread.sleep(1000);
	
	        // Paso 2: Ir a “Confirmar asistencia a evaluaciones médicas”
	        WebElement asistencia = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.asistenciaEvaluacionesMedicas_F13);
	        wait.until(ExpectedConditions.elementToBeClickable(asistencia));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", asistencia);
	        GG_Eventos.clickJavaScript(driver, asistencia);
	        Thread.sleep(1500);
	
	        // Paso 3: Validar comisión “Rancagua”
	        try {
	            WebElement comisionActual = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(CC_Localizadores_Flujo_Sagcom.comisionRancagua_F13)));
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", comisionActual);
	            wait.until(ExpectedConditions.visibilityOf(comisionActual));
	            String textoComision = comisionActual.getText().trim();
	            if (textoComision.equalsIgnoreCase("Rancagua")) {
	                GG_Utils.outputInfo("Comisión ya seleccionada: " + textoComision);
	            } else {
	                GG_Utils.outputInfo("Comisión diferente a Rancagua: " + textoComision);
	            }
	            Thread.sleep(1000);
	        } catch (Exception e) {
	            GG_Utils.outputInfo("No se encontró la comisión 'Rancagua'. Puede que no esté cargada o visible.");
	        }
	
	        // Paso 4: Seleccionar modalidad “Telefónica”
	        WebElement modalidad = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.modalidadTelefonica_F13);
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", modalidad);
	        wait.until(ExpectedConditions.elementToBeClickable(modalidad));
	        GG_Eventos.clickJavaScript(driver, modalidad);
	        Thread.sleep(5000);
	        
	        WebElement inputrutBuscarmedpresi = elementFetch.getWebElement("XPATH",
	        		CC_Localizadores_Flujo_Sagcom.inputBuscarRut_F13);
			wait.until(ExpectedConditions.visibilityOf(inputrutBuscarmedpresi));
			GG_Eventos.writeOnInput(inputrutBuscarmedpresi, rutAfiliado);
			Thread.sleep(9000);
	        // Paso 5: Ingresar RUT
	
	        // Paso 6: Buscar con lupa
	        WebElement lupaBuscar = elementFetch.getWebElement("XPATH", CC_Localizadores_Flujo_Sagcom.btnBuscarRut_F13);
	        wait.until(ExpectedConditions.elementToBeClickable(lupaBuscar));
	        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", lupaBuscar);
	        GG_Eventos.clickJavaScript(driver, lupaBuscar);
	        Thread.sleep(5000);
	     // Paso 7: Buscar botón “Acciones” del afiliado encontrado
	        String xpathAcciones = CC_Localizadores_Flujo_Sagcom.btnAccionesTabla_F13; // XPATH genérico del botón
	        WebElement acciones = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpathAcciones)));
	
	        // Hover para desplegar menú
	        Actions hoverAcciones = new Actions(driver);
	        hoverAcciones.moveToElement(acciones).perform();
	        Thread.sleep(1000);
	
	     // Paso 8: Click en “Confirmar asist
	        Thread.sleep(3000);
	        // Paso 8: Confirmar asistencia
	        WebElement btnConfirmar1 = elementFetch.getWebElement("XPATH", 
	        		CC_Localizadores_Flujo_Sagcom.btnConfirmar1);
	        wait.until(ExpectedConditions.elementToBeClickable(btnConfirmar1));
	        GG_Eventos.clickButton(btnConfirmar1);
	        Thread.sleep(3000);
	
	        // Paso 9: Confirmar en popup
	        try {
	            By popupConfirmar = By.xpath("//div[contains(@class,'ant-modal')]//button[span[contains(text(),'Sí')]]");
	            WebElement btnPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(popupConfirmar));
	            GG_Utils.outputInfo("Popup de confirmación visible. Procediendo a confirmar asistencia.");
	            GG_Eventos.clickJavaScript(driver, btnPopup);
	        } catch (Exception e) {
	            GG_Utils.outputInfo("No apareció el popup de confirmación de asistencia.");
	        }
	
	    } catch (Exception e) {
	        GG_Utils.eventFailed(currentEvent, e.getMessage());
	    }
	}

}

