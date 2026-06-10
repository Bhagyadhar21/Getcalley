package Pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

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
    By popupOk = By.xpath("//button[text()='Ok']");
    By importData = By.id("ContentPlaceHolder1_btnUpload");

    // Mapping dropdowns
    By column1 = By.xpath("(//select)[1]");
    By column2 = By.xpath("(//select)[2]");
    By column3 = By.xpath("(//select)[3]");

    // Final Import button on mapping page
    By finalImport = By.xpath("//input[@value='Import']");

    public void uploadCSV(String list, String filePath)
            throws InterruptedException {

        driver.findElement(listName).sendKeys(list);

        Thread.sleep(1000);

        driver.findElement(selectAgent).click();

        Thread.sleep(1000);

        driver.findElement(selectAll).click();

        Thread.sleep(1000);

        driver.findElement(uploadFile).sendKeys(filePath);

        Thread.sleep(3000);

        driver.findElement(importBtn).click();

        Thread.sleep(5000);

        try {
            driver.findElement(popupOk).click();
        } catch (Exception e) {
            System.out.println("Popup not found");
        }

        Thread.sleep(3000);

        driver.findElement(importData).click();

        Thread.sleep(5000);

        // Field Mapping
        new Select(driver.findElement(column1))
                .selectByVisibleText("FirstName");
        
        driver.findElement(By.xpath("//button[text()='OK']")).click();

        Thread.sleep(1000);

        new Select(driver.findElement(column2))
                .selectByVisibleText("Phone");
        
       // driver.findElement(By.xpath("//button[text()='OK']")).click();

        Thread.sleep(1000);

        new Select(driver.findElement(column3))
                .selectByVisibleText("Notes");
        
       // driver.findElement(By.xpath("//button[text()='OK']")).click();

        Thread.sleep(2000);

        driver.findElement(importData).click();
        
        driver.findElement(By.xpath("//button[text()='OK']")).click();

        System.out.println("CSV Imported Successfully");
    }
}