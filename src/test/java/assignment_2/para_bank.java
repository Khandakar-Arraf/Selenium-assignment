package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.List;

public class para_bank {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm;jsessionid=32D7F24213525C5CAABF9AF4912E09B1");
        driver.manage().window().maximize();

        Thread.sleep(1500);
        //print text below the logo
        System.out.println(driver.findElement(By.cssSelector(".caption")).getText());
        List<WebElement> tags = driver.findElements(By.tagName("a"));

        System.out.println("links--------");
        for (WebElement i:tags){
            System.out.println(i.getText());
        }
        driver.quit();

    }
}
