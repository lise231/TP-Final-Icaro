package util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

// Clase que mantiene el estado (WebDriver)
public class TestContext {

    private WebDriver driver;
    private WebDriverWait wait;

    // Métodos Getter y Setter para el Driver
    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    // Métodos Getter y Setter para el Wait
    public WebDriverWait getWait() {
        return wait;
    }

    public void setWait(WebDriverWait wait) {
        this.wait = wait;
    }
}