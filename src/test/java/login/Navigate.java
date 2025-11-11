package login;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Navigate{
    @Test
    public void navigateTo(){
        ChromeDriver driver= new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/");
        System.out.println(driver.getTitle());
    }
}
