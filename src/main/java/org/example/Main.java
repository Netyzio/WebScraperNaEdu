package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://praha.educanet.cz/teachers/pedagogicky-sbor/");

        Thread.sleep(2000);
        List<WebElement> elements2 = driver.findElements(By.xpath("//*[contains(@class, 'contact-mail contact-no-icon')]"));
        List<WebElement> elements1 = driver.findElements(By.xpath("//*[contains(@class, 'post-box-title-inner')]"));

        elements2.add(57, elements1.get(57));


        try (FileWriter csvWriter = new FileWriter("output.csv")) {


            for (int i = 0; i < elements1.size() - 1; i++) {
                WebElement element1 = elements1.get(i);
                WebElement element2 = elements2.get(i);

                csvWriter.write(element1.getText() + "," + element2.getText());
                csvWriter.write("\n");
            }

            System.out.println("Data written to output.csv successfully!");
        } catch (IOException _) {

        }




    }
}