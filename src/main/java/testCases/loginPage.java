package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class loginPage {

    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.driver.chrome","C:\\Program Files\\Path\\Webdriver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        WebElement appoint = driver.findElement(By.xpath("//div[@class='text-vertical-center']/a[@class='btn btn-dark btn-lg']"));
        appoint.click();
        Thread.sleep(5000);
        System.out.println("1");

        // Login page test cases
        WebElement userNm = driver.findElement(By.id("txt-username"));
        userNm.sendKeys("John Doe");
        Thread.sleep(1000);

        WebElement pwd = driver.findElement(By.id("txt-password"));
        pwd.sendKeys("ThisIsNotAPassword");
        Thread.sleep(1000);

        driver.findElement(By.id("btn-login")).click();
        Thread.sleep(1000);

        // Make an appointment page
        //Select dropdown
        WebElement facility_dropdown = driver.findElement(By.id("combo_facility"));
        Thread.sleep(2000);
        Select objSelect = new Select(facility_dropdown);
        objSelect.selectByVisibleText("Hongkong CURA Healthcare Center");

        //Select radio button
        driver.findElement(By.id("radio_program_medicaid")).click();
        Thread.sleep(2000);

        // date selection by using date picker
        WebElement datePicker = driver.findElement(By.xpath("//*[@id='txt_visit_date']"));
        Thread.sleep(5000);
        datePicker.click();
        Thread.sleep(5000);

        driver.findElement(By.xpath("(//*[@class='day'])[2]")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("txt_comment")).sendKeys("Testing Testing Testing timeeeeeeeee!!");
        Thread.sleep(2000);

        driver.findElement(By.id("btn-book-appointment")).click();
        Thread.sleep(2000);

        driver.findElement(By.linkText("Go to Homepage")).click();
        Thread.sleep(2000);

//      System.out.println("2");
        driver.quit();
    }
}
