package ar.org.opencart.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //Locator formulario de registro
    private final By firstNameBy = By.name("firstname");
    private final By lastNameBy = By.name("lastname");
    private final By emailBy = By.name("email");
    private final By telephoneBy = By.name("telephone");
    private final By passwordBy = By.name("password");
    private final By confirmBy = By.name("confirm");
    private final By privacyPolicyBy = By.name("agree");
    private final By btnContinue = By.cssSelector("input.btn-primary[value='Continue']");

    //Locator mensaje de registro exitoso
    private final By successMessageBy =
            By.xpath("//p[text()='Congratulations! Your new account has been successfully created!']");
    private final By emailAlreadyRegistered = By.cssSelector(".alert.alert-danger");

    //Constructor de la clase
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Usamos un timeout de 10 segundos
    }

    public String getRegistrationSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageBy)).getText();
    }

    public String getMessageEmailAlreadyRegistered() {
        return driver.findElement(emailAlreadyRegistered).getText();
    }

    public void fillAndSubmitRegistration(String name, String lastname, String email, String telephone, String password, String passconfirm) {

        // 1. Ingreso de Datos Personales
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameBy)).sendKeys(name);
        driver.findElement(lastNameBy).sendKeys(lastname);
        driver.findElement(emailBy).sendKeys(email);
        driver.findElement(telephoneBy).sendKeys(telephone);

        // 2. Ingreso de Claves
        driver.findElement(passwordBy).sendKeys(password);
        driver.findElement(confirmBy).sendKeys(passconfirm);

        // 3. Aceptar Política de Privacidad
        // Se recomienda verificar si ya está seleccionado antes de hacer clic
        if (!driver.findElement(privacyPolicyBy).isSelected()) {
            driver.findElement(privacyPolicyBy).click();
        }

        // 4. Clic en Continuar (Submit)
        driver.findElement(btnContinue).click();
    }

}
