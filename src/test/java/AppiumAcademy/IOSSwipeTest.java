package AppiumAcademy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class IOSSwipeTest extends IOSBaseTest
{
	@Test
	public void IOSSwipeTestDemo()
	{
		Map<String, String> params = new HashMap<String, String>();
		params.put("bundleId", "com.apple.mobileslideshow");
		driver.executeScript("mobile:launchApp", params);
		driver.findElement(AppiumBy.iOSNsPredicateString("label == 'All Photos'")).click();
		List<WebElement> allPhotos = driver.findElements(AppiumBy.iOSClassChain("**/XCUIElementTypeCell"));
		System.out.println(allPhotos.size());
		driver.findElement(By.xpath("//XCUIElementTypeCell[1]")).click();
		for(int i= 0; i<allPhotos.size(); i++)
		{
		String photoTime = driver.findElement(By.xpath("//XCUIElementTypeNavigationBar")).getDomAttribute("name");
		System.out.println(photoTime);
		Map<String, Object> args = new HashMap<String, Object>();
		args.put("direction", "left");
		driver.executeScript("mobile:swipe", args);
		}
		driver.navigate().back();
		driver.findElement(AppiumBy.accessibilityId("All Photos")).click();
		
	}

}
