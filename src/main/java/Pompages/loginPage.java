package Pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {

    WebDriver driver;

    public loginPage(WebDriver driver) {

        this.driver = driver;
    }

    By email = By.id("txtEmailId");
    By password = By.id("txtPassword");
    By loginBtn = By.id("btnLogIn");

    public void login(String userEmail,
                      String userPassword) {

        driver.findElement(email).sendKeys(userEmail);

        driver.findElement(password).sendKeys(userPassword);

        driver.findElement(loginBtn).click();
    }
}