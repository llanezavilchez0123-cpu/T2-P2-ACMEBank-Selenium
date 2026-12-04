package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

public class LoginSteps {

    private final GlobalSteps global;

    public LoginSteps(GlobalSteps global) {
        this.global = global;
    }

    @Given("Se muestra la pagina de Login")
    public void verificarPagina() {
        Assertions.assertEquals(
                "ACME Bank - Login",
                global.driver.getTitle()
        );
    }

    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {

        global.driver.findElement(By.id("username"))
                .sendKeys(username);

        global.driver.findElement(By.id("password"))
                .sendKeys(password);

        global.driver.findElement(By.id("loginBtn"))
                .click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {

        String mensajeActual = global.driver
                .findElement(By.id("mensaje"))
                .getText();

        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }
    @When("Se hace clic en el boton de Login sin ingresar datos")
    public void iniciarSesionSinDatos() {

        global.driver.findElement(By.id("loginBtn"))
                .click();
    }
}