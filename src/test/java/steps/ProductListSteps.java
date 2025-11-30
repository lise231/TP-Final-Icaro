package steps;

import ar.org.opencart.page.HomePage;
import ar.org.opencart.page.LoginPage;
import ar.org.opencart.page.ProductListPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import util.TestContext;

public class ProductListSteps {
    ProductListPage productList; // Tu Page Object
    HomePage homePage;
    LoginPage loginPage;


    public ProductListSteps(TestContext context) {
        // Obtener el driver inicializado por el Hook
        WebDriver driver = context.getDriver();
        this.productList = new ProductListPage(driver);
        this.homePage = new HomePage(driver);
        this.loginPage = new LoginPage(driver);
    }


    @Then("los siguientes productos se encuentran visibles en el listado:")
    public void multipleProductsAreVisible(DataTable productosTable) {

        // Convertir la tabla y extraer solo los datos, omitiendo la cabecera
        java.util.List<String> todosLosValores = productosTable.column(0);
        // Usamos subList para obtener todos los elementos desde el índice 1 (omitir índice 0 = "producto")
        java.util.List<String> productosEsperados = todosLosValores.subList(1, todosLosValores.size());

        // 2. Iterar sobre cada nombre de producto
        for (String producto : productosEsperados) {

            // 3. Llamar a la función robusta que verifica la visibilidad
            boolean isVisible = productList.isProductVisible(producto);

            // 4. Aserción: El test falla si cualquiera de los productos NO es visible
            Assert.assertTrue(isVisible,
                    "❌ Error de Visibilidad: El producto '" + producto + "' NO se encontró en el listado de productos.");

            System.out.println("✅ Producto verificado correctamente: " + producto);
        }
    }


    @When("el usuario hace clic en agregar al carrito")
    public void userClicksAddToCart() {
        productList.cliclAddToAddToCartButtonBy();

    }

    @Then("se muestra la página de detalle del producto {string}")
    public void productDetailPageIsShown(String nombreProductoEsperado) {

        String nombreActual = productList.getProductName();

        Assert.assertTrue(
                nombreActual.contains(nombreProductoEsperado),
                "❌ Error de Verificación. El título de la página de detalle no coincide con el producto esperado." +
                        "\nEsperado (parte): '" + nombreProductoEsperado + "'" +
                        "\nActual: '" + nombreActual + "'"
        );
        System.out.println("✅ Verificación exitosa. Página de detalle de: " + nombreActual);
    }

    @When("el usuario hace clic en agregar a favorito")
    public void userClicksAddToWishList() {
        productList.clickAddToWishList();
    }


    @Then("se agrega el producto a la lista de favoritos")
    public void seAgregaElProductoALaListaDeFavoritos() {
        String mensajeEsperadoParcial = "Success: You have added";

        String mensajeActual = productList.getSuccessMessageText();

        Assert.assertTrue(mensajeActual.contains(mensajeEsperadoParcial),
                "❌ Error de Mensaje de Éxito: El mensaje actual ('" + mensajeActual + "') no contiene el texto esperado."
        );
    }
}


