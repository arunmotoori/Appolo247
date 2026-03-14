package com.parameter;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="loginCredentialsSupplier")
	public Object[][] supplyAccountCredentials() {
		
		Object[][] data = {{"9908895533"},{"9959906991"}};
		return data;
		
	}

}
