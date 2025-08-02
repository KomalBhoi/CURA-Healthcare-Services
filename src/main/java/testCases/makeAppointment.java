package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class makeAppointment {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.driver.chrome","C:\\Program Files\\Path\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/#appointment");
        driver.manage().window().maximize();
        Thread.sleep(2000);
//
//        WebElement appoint = driver.findElement(By.xpath("//div[@class='text-vertical-center']/a[@class='btn btn-dark btn-lg']"));
//        appoint.click();
//        Thread.sleep(2000);

//        driver.quit();
    }
}
