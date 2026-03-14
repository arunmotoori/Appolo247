package com.parameter;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
	
	public static Properties loadPropertiesFile() {

		Properties prop = new Properties();
		try {
			prop.load(new FileInputStream(
					System.getProperty("user.dir") + "//src//test//resources//PropertyData//Data.properties"));
		} catch (IOException e) {
			e.printStackTrace();
		}

		return prop;

	}

}
