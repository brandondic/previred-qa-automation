package test.java.previred;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

//import main.java.pageEvents.CC_PasosFuncionales;
import main.java.pageEvents.Camino_Feliz_Flujo_Sagcom;
import main.java.pageObjects.CC_Localizadores_Flujo_Sagcom;
import main.java.utils.GG_ElementFetch;
import main.java.utils.GG_Eventos;
import main.java.utils.GG_OpenCSV;
import main.java.utils.GG_Utils;

import java.io.IOException;
import com.opencsv.exceptions.CsvValidationException;

public class CU0008_InasistenciaMedica_CambiodeMédicoasignado_Reagendamiento extends CC_Test {


	@Test(enabled = false, dataProvider = "Data",priority = 1)
	public void Flujo_Sagcom(String args[]) throws InterruptedException {

		GG_Utils.infoTestCase("Ingreso de Solicitud Flujo SAGCOM 8", "Validar el ingreso de una solicitud flujo 1 al 6");
		Camino_Feliz_Flujo_Sagcom.iniciarSesion(args[0], args[1], "1");
		Camino_Feliz_Flujo_Sagcom.iniciarSolicitud(args[2], args[3], args[5], args[6], args[7], args[8],args[9], args[10], args[12], args[13], args[14], args[15], args[16], args[17], args[18], args[19],args[20], "2");
	}

	@DataProvider(name = "Data")
	public Object[][] cargarDatos() throws IOException, CsvValidationException {

		return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 21);
		
	}

	@Test(enabled = false, dataProvider = "Data7y8", priority = 2)
	public void Flujo8_AnalisisAdmisibilidad(String args[]) throws InterruptedException {
	    GG_Utils.infoTestCase("Flujo SAGCOM 8", "Validar análisis de admisibilidad con datos desde CSV");

	    Camino_Feliz_Flujo_Sagcom.iniciarSesionAdministrativo(args[22], args[23], "1");
	    Camino_Feliz_Flujo_Sagcom.Flujo8_AnalisisAdmisibilidad(args[2], "2");
	}

	@DataProvider(name = "Data7y8")
	public Object[][] cargarDatos1() throws IOException, CsvValidationException {
	    return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 24); 
	}

	@Test(enabled = false, dataProvider = "Data9y10", priority = 3)
	public void pruebaFlujo10_AsignarNuevoMedicoCU008(String args[]) throws InterruptedException {
	    GG_Utils.infoTestCase("Flujo 10 - Asignación médico CU008", "Validar asignación de nuevo médico a afiliado");

	    Camino_Feliz_Flujo_Sagcom.iniciarSesionMedicoPresidente(args[24], args[25], "1");
	    Camino_Feliz_Flujo_Sagcom.asignarMedicoAlCaso(args[2],args[21], "2");
	}

	@DataProvider(name = "Data9y10")
	public Object[][] cargarDatos2() throws IOException, CsvValidationException {
	    return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 26); 
	}
	
	@Test(enabled = false, dataProvider = "Data11", priority = 4)
	public void pruebaFlujo11_AsignarNuevoMedicoCU008(String args[]) throws InterruptedException {
	    GG_Utils.infoTestCase("Flujo 11 - Asignación médico CU008", "Gestionar cita ");

	    Camino_Feliz_Flujo_Sagcom.iniciarSesionAdministrativo(args[22], args[23], "1");
	    Camino_Feliz_Flujo_Sagcom.flujo11_parte1(args[2], "2");
	    Camino_Feliz_Flujo_Sagcom.flujo11_parte2(args[2], "3");
	}

	@DataProvider(name = "Data11")
	public Object[][] cargarDatos3() throws IOException, CsvValidationException {
	    return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 24); 
	}
	
	@Test(enabled = false, dataProvider = "Data12", priority = 5)
	public void pruebaFlujo12_ConfirmarYReagendar(String args[]) throws InterruptedException {
	    GG_Utils.infoTestCase("Flujo 12 - Confirmar asistencia y reagendar", "Validar reagendamiento y gestión de citación");

	    Camino_Feliz_Flujo_Sagcom.iniciarSesionAdministrativo(args[22], args[23], "1");
	    Camino_Feliz_Flujo_Sagcom.flujo12_parte1(args[2], "2");
	    Camino_Feliz_Flujo_Sagcom.flujo12_parte2(args[2], "3");
	    Camino_Feliz_Flujo_Sagcom.flujo12_parte3(args[2], "4");
	}

	@DataProvider(name = "Data12")
	public Object[][] cargarDatos4() throws IOException, CsvValidationException {
	    return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 24); 
	}
	
	@Test(enabled = true, dataProvider = "Data13", priority = 6)
	public void pruebaFlujo13_ConfirmarAsistencia(String args[]) throws InterruptedException {
	    GG_Utils.infoTestCase("Flujo 13 - Confirmar asistencia directa", "Validar confirmación de asistencia médica");

	    Camino_Feliz_Flujo_Sagcom.iniciarSesionAdministrativo(args[22], args[23], "1");
	    Camino_Feliz_Flujo_Sagcom.flujo13(args[2], "2");
	}

	@DataProvider(name = "Data13")
	public Object[][] cargarDatos5() throws IOException, CsvValidationException {
	    return GG_OpenCSV.getCSVParameters("Flujo_Sagcom.csv", 24); 
	}
}


