package Steps;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;

import java.time.Duration;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import Page.HomePage;

@RunWith(SerenityRunner.class)
public class PasosTest {

    @Managed
    WebDriver driver;
    
    @Steps
    HomePage homePage;

    @Before
    public void setup() {
        // Forzar que WebDriverManager configure ChromeDriver
        WebDriverManager.chromedriver().setup();
    }

    @Test
    public void url() {
    	homePage.abrirPagina(); // Usando el Page Object
    	homePage.menuLaptopButtonClick();
    	homePage.laptopsImagesClick();
    	homePage.addToCardButtonClick();
    	
    	
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	// Espera hasta que la alerta esté presente
    	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
    	
    	// Cambiar al alert
    	//Alert alert = driver.switchTo().alert();

    	// Aceptar (OK)
    	alert.accept();
    	
    	homePage.homeLogoClick();
    	homePage.menuMonitorButtonClick();
    	homePage.monitorsImagesClick();
    	homePage.addToCardButtonClick();
    	
    	// Espera hasta que la alerta esté presente
    	Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
    	
    	// Aceptar (OK)
    	alert2.accept();
    	
    	homePage.menuSuperiorCartClick();
    	homePage.placeOrderButtonClick();
    	homePage.nameTextBoxInput("jose");
    	homePage.countryTextBoxInput("Chile");
    	homePage.cityTextBoxInput("Santiago");
    	homePage.creditcardTextBoxInput("222222222");
    	homePage.monthTextBoxInput("Marzo");
    	homePage.yearTextBoxInput("2026");
    	homePage.purchaseButtonInput();
    	homePage.okButtonInput();
    	
    	try {
    	    Thread.sleep(2000);  // 5000 milisegundos = 2 segundos
    	} catch (InterruptedException e) {
    	    e.printStackTrace();
    	}
    }
    
    
}

