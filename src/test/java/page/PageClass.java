package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.AppiumUtils;

public class PageClass extends AppiumUtils {

	 By menu =
	            By.xpath("	\r\n"
	            		+ "//android.view.ViewGroup[@content-desc=\"open menu\"]/android.widget.ImageView\r\n"
	            		+ "");
	 By loginButton =
	            By.xpath("//*[@text='Log In']");
   By username =
           By.xpath("//android.widget.EditText[@content-desc=\"Username input field\"]");

   By password =
           By.xpath("//android.widget.EditText[@content-desc=\"Password input field\"]\r\n"
           		+ "");
   
  
  By login = By.xpath("//android.view.ViewGroup[@content-desc=\"Login button\"]\r\n"
  		+ "");
  
   public void clickMenu() {

       driver.findElement(menu).click();
   }
   public void clickLogin() {

       WebDriverWait wait =
               new WebDriverWait(driver, Duration.ofSeconds(10));

       wait.until(ExpectedConditions
               .visibilityOfElementLocated(loginButton));

       driver.findElement(loginButton).click();
   }

   public void enterUsername(String user) {

       type(username, user);
   }

   public void enterPassword(String pass) {

       type(password, pass);
   }
   public void verifylogin() {

       driver.findElement(login).click();
   }

     }
