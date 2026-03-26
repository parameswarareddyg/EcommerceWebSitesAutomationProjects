package com.gunnampalli.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

import com.gunnampalli.constants.FrameworkConstants;
import com.gunnampalli.enums.ConfigProperties;
import com.gunnampalli.exceptions.FrameWorkExceptions;
import com.gunnampalli.exceptions.IOFileExceptions;


public final class PropertyUtils {
	private PropertyUtils()
	{
		
	}

	private static Properties properties = new Properties();
	private static final Map<String,String> configMap = new HashMap<>();
	
	static {
		try {
			FileInputStream fis = new FileInputStream(FrameworkConstants.getConfigfilepath());
			properties.load(fis);
			for (Map.Entry<Object, Object> entry : properties.entrySet()) {
				configMap.put(String.valueOf(entry.getKey()),String.valueOf(entry.getValue()));
			}
		} catch (FileNotFoundException e) {
			throw new com.gunnampalli.exceptions.FileNotFoundException("Properties file not loaded");
		} catch (IOException e) {
			throw new IOFileExceptions("IO Exception in Property file");
		}
	}
	
	public static String getConfigMap(ConfigProperties key)
	{
		if(Objects.isNull(key) || Objects.isNull(configMap.get(key.name().toLowerCase())))
		{
			throw new FrameWorkExceptions("Key : "+key+" Value is not Found in Properties File");
		}
		return configMap.get(key.name().toLowerCase());
	}
	
}
