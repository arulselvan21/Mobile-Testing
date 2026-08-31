package hooks;



import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtils;

public class HooksClass extends BaseClass {
	 @Before
	    public void startTest() throws Exception {

	        setup();
	    }

	    @After
	    public void endTest(Scenario scenario) {

	        try {

	            if (scenario.isFailed()) {

	                ScreenshotUtils.captureScreenshot(
	                        driver,
	                        scenario.getName());

	                System.out.println(
	                        "Screenshot Captured");
	            }

	        } catch (Exception e) {

	            e.printStackTrace();
	        }

	        tearDown();
	    }
	}


