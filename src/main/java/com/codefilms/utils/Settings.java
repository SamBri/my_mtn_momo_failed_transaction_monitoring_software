package com.codefilms.utils;

import java.io.FileInputStream;
import java.util.Properties;

import lombok.extern.slf4j.Slf4j;

public class Settings {
	
	private static final Properties PROP = new Properties();
	
	static {
	
		
		try(FileInputStream fis = new FileInputStream("./src/main/resources/application-dev.properties"))
		{
			
			PROP.load(fis);
				
		}catch(Exception e) {
		
			
	    	LogUtil.logger.error("SettingsInitException", e);
			
			
		}
		
		
		
	}
	
	
	public static String getProperty(String key) {
		
		
		return PROP.getProperty(key);
	}
	

}
