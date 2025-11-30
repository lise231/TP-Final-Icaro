package steps;

import ar.org.opencart.page.RegisterPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import util.TestContext;

import java.util.List;
import java.util.Map;

public class RegisterSteps {
    private final RegisterPage registerPage;

    public RegisterSteps(TestContext context) {
        // Obtener driver inicializado por el Hook
        WebDriver driver = context.getDriver();
        this.registerPage = new RegisterPage(driver);
    }

    @When("registra un nuevo usuario con los siguientes datos:")
    public void registersNewUserWithData(DataTable dataTable) {

        // 🔑 1. Convertir la DataTable a List<Map<String, String>>
        // Esto maneja la estructura de encabezados y múltiples filas de datos
        List<Map<String, String>> dataList = dataTable.asMaps(String.class, String.class);

        // 2. Extraer datos para la primera fila de la lista (solo hay una fila de datos en el Outline)
        Map<String, String> data = dataList.get(0);

        // 3. Extracción y Llamada a la función
        registerPage.fillAndSubmitRegistration(
                data.get("nombre"),
                data.get("apellido"),
                data.get("email"),
                data.get("telefono"),
                data.get("clave"),
                data.get("confirmar")
        );
    }


    @Then("el resultado del registro es {string}")
    public void theRegistrationResultIs(String resultadoEsperado) {

        if (resultadoEsperado.equals("Registro Exitoso")) {
            // 1. Éxito: Verifica el encabezado de la página de éxito
            String headerText = registerPage.getRegistrationSuccessMessage();
            Assert.assertTrue(headerText.contains("Congratulations! Your new account has been successfully created!"),
                    "❌ Falló el registro exitoso. No se mostró el mensaje de confirmación."
            );

        } else if (resultadoEsperado.equals("Email ya Registrado")) {
            // 2. Falla: Verifica el mensaje de advertencia del sistema
            String warningMessage = registerPage.getMessageEmailAlreadyRegistered();
            Assert.assertTrue(warningMessage.contains("Warning: E-Mail Address is already registered!"),
                    "❌ No se mostró el mensaje de advertencia de email duplicado."
            );
        }
    }
}