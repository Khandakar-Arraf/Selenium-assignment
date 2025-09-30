package assignment_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class WIndow_tab {
    public static void main(String[] args) {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
        String originalWindow = driver.getWindowHandle();
        String originalTitle = driver.getTitle();
        driver.manage().window().maximize();

        driver.findElement(By.cssSelector("button[title='New Tab']")).click();
        driver.switchTo().newWindow(WindowType.TAB);
        System.out.println(originalTitle);
        driver.quit();

        //new tab atuomation

        WebDriver driver1 = new FirefoxDriver();
        driver1.get("https://www.tutorialspoint.com/selenium/practice/browser-windows.php");
        String originalWindow1 = driver1.getWindowHandle();
        String originalTitle1 = driver1.getTitle();
        driver1.manage().window().maximize();

        driver1.findElement(By.xpath("//button[normalize-space()='New Window']")).click();



    }
}
