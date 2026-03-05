
		import java.util.Set;
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;

		public class MultipleWindow {

		    public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();

		        driver.get("https://vinothqaacademy.com/multiple-windows/");

		        driver.manage().window().maximize();

		        String parent = driver.getWindowHandle();

		        
		        driver.findElement(By.xpath("//button[text()='New Browser Window']")).click();

		        Set<String> windows = driver.getWindowHandles();

		        for(String win : windows)
		        {
		            if(!win.equals(parent))
		            {
		                driver.switchTo().window(win);
		            }
		        }

		        System.out.println("Title of new window: " + driver.getTitle());
		    }
		}