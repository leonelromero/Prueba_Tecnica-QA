package seleniumgluecode;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class TestUi extends testBase{


    @Given("^El usuario se encuentre en la pagina de inicio$")
    public void el_usuario_se_encuentre_en_la_pagina_de_inicio() throws Throwable {
        WebElement pageInicio = driver.findElement(loginPage.getPageInicio());
        Assert.assertTrue("No se encuentra en la pagina de inicio",pageInicio.isDisplayed());
        Assert.assertEquals(loginPage.getLogout(),pageInicio.getText());

    }

    @When("^Digita el usuario \"([^\"]*)\" y la contraseña \"([^\"]*)\"$")
    public void digita_el_usuario_y_la_contraseña(String user, String password) throws Throwable {
        driver.findElement(loginPage.getUsername()).sendKeys(user);
        driver.findElement(loginPage.getPassword()).sendKeys(password);

    }

    @When("^Da clic en el boton log in$")
    public void da_clic_en_el_boton_log_in() throws Throwable {
        driver.findElement(loginPage.getLogin()).click();

    }

    @Then("^Debe permitir el ingreso$")
    public void debe_permitir_el_ingreso() throws Throwable {
        WebElement pagePrincipal = driver.findElement(expenseTablePage.getPagePrincipal());
        Assert.assertTrue("No se logueo correctamente",pagePrincipal.isDisplayed());
        Assert.assertEquals(expenseTablePage.getWelcome(),pagePrincipal.getText());

    }

    @Then("^y se debe redirigirse a la tabla de gastos$")
    public void y_se_debe_redirigirse_a_la_tabla_de_gastos() throws Throwable {
        String url = driver.getCurrentUrl();
        Assert.assertEquals("La URL no es la esperada",expenseTablePage.getUrlTable(),url);

    }
    @Then("^Validar que muestre (\\d+) transacciones en la tabla$")
    public void validar_que_muestre_transacciones_en_la_tabla(int expected) throws Throwable {
        int rows = driver.findElements(expenseTablePage.getRows()).size();
        Assert.assertEquals("No es la cantidad solicitada",expected,rows);

    }

    @Then("^Validar que el balance total sea de (\\d+)$")
    public void validar_que_el_balance_total_sea_de(int expectedBalance) throws Throwable {
        WebElement balance = driver.findElement(expenseTablePage.getBalance());
        String rawText = balance.getText().trim();
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher matcher = pattern.matcher(rawText);
        int actualBalance = 0;
        if (matcher.find()) {
            actualBalance = Integer.parseInt(matcher.group(1));
        } else {
            Assert.fail("No se encontró un número en el texto: " + rawText);
        }
        Assert.assertEquals("No coincide el valor del balance", expectedBalance, actualBalance);
    }

    @Then("^Validar que la tendencia a la baja es del %(\\d+)$")
    public void validar_que_la_tendencia_a_la_baja_es_del(int expectedtrending) throws Throwable {
        WebElement balanceTren = driver.findElement(expenseTablePage.getBalanceTren());
        String rawText = balanceTren.getText().trim();
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher matcher = pattern.matcher(rawText);
        int index = 0;
        int actualValue = 0;
        while (matcher.find()) {
            index++;
            if (index == 2) {
                actualValue = Integer.parseInt(matcher.group(1));
                break;
            }
        }
        if (index < 2) {
            Assert.fail("No se encontró un segundo número en el texto: " + rawText);
        }
        Assert.assertEquals("El coincide el valor del trending", expectedtrending, actualValue);

    }

    @Then("^Validar que el credito disponible sea de ([0-9.,]+)$")
    public void validar_Credito_Disponible(String expectedCredit) {
        double credit = Double.parseDouble(expectedCredit.replace(",", ""));
        WebElement creditElement = driver.findElement(expenseTablePage.getCreditElement());
        String rawText = creditElement.getText().trim();
        String cleanText = rawText.replaceAll("[^0-9.]", "");
        double actual = Double.parseDouble(cleanText);
        Assert.assertEquals("El crédito disponible no coincide", credit, actual, 0.01);
    }



    @Then("^Validar que la dueda a la fecha sea de (\\d+)$")
    public void validar_que_la_dueda_a_la_fecha_sea_de(int expectedDanger) throws Throwable {
        WebElement balanceDanger = driver.findElement(expenseTablePage.getBalanceDanger());
        String rawText = balanceDanger.getText();
        Pattern pattern = Pattern.compile("(\\d+)");
        Matcher matcher = pattern.matcher(rawText);
        int actualBalance = 0;
        if (matcher.find()) {
            actualBalance = Integer.parseInt(matcher.group(1));
        } else {
            Assert.fail("No se encontró un número en el texto: " + rawText);
        }
        Assert.assertEquals("No coincide el valor del balance", expectedDanger, actualBalance);

    }

    @Then("^Validar que los valores positivos sean de color verde y ser (\\d+)$")
    public void validar_que_los_valores_positivos_sean_de_color_verde_y_ser(int cantidadEsperada) throws Throwable {
        List<WebElement> positives = driver.findElements(expenseTablePage.getPositives());
        Assert.assertEquals("La cantidad de valores positivos no coincide", cantidadEsperada, positives.size());
        for (WebElement e : positives) {
            String rgba = e.getCssValue("color");
            String hex = org.openqa.selenium.support.Color.fromString(rgba).asHex();
            Assert.assertEquals("No son verdes", expenseTablePage.getColorVerde(), hex);
        }

    }

    @Then("^Validar que los valores negativos sean de color rojo y ser (\\d+)$")
    public void validar_que_los_valores_negativos_sean_de_color_rojo_y_ser(int cantidadEsperada) throws Throwable {
        List<WebElement> negatives = driver.findElements(expenseTablePage.getNegatives());

        Assert.assertEquals("La cantidad de valores negativos no coincide", cantidadEsperada, negatives.size());

        for (WebElement e : negatives) {
            String rgba = e.getCssValue("color");
            String hex = org.openqa.selenium.support.Color.fromString(rgba).asHex();
            Assert.assertEquals("No son rojos", expenseTablePage.getColorRojo(), hex);
        }
    }

}
