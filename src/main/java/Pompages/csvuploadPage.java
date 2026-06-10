package Pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class csvuploadPage {

    WebDriver driver;

    public csvuploadPage(WebDriver driver) {
        this.driver = driver;
    }

    By listName = By.id("ContentPlaceHolder1_txtlistname");

    By selectAgent = By.xpath("//button[@type='button']");

    By selectAll = By.xpath("//input[@type='checkbox']");

    By uploadFile = By.id("ContentPlaceHolder1_fileUpload");

    By importBtn = By.id("btnUp");

    public void uploadCSV(String list, String filePath)
            throws InterruptedException {

        driver.findElement(listName).sendKeys(list);

        Thread.sleep(1000);

        driver.findElement(selectAgent).click();

        Thread.sleep(1000);

        driver.findElement(selectAll).click();

        Thread.sleep(1000);

        driver.findElement(uploadFile)
              .sendKeys(filePath);

        Thread.sleep(3000);

        driver.findElement(importBtn).click();

        Thread.sleep(3000);
    }
}