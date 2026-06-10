package Registration;

import org.testng.annotations.Test;
import Baseclass.*;

import Pompages.registrationPage;

public class RegistrationTest extends baseClass {

    @Test
    public void registrationTest() {

        initialization();
       
        driver.get("https://app.getcalley.com/registration.aspx");

        registrationPage register =new registrationPage(driver);

        register.registerUser(
                "Test User",
                "test@gmail.com",
                "9999999999",
                "Test@123");

       
    }
}