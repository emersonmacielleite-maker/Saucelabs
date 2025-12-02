package steps;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import suporter.BasePage;
import static org.junit.Assert.*;

public class primeiroteste extends BasePage {

    @Before
    public void setup() {
       // startChromeSession();
        createChrome();
    }
    @Test
    public void testeInicial(){

        driver.get("https://g1.globo.com/");
        driver.findElement(By.className("menu-area")).findElement(By.className("menu-button")).findElement(By.className("menu-label")).click();
        driver.findElement(By.id("menu-1-videos")).click();
        String capturarTexto = driver.findElement(By.className("header-title")).getText();

        assertEquals("VÍDEOS", capturarTexto);
    }

    @After
    public void tearDown(){

        driver.quit();

    }
}
