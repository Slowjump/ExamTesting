import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LogoffTest extends BaseTest {

    @Test
    public void Logoff(){

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("student2");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("student12");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement logoff = driver.findElement(By.xpath("//a[text()='Logout, student2']"));
        logoff.click();

    }
}
