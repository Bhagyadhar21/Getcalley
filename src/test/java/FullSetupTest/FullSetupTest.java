package FullSetupTest;

import java.io.File;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Baseclass.baseClass;
import Pompages.agentPage;
import Pompages.csvuploadPage;
import Pompages.loginPage;

public class FullSetupTest extends baseClass {

    @Test
    public void completeSetup() throws Exception {

        initialization();

        driver.get("https://app.getcalley.com/Login.aspx");

        // Login
        loginPage login = new loginPage(driver);

        login.login(
                "bhagyadhar022@gmail.com",
                "Lipulipu@21");

        Thread.sleep(3000);

        // Add Agent
        agentPage agent = new agentPage(driver);

        agent.addAgent(
                "bhagya",
                "agent09@gmail.com",
                "9876567791",
                "bhagya@11");

        Thread.sleep(3000);

        // Agent Added Successfully popup
        driver.findElement(
                By.xpath("//*[text()='OK']"))
                .click();

        Thread.sleep(3000);

        // Open Call List Menu
        driver.findElement(
                By.xpath("//span[text()='Call List ']"))
                .click();

        Thread.sleep(2000);

        // Open Power Import Page
        driver.findElement(
                By.linkText("Click Here"))
                .click();

        Thread.sleep(3000);

        // CSV Upload
        csvuploadPage upload =
                new csvuploadPage(driver);

        String filePath =
                "C:\\Users\\lipu\\OneDrive\\Desktop\\SampleFile.csv";

        System.out.println(
                "File Exists : "
                        + new File(filePath).exists());

        upload.uploadCSV(
                "Testing List",
                filePath);

        Thread.sleep(10000);

        System.out.println(
                "Full Setup Completed Successfully");

        closeBrowser();
    }
}