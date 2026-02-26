import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://easyshiksha.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//*[@id='ctl00_act_signin']")).click();


        Thread.sleep(3000);

        driver.findElement(By.xpath("//*[@id='m_name']"))
                .sendKeys("Testing");

        driver.findElement(By.xpath("//*[@id='m_email']"))
                .sendKeys("test2547@gmail.com");

        driver.findElement(By.xpath("//*[@id='newphonenumber']"))
                .sendKeys("6589888889");

        driver.findElement(By.xpath("//*[@id='m_password']"))
                .sendKeys("test");

        driver.findElement(By.xpath("//*[@id='register-m_log']"))
                .click();


        Thread.sleep(10000);

        driver.quit();
    }
}