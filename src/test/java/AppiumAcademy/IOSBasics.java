package AppiumAcademy;

import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class IOSBasics extends IOSBaseTest
{
	@Test
	public void IOSBasicsTest()
	{
		driver.findElement(AppiumBy.accessibilityId("Alert Views")).click();
		//driver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Text Entry']")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`label == 'Text Entry'`")).click();
		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeCell")).sendKeys("Hello World");
		driver.findElement(AppiumBy.accessibilityId("OK")).click();
		//driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND value == 'Confirm / Cancel'")).click();
		driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND value BEGINSWITH[c]  'Confirm'")).click();
		//driver.findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND value ENDSWITH[c]  'Cancel'")).click();
		String messageText = driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A message' ")).getText();
		System.out.println(messageText);
		driver.findElement(AppiumBy.iOSNsPredicateString("LABEL == 'Confirm'")).click();
	}

}
