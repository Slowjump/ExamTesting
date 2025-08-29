import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class PostTest extends BaseTest{

    @Test
    public void validPost(){
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("student2");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("student12");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement firstNum = driver.findElement(By.id("sk1"));
        firstNum.sendKeys(Keys.ARROW_UP);
        firstNum.sendKeys(Keys.ARROW_UP);

        WebElement secondNum = driver.findElement(By.id("sk2"));
        secondNum.sendKeys(Keys.ARROW_UP);

        WebElement clickCount = driver.findElement(By.cssSelector("input[type='submit'][value='skaičiuoti']"));
        clickCount.click();
    }

    @Test
    public void InvalidPost(){
        WebElement userInput = driver.findElement(By.name("username"));
        userInput.sendKeys("student2");

        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("student12");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement firstNum = driver.findElement(By.id("sk1"));
        firstNum.sendKeys("la");
        firstNum.sendKeys("ba");

        WebElement secondNum = driver.findElement(By.id("sk2"));
        secondNum.sendKeys("ka");

        WebElement clickCount = driver.findElement(By.cssSelector("input[type='submit'][value='skaičiuoti']"));
        clickCount.click();
    }
    }
