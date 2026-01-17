package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BuyRentPage {

    private WebDriver driver;

    private By buyButton = By.xpath("//button[text()='Buy']");
    private By rentButton = By.xpath("//button[text()='Rent']");

    public BuyRentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void buyProduct() {
        driver.findElement(buyButton).click();
    }

    public void rentProduct() {
        driver.findElement(rentButton).click();
    }
}
