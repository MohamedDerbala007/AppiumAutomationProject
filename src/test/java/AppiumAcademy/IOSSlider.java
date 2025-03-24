package AppiumAcademy;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class IOSSlider extends IOSBaseTest
{
	@Test
	public void IOSSliderTest() throws InterruptedException
	{
		WebElement slider = driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeSlider[`label == 'AppElem'`]"));
		slider.sendKeys("0%");
		System.out.println(slider.getDomAttribute("value"));
		Assert.assertEquals("0%", slider.getDomAttribute("value"));
		Thread.sleep(2000);
		slider.sendKeys("1%");
		System.out.println(slider.getDomAttribute("value"));
		Assert.assertEquals("100%", slider.getDomAttribute("value"));
		Thread.sleep(2000);
	}

}
