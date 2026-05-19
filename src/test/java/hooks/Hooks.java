package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Hooks {
    private static WebDriver driver;

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();

        String ejecucionHeadless = System.getProperty("headless","false");

        ChromeOptions options = new ChromeOptions();

        if(ejecucionHeadless.equalsIgnoreCase("true")){
            options.addArguments("--headless=new");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


    }
    @After
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    public static WebDriver getDriver(){return driver;}

    public static void tomarCapturaPaso(Scenario scenario, String nombrePaso){
        if(driver != null){
            try{
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot,"image/png","Paso_" + nombrePaso);
            }catch (Exception e){
                System.err.println("Error al generar captura intermedia: " + e.getMessage());
            }
        }
    }
}
