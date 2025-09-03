package com.eurotech.step_defs;


import com.eurotech.utilities.BrowserUtils;
import com.eurotech.utilities.Driver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;

import java.time.Duration;

public class Hooks {

    @Before(order = 0)
    public void setUp(){
        Driver.get().manage().window().setPosition(new Point(-1000,0));
        Driver.get().manage().window().maximize();
        Driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(15));


    }

    @After(order = 0)
    public void tearDown(Scenario scenario){
        if (scenario.isFailed()){
           final byte[] screenshotAs = ((TakesScreenshot) Driver.get()).getScreenshotAs(OutputType.BYTES);
           scenario.attach(screenshotAs,"image/png","screenshot");
        }
       // BrowserUtils.waitFor(2);
        Driver.closeDriver();

    }

}
