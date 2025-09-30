package assignment_3;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

import java.util.Collection;

public class Iframe {

    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/frames.php");
        String title = driver.getTitle();
        WebElement iframe = driver.findElement(By.tagName("iframe"));
        driver.switchTo().defaultContent();

        Assert.assertEquals(title,"Selenium Practice - Frames");

        driver.switchTo().frame(iframe);
        driver.findElement(By.cssSelector("a[title='back to Selenium Tutorial']")).click();
    }
}
