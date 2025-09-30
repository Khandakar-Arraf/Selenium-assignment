package assignment_3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.Alert;

public class selenium_3rd_assignment {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new EdgeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
        driver.manage().window().maximize();
        driver.findElement(By.cssSelector("button[onclick='showAlert()']")).click();
        Thread.sleep(500);
        Alert alert = driver.switchTo().alert();
        alert.accept();

       driver.findElement(By.cssSelector("button[onclick='myDesk()']")).click();
        Thread.sleep(500);
        Alert alert2 = driver.switchTo().alert();
        alert2.accept();

        driver.findElement(By.cssSelector("button[onclick='myPromp()']")).click();
        Thread.sleep(600);
        Alert alert3 = driver.switchTo().alert();
        alert3.sendKeys("hello testing 123...");
        Thread.sleep(900);
        alert3.accept();





    }

}
