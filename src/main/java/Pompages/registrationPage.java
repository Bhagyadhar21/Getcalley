package Pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class registrationPage {

    WebDriver driver;

    public registrationPage(WebDriver driver) {

        this.driver = driver;
    }

    By name = By.id("txtName");
    By email = By.id("txtEmail");
    By mobile = By.id("txt_mobile");
    By password = By.id("txtPassword");
    By plan = By.xpath("//div[@class=\"recaptcha-checkbox-border\"]");
    By registerBtn = By.id("btnSignUp");

    public void registerUser(String uname,
                             String uemail,
                             String umobile,
                             String upassword) {

        driver.findElement(name).sendKeys(uname);

        driver.findElement(email).sendKeys(uemail);

        driver.findElement(mobile).sendKeys(umobile);

        driver.findElement(password).sendKeys(upassword);

        driver.findElement(plan).click();

        driver.findElement(registerBtn).click();
    }
}