package lt.techin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BasePage {

    private WebDriver driver;

    @FindBy(name = "username")
        private WebElement userInput;

    @FindBy(name = "password")
        private WebElement passInput;

    @FindBy(className = "btn btn-lg btn-primary btn-block")
        private WebElement clickLogIn;

    @FindBy(partialLinkText = "Sukurti")
        private WebElement clickRegister;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password){
        userInput.clear();
        userInput.sendKeys(username);
        passInput.clear();
        passInput.sendKeys(password);
        clickLogIn.click();
    }

    public void clickRegister(){
        clickRegister.click();
    }



}