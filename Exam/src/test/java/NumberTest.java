import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class NumberTest extends BaseTest{

    @Test
    public void ValidSearch(){

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("student2");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("student12");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement clickOperation = driver.findElement(By.linkText("Atliktos operacijos"));
        clickOperation.click();



    }

    @Test
    public void InvalidSearch(){

        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("student2");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("student12");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement clickOperation = driver.findElement(By.linkText("Atliktos "));
        clickOperation.click();
    }
}
