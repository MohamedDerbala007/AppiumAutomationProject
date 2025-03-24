package AppiumAcademy;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileBrowserTest extends BrowserBaseTest
{
	@Test
	public void browserTest()
	{
		/*
		driver.get("http://google.com");
		System.out.println(driver.getTitle());
		driver.findElement(By.name("q")).sendKeys("rahul shetty academy");
		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
		*/
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.xpath("//span[@class='navbar-toggler-icon']")).click();
		driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[1]/a")).click();
		((JavascriptExecutor) driver).executeScript("window.scrollBy(0,1000)", "");
		String text = driver.findElement(By.xpath("/html/body/app-root/app-product-details/div/div[2]/div/ul/div[3]/li/div/div/a")).getText();
		Assert.assertEquals(text, "Devops");
	}

}
