package steps;

import ar.org.opencart.page.HomePage;
import ar.org.opencart.page.LoginPage;
import ar.org.opencart.page.ProductDetailPage;
import ar.org.opencart.page.ProductListPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import util.TestContext;

public class ProductDetail {
    ProductDetailPage productDetailsPage;
    ProductListPage productList; // Tu Page Object
    HomePage homePage;
    LoginPage loginPage;


    public ProductDetail(TestContext context) {
        // Obtener el driver inicializado por el Hook
        WebDriver driver = context.getDriver();
        this.productDetailsPage = new ProductDetailPage(driver);
        this.productList = new ProductListPage(driver);
        this.homePage = new HomePage(driver);
        this.loginPage = new LoginPage(driver);
    }

    @Given("el usuario se encuentra en el detalle del producto")
    public void userIsInProductDetailPage() {
        homePage.clickCamerasCategoryLinkBy();
        productList.cliclAddToAddToCartButtonBy();
    }

    @Then("selecciona el color")
    public void selectsColorRed() {
        productDetailsPage.selectColor();
        productDetailsPage.selectOptionRedColor();
    }

    @And("hace clic en el carro de compras")
    public void clicksAddToCartButton() {
        productDetailsPage.clicCartButtonBy();
    }

    @Then("se agrega el producto al carro de compras")
    public void productIsAddedToShoppingCart() {
        String mensajeEsperadoParcial = "Success: You have added";

        String mensajeActual = productDetailsPage.getSuccessMessageText();

        Assert.assertTrue(mensajeActual.contains(mensajeEsperadoParcial),
                "❌ Error de Mensaje de Éxito: El mensaje actual ('" + mensajeActual + "') no contiene el texto esperado."
        );
    }
}