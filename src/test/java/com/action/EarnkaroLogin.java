package com.action;

import org.testng.annotations.Test;

import com.basetest.BaseTest;
import com.execeldatautility.Datautil;
import com.pageobjects.Loginpage;

public class EarnkaroLogin extends BaseTest {

	@Test(dataProvider = "EarnkaroLogin", dataProviderClass = Datautil.class)
	public void getlogin(String num) throws Exception {

		driver = lauchBrowser();
		driver.get("https://earnkaro.com/");

		Loginpage lp = new Loginpage(driver);
		System.out.println(num);
		lp.get_login(num);
		driver.close();

	}

}
