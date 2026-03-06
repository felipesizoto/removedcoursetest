package steps;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.Duration;
import org.openqa.selenium.chrome.ChromeOptions;

public class RemovedTestSteps {

    WebDriver driver;

    @Given("que o usuário acessa a página de login")
    public void acessarPaginaLogin() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://school.moodledemo.net/login/index.php");
    }

    @When("ele informa o usuário {string} e senha {string}")
    public void informarUsuarioSenha(String usuario, String senha) {

    try {
        Thread.sleep(3000); // espera a página carregar

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(usuario);

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(senha);

        } catch (Exception e) {
        e.printStackTrace();
        }

    }

    @When("clica no botão de login")
    public void clicarBotaoLogin() {
        driver.findElement(By.id("loginbtn")).click();
    }

    @And("descarta a mensagem {string} se aparecer")
    public void descartaMensagemModal(String textoModal) {
    try {
    
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement okButton = wait.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//button[text()='OK']")
    ));
    okButton.click();
        } catch (Exception e) {
        // se o modal não aparecer, continua normalmente
        }
    }

    @When("clica nos três pontinhos do curso {string}")
    public void clicaTresPontinhosCurso(String nomeCurso) {

    try {

        Thread.sleep(2000); // tempo para carregar cursos

        driver.findElement(By.xpath("//span[contains(text(),'" + nomeCurso + "')]"))
              .findElement(By.xpath("./ancestor::div//i[contains(@class,'fa-ellipsis-v')]"))
              .click();

        Thread.sleep(2000);

        } catch (Exception e) {
        e.printStackTrace();
        }
    }

    @When("escolhe a opção {string}")
    public void escolheOpcao(String opcao) {

        try {

            Thread.sleep(2000);

            WebElement remove = driver.findElement(By.xpath("//a[@data-action='hide-course']"));

            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", remove);

        } catch (Exception e) {
        e.printStackTrace();
        }
    }

    @When("filtra os cursos por {string}")
    public void filtraCursosPor(String filtro) {

    try {

        Thread.sleep(2000);

        driver.findElement(By.id("groupingdropdown")).click();

        Thread.sleep(1000);

        driver.findElement(By.xpath("//a[contains(text(),'" + filtro + "')]")).click();

        Thread.sleep(2000); // espera atualizar os cursos

        } catch (Exception e) {
        e.printStackTrace();
        }

    }

    @Then("o sistema deve exibir o curso {string} na lista")
    public void validarCursoNaLista(String nomeCurso) {
        try {

    Thread.sleep(2000); // espera carregar cursos removidos
    assertTrue(driver.getPageSource().contains(nomeCurso));

        } catch (Exception e) {
        e.printStackTrace();
        }

    }

    @After
    public void fecharNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}