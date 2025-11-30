package ar.org.opencart.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Objects;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    //Locator menú myAccount
    private final By myAccountMenuToggleBy = By.cssSelector("a[title='My Account']");
    //Locator opción menú registrar
    private final By registerOptionBy = By.partialLinkText("Register");
    //Locator pción menú login
    private final By loginOptionBy = By.partialLinkText("Login");

    //Localizador camara
    private final By camerasCategoryLinkBy = By.partialLinkText("Cameras");


    //Constructor de la clase
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    //Acción para hacer clic en el menú mi cuenta
    public void clickMyAccountMenuToggle() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(myAccountMenuToggleBy))).click();
    }

    //Acción para hacer clic en el menú mi cuenta > registrar
    public void clickRegisterOptionBy() {
        wait.until(ExpectedConditions.elementToBeClickable(registerOptionBy)).click();
    }

    //Acción para hacer clic en el menú my cuenta > login
    public void clickLoginOptionBy() {
        wait.until(ExpectedConditions.elementToBeClickable(loginOptionBy)).click();
    }

    //Acción para hacer clic en la sección prductos camara
    public void clickCamerasCategoryLinkBy() {
        wait.until(ExpectedConditions.elementToBeClickable(camerasCategoryLinkBy)).click();
    }
}