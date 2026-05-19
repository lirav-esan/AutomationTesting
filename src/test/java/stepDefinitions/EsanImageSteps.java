package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import pages.EsanHomePage;

public class EsanImageSteps {
    private EsanHomePage esanPage;
    private WebElement imagen;
    private Scenario scenario;

    @Before
    public void asignarEscenario(Scenario scenario){
        this.scenario = scenario;
    }

    @Given("que el usuario abre el portal UESAN")
    public void usuarioAbrePortalEsan(){
        esanPage = new EsanHomePage(Hooks.getDriver());
        esanPage.ingresarAlPortal();
    }

    @When("se carga la imagen principal")
    public void imagenPrincipalCarga(){
        imagen = esanPage.obtenerImagen();
        Hooks.tomarCapturaPaso(this.scenario, "imagen_cargada_ESAN");
    }

    @Then("la imagen principal debe estar visible")
    public void verificarImagenVisible(){
        Assert.assertNotNull("No se encontró el elemento imagen en la página", imagen);
        Assert.assertTrue("La imagen principal no está visible", imagen.isDisplayed());
    }
}