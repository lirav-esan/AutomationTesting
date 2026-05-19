package stepDefinitions;

import hooks.Hooks;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.EsanHomePage;

public class EsanSteps {
    private EsanHomePage esanPage;
    private String tituloObtenido;
    private Scenario scenario;

    @Before
    public void asignarEscenario(Scenario scenario){
        this.scenario = scenario;
    }

    @Given("que el usuario navega al portal UESAN")
    public void usuarioNavegaEsan(){
        esanPage = new EsanHomePage(Hooks.getDriver());
        esanPage.ingresarAlPortal();
    }

    @When("la pagina web carga por completo")
    public void paginaCargaPorCompleto(){
        tituloObtenido = esanPage.obtenerTituloPagina();
        Hooks.tomarCapturaPaso(this.scenario,"pagina_cargada_ESAN");
    }

    @Then("el titulo de la pestaña debe ser {string}")
    public void verificarTituloPestaña(String tituloEsperado){
        Assert.assertEquals(
                "El titulo del portal de ESAN no coincide",
                tituloEsperado,
                tituloObtenido
        );
    }
}
