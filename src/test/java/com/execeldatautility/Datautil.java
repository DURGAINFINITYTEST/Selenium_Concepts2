package com.execeldatautility;

import org.testng.annotations.DataProvider;

public class Datautil {
	
    @DataProvider(name = "EarnkaroLogin")
	public Object[][] getExcelData() throws Exception {
		 ExlUtility excel=new  ExlUtility("D:\\GIT\\users.xlsx","dp");
		return  excel.getAllData();
	}

}
