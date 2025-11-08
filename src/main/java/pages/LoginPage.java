package pages;

import com.shaft.driver.SHAFT;
import org.openqa.selenium.By;

import java.util.Objects;

public class LoginPage {

    private SHAFT.GUI.WebDriver driver;

    public LoginPage(SHAFT.GUI.WebDriver driver){
        this.driver = driver;
        System.out.println(SHAFT.Properties.platform.targetPlatform());
        if (Objects.equals(SHAFT.Properties.platform.targetPlatform(), "ANDROID")){
            initiateAndroidIds();
        }else{
            initiateIOSidIds();
        }
    }

    //elements
    By signInTab;
    By emailField;
    By passwordField;
    By signInButton;
    By errorBanner;
    By allowPermissions;

    //actions
    public ListsPage performValidLogin(String username, String password){
        driver.element().click(signInTab)
                .type(emailField,username)
                .type(passwordField, password)
                .click(signInButton);
        return new ListsPage(driver);
    }

    public LoginPage performInvalidLogin(String username, String password){
        driver.element().click(signInTab)
                .type(emailField,username)
                .type(passwordField, password)
                .click(signInButton);
        return this;
    }



    //assertions
    public LoginPage validateErrorMessageAppearsWhenProvidingWrongCredentials(){
        driver.element().assertThat(errorBanner).exists();
        return this;
    }



    private void initiateAndroidIds(){
        signInTab = By.id("com.purplecover.anylist:id/sign_in_tab");
        emailField = By.id("com.purplecover.anylist:id/sign_in_email_field");
        passwordField = By.id("com.purplecover.anylist:id/sign_in_password_field");
        signInButton = By.id("com.purplecover.anylist:id/sign_in_button");
        errorBanner = By.id("com.purplecover.anylist:id/action_bar_root");
        allowPermissions = By.id("com.android.permissioncontroller:id/permission_allow_button");

    }

    private void initiateIOSidIds() {
    }



}
