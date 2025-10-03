package POM;

import org.openqa.selenium.By;

public class loginPage {

    private By pageInicio = By.className("auth-header");
    private String Logout = "Logout Form";
    private By username = By.id("username");
    private By password = By.id("password");
    private By login = By.id("log-in");

    public By getPageInicio() {
        return pageInicio;
    }

    public String getLogout() {
        return Logout;
    }

    public By getPassword() {
        return password;
    }

    public By getUsername() {
        return username;
    }

    public By getLogin() {
        return login;
    }
}
