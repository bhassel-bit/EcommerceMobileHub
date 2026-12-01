package testBase;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Optional;
import java.nio.file.Path;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseClass 
{
	public AndroidDriver driver;
	
	@BeforeClass
	@Parameters({"deviceName", "systemPort"})
	public void ConfigureAppium(@Optional("emulator-5554") String dn, @Optional("8200") String sysPort) throws MalformedURLException, URISyntaxException
	{
	UiAutomator2Options options = new UiAutomator2Options();
	options.setSystemPort(Integer.parseInt(sysPort));
	//options.setDeviceName("emulator-5554");
	options.setDeviceName(dn);
	options.setUdid(dn);
	options.setApp(Path.of("resources", "General-Store.apk").toAbsolutePath().toString());
	
	driver  = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	}
	
	@AfterClass(alwaysRun = true)
	public void tearDown()
	{
		if (driver != null) driver.quit();
       
		}
}
