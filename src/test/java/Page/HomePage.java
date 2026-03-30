package Page;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.annotations.findby.FindBy;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class HomePage extends PageObject {

    // Ejemplo de localización de un elemento (opcional)
	
    public void abrirPagina() {
        getDriver().get("https://www.demoblaze.com");
    }
 	
	@FindBy(xpath = "//*[@id='itemc']")
	private List<WebElement> menuButton;
	
	@FindBy(xpath = "//a[@href='prod.html?idp_=13']")
	private WebElement laptopsImages;
	
	@FindBy(xpath = "(//*[@class='btn btn-success btn-lg'])")
	private WebElement addToCardButton;
	
	@FindBy(xpath = "//*[@id='nava']")
	private WebElement homeLogo;
	
	@FindBy(xpath = "//*[@class='nav-item']")
	private List<WebElement> menuSuperiorButton;
	
	@FindBy(xpath = "//a[@href='prod.html?idp_=14']")
	private WebElement monitorsImages;
	
	@FindBy(xpath = "//*[@class='btn btn-success']")
	private WebElement placeOrderButton;
	
	@FindBy(id = "name")
	private WebElement nameTextBox;
	
	@FindBy(id = "country")
	private WebElement countryTextBox;
	
	@FindBy(id = "city")
	private WebElement cityTextBox;
	
	@FindBy(id = "card")
	private WebElement creditcardTextBox;	
	
	@FindBy(id = "month")
	private WebElement monthTextBox;
	
	@FindBy(id = "year")
	private WebElement yearTextBox;

	@FindBy(xpath = "//button[text()='Purchase']")
	private WebElement purchaseButton;
	
	@FindBy(xpath = "//*[@class='confirm btn btn-lg btn-primary']")
	private WebElement okButton;
	
	
	
    public void menuLaptopButtonClick() {
    	menuButton.get(1).click();
    }
    
    public void laptopsImagesClick() {
    	laptopsImages.click();
    }
    
    public void addToCardButtonClick() {
    	addToCardButton.click();
    }
    
    public void menuSuperiorCartClick() {
    	menuSuperiorButton.get(2).click();
    }
    
    public void homeLogoClick() {
    	homeLogo.click();
    }
    
    public void menuMonitorButtonClick() {
    	menuButton.get(2).click();
    }
    
    public void monitorsImagesClick() {
    	monitorsImages.click();
    }
    
    public void placeOrderButtonClick() {
    	placeOrderButton.click();
    }
    
    public void nameTextBoxInput(String nombre) {
    	nameTextBox.sendKeys(nombre);
    }
    
    public void countryTextBoxInput(String pais) {
    	countryTextBox.sendKeys(pais);
    }
    
    public void cityTextBoxInput(String ciudad) {
    	cityTextBox.sendKeys(ciudad);
    }
    
    public void creditcardTextBoxInput(String tarjeta) {
    	creditcardTextBox.sendKeys(tarjeta);
    }
    
    public void monthTextBoxInput(String mes) {
    	monthTextBox.sendKeys(mes);
    }
    
    public void yearTextBoxInput(String ano) {
    	yearTextBox.sendKeys(ano);
    }
    
    public void purchaseButtonInput() {
    	purchaseButton.click();
    }
    
    public void okButtonInput() {
    	waitFor(okButton).waitUntilClickable();
    	okButton.click();
    }


}
