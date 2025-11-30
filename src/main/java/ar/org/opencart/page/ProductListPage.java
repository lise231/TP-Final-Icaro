package ar.org.opencart.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductListPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    //Localizador boton agregar a favorito
    private final By addToWishlistButtonBy = By.xpath("//button[@data-original-title='Add to Wish List']");

    //localizador boton agregar al carrito
    private final By addToAddToCartButtonBy = By.xpath("//button[contains(@onclick, 'cart.add')]");

    //localizador del produ
    private final By productNameHeaderBy = By.xpath("//div[@id='content']//h1");

    //
    private final By successAlertWishlistBy = By.xpath("//div[contains(@class, 'alert-success')]");


    public ProductListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    // Verifica si las camaras se encuentrn visibles
    public boolean isProductVisible(String productName) {
        // Ejemplo de XPath que busca un elemento por su texto de título
        String productTitleXPath = String.format("//div[@class='product-thumb']//h4/a[text()='%s']", productName);
        try {
            driver.findElement(By.xpath(productTitleXPath));
            return true;
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    public void clickAddToWishList() {
        wait.until(ExpectedConditions.elementToBeClickable(addToWishlistButtonBy)).click();
    }


    public void cliclAddToAddToCartButtonBy() {
        wait.until(ExpectedConditions.elementToBeClickable(addToAddToCartButtonBy)).click();
    }

    public String getProductName() {
        // Espera a que el encabezado del producto sea visible y obtiene su texto.
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productNameHeaderBy)).getText();
    }

    public String getSuccessMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlertWishlistBy)).getText();
    }
}






