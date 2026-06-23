package utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class Screenshortutil {

	public static String takeScreenshot(Page page, String testName)
	{
		String timestamp=new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		String path="test-output/screenshots/"+timestamp+"_"+timestamp+".jpg";
		//String projectPath=System.getProperty("user.dir");
		//String absolutePath=projectPath+"/"+path;
		
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
	}
}
