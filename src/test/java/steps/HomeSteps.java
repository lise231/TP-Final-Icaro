package steps;

import ar.org.opencart.page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import util.TestContext;

public class HomeSteps {
    private final WebDriver driver;
    private final HomePage homePage; // Esto tam

    //Constructor de la clase
    public HomeSteps(TestContext context) {
        this.driver = context.getDriver();
        this.homePage = new HomePage(this.driver);
    }

    //Ingreso al home
    @Given("El usuario se encuentra en la página de inicio de OpenCart")
    public void openHomePage() {
        driver.get("https://opencart.abstracta.us/.");
    }

    //Despliega menú
    @When("Despliega el menú de {string}")
    public void clickMyAccountMenuToggle(String menuName) {
        if (menuName.equals("Mi Cuenta")) {
            homePage.clickMyAccountMenuToggle();
        }
    }

    // Hace clic en la opción de registro o Login
    @When("hace clic en la opción {string}")
    public void clickMyAccountOption(String opcion) {
        switch (opcion.toLowerCase()) {
            case "register":
                homePage.clickRegisterOptionBy();
                break;
            case "login":
                homePage.clickLoginOptionBy();
                break;
            default:
                throw new IllegalArgumentException("Opción de menú no implementada: " + opcion);
        }
    }

    // Valida si paginas
    @Then("la página actual es la de {string}")
    public void actualPage(String paginaEsperada) {

        String urlActual = driver.getCurrentUrl();

        if (paginaEsperada.equalsIgnoreCase("Registro")) {
            Assert.assertTrue(urlActual.contains("register"),
                    "La URL no es la de Registro: " + urlActual);
        } else if (paginaEsperada.equalsIgnoreCase("Login")) {
            Assert.assertTrue(urlActual.contains("login"),
                    "La URL no es la de Login: " + urlActual);
        }
    }

    @When("el usuario navega a la categoría {string}")
    public void clickCategoryLink(String arg0) {
        homePage.clickCamerasCategoryLinkBy();
    }
}
