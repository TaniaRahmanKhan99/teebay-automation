package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    private WebDriver driver;

    private By addProductBtn = By.xpath("//button[contains(text(),'Add Product')]");
    private By titleInput = By.id("title");
    private By priceInput = By.id("price");
    private By categoryDropdown = By.id("category");
    private By submitBtn = By.xpath("//button[text()='Submit']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createProduct(String title, String price) {
        driver.findElement(addProductBtn).click();
        driver.findElement(titleInput).sendKeys(title);
        driver.findElement(priceInput).sendKeys(price);
        driver.findElement(categoryDropdown).sendKeys("ELECTRONICS");
        driver.findElement(submitBtn).click();
    }
}

