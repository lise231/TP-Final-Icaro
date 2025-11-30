package steps; // O donde estén tus definiciones de pasos

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.TestContext;

import java.time.Duration;

public class Hooks {

    private final TestContext context;

    // 1. Constructor para la Inyección de Dependencias
    public Hooks(TestContext context) {
        this.context = context;
    }

    // --- Hook de Inicialización (@Before) ---
    // Se ejecuta ANTES de CADA escenario
    @Before
    public void setupBrowser() {

        // 1. CONFIGURAR OPCIONES DE CHROME
        ChromeOptions options = new ChromeOptions();
        // Esta opción le dice a Chrome que ignore los errores de certificado (como NET::ERR_CERT_DATE_INVALID)
        options.setAcceptInsecureCerts(true);

        // Opcional: Recomendado para evitar fallos de conexión remota en versiones modernas de Chrome
        options.addArguments("--remote-allow-origins=*");

        // 2. Inicializar el Driver con las opciones configuradas
        // WebDriver driver = new ChromeDriver();  <-- ¡Ya NO USAR ESTO!
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 3. Guardar las instancias en el contexto
        driver.manage().window().maximize();
        // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // Opcional: espera implícita
        context.setDriver(driver);
        context.setWait(wait);


    }

    // --- Hook de Limpieza (@After) ---
    // Se ejecuta DESPUÉS de CADA escenario
    @After
    public void tearDown() {
        WebDriver driver = context.getDriver();
        if (driver != null) {

            // 🔑 ELIMINAR Thread.sleep(20000)
            // Este sleep es demasiado largo y no es una buena práctica en automatización.
            // Si quieres ver el resultado final, puedes dejarlo en 2-3 segundos, pero no 20.
            try {
                System.out.println("Cerrando el navegador...");
                Thread.sleep(6000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            driver.quit(); // Cierre fundamental para liberar recursos
        }
    }
}