package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import javax.management.RuntimeErrorException;

public class Wrappers {
   /*
    * Write your selenium wrappers here
    */

   private ChromeDriver driver;
   public Wrappers(ChromeDriver driver){
      this.driver=driver;
   }

   public void openUrl(String url) {
      driver.get(url);
   }

   public String getCurrentURL() {
      return driver.getCurrentUrl();
   }

   public void clickElement(By locator) {
      WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
      wait.until(ExpectedConditions.elementToBeClickable(locator));
      driver.findElement(locator).click();

   }

   // retrieve text

   public String getTextFromElement(By locator) {
      if(driver != null){
         return driver.findElement(locator).getText();
      }else{
         throw new RuntimeException("Driver is not initialized");
      }
      

   }

   public void navigateToTab(String tabName) {
      WebElement tab = driver.findElement(By.xpath("//a[@title='" + tabName + "')]"));
      tab.click();
   }

   public void scroll(WebElement element){
      ((JavascriptExecutor) driver)
         .executeScript("arguments[0].scrollIntoView({behavior: 'smooth',block: 'center'})",element);

   }

   public void scrollDown(int pixels){
      ((JavascriptExecutor) driver).executeScript("window.scrollBy(0,arguments[0]);",pixels);
   }
   public void scrollToSection(By locator) {
      try {
         WebElement section = driver.findElement(locator); // //span[@id='title']
         Actions actions = new Actions(driver);
         actions.moveToElement(section).scrollByAmount(500, 0).perform();

      } catch (NoSuchElementException e) {
         System.out.println("Section not found");
      }

   }

   public void scrollToRight(WebElement scrollArea,int times) throws InterruptedException {
      Actions act = new Actions(driver);
      act.moveToElement(scrollArea).click().perform();
      for(int i=0;i<times;i++){
         act.sendKeys(Keys.ARROW_RIGHT).perform();
         Thread.sleep(1000);
      }
   }

   //get last  movie details
   

   public String[] getMovieLabels(WebElement film) {
      List<String> labels = new ArrayList<>();
      // extrxt maturity label
      try {
         WebElement maturityLabel = film.findElement(By.xpath("//div[@aria-label='U/A']"));
         labels.add(maturityLabel.getText());

      } catch (NoSuchElementException e) {
         labels.add("Maturity label not found");
      }
      // film.findElement(By.xpath("")).getText();
      return labels.toArray(new String[0]);
   }

}
