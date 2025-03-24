package AppiumAcademy;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest 
{
	public AndroidDriver driver;
	public AppiumDriverLocalService service;

	@BeforeClass
	public void configureAppium() throws MalformedURLException, URISyntaxException
	{
		//code to start server
		service = new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\Mohamed.Derbala\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				.withIPAddress("127.0.0.1").usingPort(4723).build();
		service.start();
		//AndroidDriver, IOS
		//Appium code -> Appium Server -> Mobile
		UiAutomator2Options options = new UiAutomator2Options();
		//options.setDeviceName("DerbalaEmulator");//emulator
		options.setDeviceName("Android Deevice"); // real device
		options.setChromedriverExecutable("E:\\Automation Projects\\Egyptian_Post_Authority_Automation_Project\\drivers\\chromedriver.exe");
		options.setApp("E:\\Automation Projects\\Appium\\src\\test\\java\\resources\\ApiDemos-debug.apk");
		//options.setApp("E:\\Automation Projects\\Appium\\src\\test\\java\\resources\\General-Store.apk");
		driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void longPressAction(WebElement element)
	{
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(("elementId"),((RemoteWebElement)element).getId(),
				"duration", "2000"));
	}
	
	public void scrollToEndAction()
	{
		boolean canScrollMore;
		do
		{
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
					"left", 100, "top", 100, "width", 200, "height", 200,
					"direction", "down",
					"percent", 1.0
					));
		}while(canScrollMore);
	}
	
	public void swipeAction(WebElement element, String direction)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement)element).getId(),
			    "direction", direction,
			    "percent", 0.25
			));
	}
	
	public double getFormattedAmount(String amount)
	{
		double price = Double.parseDouble(amount.substring(1));
		return price;
	}

	@AfterClass
	public void tearDown()
	{
		driver.quit();
		service.stop();
	}

}
