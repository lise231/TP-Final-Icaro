package steps;

import ar.org.opencart.page.HomePage;
import ar.org.opencart.page.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import util.TestContext;

public class LoginSteps {
    private final TestContext testContext;
    LoginPage loginPage; // Tu Page Object
    HomePage homePage;


    public LoginSteps(TestContext context) {
        // Obtener el driver inicializado por el Hook
        this.testContext = context;
        WebDriver driver = context.getDriver();
        this.loginPage = new LoginPage(driver);
        this.homePage = new HomePage(driver);
    }

    @When("navega a la página de {string}")
    public void navegaALaPaginaDe(String pagina) {
        // 1. Desplegar el menú "Mi Cuenta"
        homePage.clickMyAccountMenuToggle();

        // 2. Hacer clic en la opción específica
        if (pagina.equalsIgnoreCase("Login")) {
            homePage.clickLoginOptionBy();
        } else if (pagina.equalsIgnoreCase("Registro")) {
            homePage.clickRegisterOptionBy();
        }
    }

    @When("inicie sesion con email {string} y password {string}")
    public void startSession(String email, String password) {
        loginPage.enterCredentials(email, password);
        loginPage.clickButtonLogin();
    }

    @Then("Se muestra el resultado de inicio de sesion {string}")
    public void verifyLoginResult(String resultadoInicioSesion) {

        if (resultadoInicioSesion.equals("Acceso Exitoso")) {
            // 1. Éxito: Verifica la redirección a la página de Mi Cuenta
            String currentUrl = testContext.getDriver().getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("account/account"),
                    "❌ Login Exitoso falló. No se redirigió a la página de Mi Cuenta."
            );

        } else if (resultadoInicioSesion.equals("Error de Credenciales")) {
            String warningMessage = loginPage.getInvalidCredentialsError();
            Assert.assertTrue(warningMessage.contains("Warning: No match for E-Mail Address and/or Password"),
                    "❌ No se mostró el mensaje de advertencia por credenciales inválidas."
            );
        }
    }

    @Given("El usuario ha iniciado sesión con email {string} y password {string}")
    public void userHasLoggedInWithEmailAndPassword(String email, String pass) {
        homePage.clickMyAccountMenuToggle();
        homePage.clickLoginOptionBy();
        loginPage.enterCredentials(email, pass);
        loginPage.clickButtonLogin();
    }
}