package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class expenseTablePage {

    private By pagePrincipal = By.className("element-header");
    private String Welcome = "Financial Overview";
    private String urlTable = "https://demo.applitools.com/hackathonAppV2.html";
    private By rows = By.cssSelector("#transactionsTable tbody tr");
    private By balance = By.id("totalBalance");
    private By balanceTren = By.id("totalBalance");
    private By creditElement = By.id("creditAvailable");
    private By balanceDanger = By.xpath("/html/body/div/div[3]/div[2]/div/div/div[1]/div[2]/div/div/div/div[5]");
    private By positives = By.cssSelector(".text-success");
    private By negatives = By.cssSelector(".text-danger");
    private String colorVerde = "#24b314";
    private String colorRojo = "#e65252";

    public By getPagePrincipal() {
        return pagePrincipal;
    }

    public String getWelcome() {
        return Welcome;
    }

    public String getUrlTable() {
        return urlTable;
    }

    public By getRows() {
        return rows;
    }

    public By getBalance() {
        return balance;
    }

    public By getBalanceTren() {
        return balanceTren;
    }

    public By getCreditElement() {
        return creditElement;
    }

    public By getBalanceDanger() {
        return balanceDanger;
    }

    public String getColorVerde() {
        return colorVerde;
    }

    public By getPositives() {
        return positives;
    }

    public By getNegatives() {
        return negatives;
    }

    public String getColorRojo() {
        return colorRojo;
    }
}
