package ar.org.opencart.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Objects;

public class ProductDetailPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By selectColor = By.id("input-option226");
    private final By selectOptionRedColor = By.xpath("//*[@id=\"input-option226\"]/option[2]");
    private final By cartButtonBy = By.id("button-cart");

    private final By successAlertBy = By.xpath("//div[contains(@class, 'alert-success')]");

    //Constructor de la clase
    public ProductDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    public void selectColor() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(selectColor))).click();

    }

    //Selector de color de camara
    public void selectOptionRedColor() {
        Objects.requireNonNull(wait.until(ExpectedConditions.elementToBeClickable(selectOptionRedColor))).click();

    }

    public void clicCartButtonBy() {
        driver.findElement(cartButtonBy).click();
    }

    public String getSuccessMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successAlertBy)).getText();
    }
}