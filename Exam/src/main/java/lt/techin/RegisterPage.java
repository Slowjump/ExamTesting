package lt.techin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{

@FindBy(id = "username")
    private WebElement usernameInput;

@FindBy(id = "password")
   private WebElement passwordInput;

@FindBy(id = "passwordConfirm")
    private WebElement passwordConfirm;

@FindBy(className = "btn btn-lg btn-primary btn-block")
    private WebElement registerButton;

@FindBy(className = "navbar-header")
    private WebElement header;

public RegisterPage(WebDriver driver){
    super(driver);
}

public void register(String username, String password, String confirmPassword){
    usernameInput.sendKeys(username);
    passwordInput.sendKeys(password);
    passwordConfirm.sendKeys(confirmPassword);
    registerButton.click();
}

public String getMessage(){
    return header.getText();
}

}
