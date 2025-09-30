package assignment_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class drop_down {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();

        Thread.sleep(1500);
        Select state = new Select(driver.findElement(By.cssSelector("#state")));
        state.selectByValue("Rajasthan");

        Thread.sleep(1500);
        Select city = new Select(driver.findElement(By.cssSelector("#city")));
        city.selectByValue("Meerut");
        driver.close();
    }
}
