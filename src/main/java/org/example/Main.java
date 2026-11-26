package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
//        //הכנסת שם פרטי,משפחה ומייל
//        driver.findElement(By.id("firstname")).sendKeys("nechama");
//        driver.findElement(By.id("lastname")).sendKeys("halevi");
//        driver.findElement(By.id("email")).sendKeys("nh4664@gmail.com");
//        //לחיצה על next
//        driver.findElement(By.id("next")).click();
//
//        driver.findElement(By.id("Beginner")).click();
//        //לחיצה על next
//        driver.findElement(By.id("next")).click();
//
//        driver.findElement(By.id("streetname")).sendKeys("sdey chemed");
//        driver.findElement(By.id("city")).sendKeys("modi'in Ilit");
//        driver.findElement(By.id("streetnumber")).sendKeys("8");
//        //לחיצה על next
//        driver.findElement(By.id("finish")).click();


        //תרגיל 2
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
//        //הכנסת 2 תווים בשם פרטי ושם משפחה
//        driver.findElement(By.id("firstname")).sendKeys("ne");
//        driver.findElement(By.id("lastname")).sendKeys("vi");
//        driver.findElement(By.id("email")).sendKeys("nh4664com");
//        driver.findElement(By.id("next")).click();
//        String errorFirstname = driver.findElement(By.id("firstname-error")).getText();
//        String errorLastname = driver.findElement(By.id("lastname-error")).getText();
//        String errorEmail = driver.findElement(By.id("email-error")).getText();
//        System.out.println("הודעת שגיאה כאשר מכניסים פחות מ3 תווים בשם פרטי: " + errorFirstname);
//        System.out.println("הודעת שגיאה כאשר מכניסים פחות מ3 תווים בשם משפחה: " + errorLastname);
//        System.out.println("הודעת שגיאה כאשר מכניסים ערך לא ולידי: " + errorEmail);
//
//        driver.close();

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://automation.co.il/tutorials/selenium/demo1/indexID.html");
        //הכנסת שם פרטי,משפחה ומייל
        driver.findElement(By.id("firstname")).sendKeys("nechama");
        driver.findElement(By.id("lastname")).sendKeys("halevi");
        driver.findElement(By.id("email")).sendKeys("nh4664@gmail.com");
        //וידוא שעברנו לטאב הבא
        String accountt = driver.findElement(By.className("moving-tab")).getText();
        System.out.println(accountt);
        //לחיצה על next
        driver.findElement(By.id("next")).click();
        driver.findElement(By.id("Beginner")).click();
        //לחיצה על next
        driver.findElement(By.id("next")).click();

        driver.findElement(By.id("streetname")).sendKeys("sdey chemed");
        driver.findElement(By.id("city")).sendKeys("modi'in Ilit");
        driver.findElement(By.id("streetnumber")).sendKeys("8");
        //לחיצה על next
        driver.findElement(By.id("finish")).click();
        //בדיקת ההודעה הירוקה
        String massage = driver.findElement(By.className("bs-calltoaction bs-calltoaction-success")).getText();
        System.out.println(massage);

        driver.close();





    }
}