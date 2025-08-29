import lt.techin.BasePage;
import lt.techin.RegisterPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static java.awt.SystemColor.text;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseTest{

//    @Test
//    public void testValidRegistration() {
//        BasePage basePage = new BasePage(driver);
//        basePage.clickRegister();
//
//        RegisterPage registerPage = new RegisterPage(driver);
//        registerPage.register("student951", "student123", "student123");
//        assertTrue(registerPage.getMessage().contains("Skaičiuotuvas"));
//    }

    @Test
    public void testValidRegistration() {
        WebElement clickReg = driver.findElement(new By.ByPartialLinkText("Sukurti"));
        clickReg.click();

        WebElement registerUser = driver.findElement(By.id("username"));
        registerUser.sendKeys("student2");

        WebElement registerPass = driver.findElement(By.id("password"));
        registerPass.sendKeys("student12");

        WebElement registerConfirmPass = driver.findElement(By.id("passwordConfirm"));
        registerConfirmPass.sendKeys("student12");

        WebElement clickCreate = driver.findElement(By.xpath("//button[text()='Sukurti']"));
        clickCreate.click();

        WebElement Text = driver.findElement(By.cssSelector("h2"));
        String expectedText = "Galimos operacijos:";
        assertEquals(expectedText, Text.getText());
    }

    @Test
    public void testInvalidRegistration() {
        WebElement clickReg = driver.findElement(new By.ByPartialLinkText("Sukurti"));
        clickReg.click();

        WebElement registerUser = driver.findElement(By.id("username"));
        registerUser.sendKeys(" ");

        WebElement registerPass = driver.findElement(By.id("password"));
        registerPass.sendKeys(" ");

        WebElement registerConfirmPass = driver.findElement(By.id("passwordConfirm"));
        registerConfirmPass.sendKeys(" ");

        WebElement clickCreate = driver.findElement(By.xpath("//button[text()='Sukurti']"));
        clickCreate.click();

        WebElement invalidInput = driver.findElement(By.id("username.errors"));
        String expected = "Šį laukelį būtina užpildyti \n Privaloma įvesti nuo 3 iki 32 simbolių";
        assertEquals(expected, invalidInput.getText());;


    }

}



