package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigurationReader {

	private static String path=System.getProperty("user.dir")+"\\src\\main\\resources\\config.properties";
	private static Properties prop=new Properties();
	
	static {
		try {
			FileInputStream fis=new FileInputStream(path);
			prop.load(fis);
			fis.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public static String get(String key) {
		return prop.getProperty(key);
	}
}
