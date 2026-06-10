package Pompages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class agentPage {

    WebDriver driver;

    public agentPage(WebDriver driver) {

        this.driver = driver;
    }

    By addAgentBtn = By.xpath("//span[text()='Team']");
    By clickagent = By.linkText("Click Here");
    By agentName = By.id("ContentPlaceHolder1_txt_name");
    By agentEmail = By.id("ContentPlaceHolder1_txt_email");
    By agentMobile = By.id("ContentPlaceHolder1_txt_mobile");
    By agentpass = By.id("ContentPlaceHolder1_txt_pass");
   // By agent
    By saveBtn = By.id("ContentPlaceHolder1_btn_submit");

    public void addAgent(String name,
                         String email,
                         String mobile, String pass) throws InterruptedException {

        driver.findElement(addAgentBtn).click();
        Thread.sleep(3000);
        
        driver.findElement(clickagent).click();

        driver.findElement(agentName).sendKeys(name);

        driver.findElement(agentEmail).sendKeys(email);

        driver.findElement(agentMobile).sendKeys(mobile);
        
        driver.findElement(agentpass).sendKeys(pass);
       
        driver.findElement(saveBtn).click();
       
    }
}