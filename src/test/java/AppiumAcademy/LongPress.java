package AppiumAcademy;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class LongPress extends BaseTest
{
	@Test
	public void LongPressGesture() throws MalformedURLException, URISyntaxException, InterruptedException
	{
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\'Expandable Lists\']")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement element1 =driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
		//((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(("elementId"),((RemoteWebElement)element1).getId(),
				//"duration", "2000"));
		longPressAction(element1);
		//WebElement sampleMenu = driver.findElement(By.id("android:id/title"));
		//Assert.assertTrue(sampleMenu.isDisplayed());
		String menuText = driver.findElement(By.id("android:id/title")).getText();
		Assert.assertEquals(menuText, "Sample menu");
	}

}
