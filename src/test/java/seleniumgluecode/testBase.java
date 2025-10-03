package seleniumgluecode;

import POM.expenseTablePage;
import POM.loginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class testBase {

    protected WebDriver driver = Hooks.getDriver();
    protected loginPage loginPage = PageFactory.initElements(driver, POM.loginPage.class);
    protected expenseTablePage expenseTablePage = PageFactory.initElements(driver, POM.expenseTablePage.class);

}
