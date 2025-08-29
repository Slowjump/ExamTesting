import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest{

    @Test
    public void validLogin() {
    WebElement userInput = driver.findElement(By.name("username"));
    userInput.sendKeys("student2");

    WebElement passwordInput = driver.findElement(By.name("password"));
    passwordInput.sendKeys("student12");

    WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
    clickLogin.click();


//    assert
    }

    @Test
    public void invalidLogin(){
        WebElement userIn = driver.findElement(By.name("username"));
        userIn.sendKeys(" ");

        WebElement passwordIn = driver.findElement(By.name("password"));
        passwordIn.sendKeys(" ");

        WebElement clickLogin = driver.findElement(By.xpath("//button[text()='Prisijungti']"));
        clickLogin.click();

        WebElement Text = driver.findElement(By.xpath("//span[text()='Įvestas prisijungimo vardas ir/ arba slaptažodis yra neteisingi']"));
        String expect = "Įvestas prisijungimo vardas ir/ arba slaptažodis yra neteisingi";
        assertEquals(expect, Text.getText());;
    }

}
