package AppiumAcademy;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class AppiumBasics extends BaseTest
{
	@Test
	public void wifiSettingName() throws MalformedURLException, URISyntaxException
	{
		//code to start server
		//AndroidDriver, IOS
		//Appium code -> Appium Server -> Mobile	
		//Actual automation
		//ClassName, Id, XPath, AccessibilityId, androidUIAutomator
		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		//XPath = tagName[@attribute = 'value']
		driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\'3. Preference dependencies\']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("(//android.widget.RelativeLayout)[2]")).click();
		String alertTitle = driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alertTitle, "WiFi settings");
		driver.findElement(By.id("android:id/edit")).sendKeys("Derbala Wifi");
		driver.findElements(AppiumBy.className("android.widget.Button")).get(1).click();
	}

}
