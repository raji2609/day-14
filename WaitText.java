import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class WaitText {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://vinothqaacademy.com/wait-statement/");

        
        driver.findElement(By.xpath("//button[contains(text(),'Click Me')]")).click();

       
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement textbox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter First Name']")));

       
        textbox.sendKeys("raji");
    }
}