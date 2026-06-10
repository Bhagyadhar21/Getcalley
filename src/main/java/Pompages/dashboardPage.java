package Pompages;

import org.openqa.selenium.WebDriver;

public class dashboardPage {

    WebDriver driver;

    public dashboardPage(WebDriver driver) {

        this.driver = driver;
    }

    public String getTitle() {

        return driver.getTitle();
    }
}