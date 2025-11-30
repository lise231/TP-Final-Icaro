package ar.org.opencart.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //locator campos login
    private final By emailInputBy = By.name("email");
    private final By passwordInputBy = By.name("password");
    private final By loginButtonBy = By.cssSelector("input.btn-primary[value='Login']");

    //Locator titulo login exitoso
    private final By myAccountLinkBy = By.cssSelector("a[title='My Account']");

    //Locator mensaje de error login inválido
    private final By alertDangerLocator = By.cssSelector(".alert.alert-danger");

    //Constructor de la clase
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    public void enterCredentials(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInputBy)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInputBy)).sendKeys(password);
    }

    //Acción clic al botón Login
    public void clickButtonLogin() {
        driver.findElement(loginButtonBy).click();
    }

    //Obtiene el titulo de la página
    public String getAccountPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountLinkBy)).getText();
    }

    //Obtiene el titulo de la página
    public String getInvalidCredentialsError() {
        // Utilizamos el localizador para encontrar el elemento y devolver su texto
        return wait.until(ExpectedConditions.visibilityOfElementLocated(alertDangerLocator)).getText();
    }


}
