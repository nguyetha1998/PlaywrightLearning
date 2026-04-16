package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	private static Properties property = new Properties();
	static {
		try {
			InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
			property.load(input);

			System.out.println(property.get("browser"));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static String get(String key) {
		return property.getProperty(key);
	}
}
