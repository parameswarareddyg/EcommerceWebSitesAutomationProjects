package com.gunnampalli.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.gunnampalli.constants.FrameworkConstants;
import com.gunnampalli.exceptions.IOFileExceptions;

public final class ReadExcelDataUtils {


	private ReadExcelDataUtils()
	{

	}

	public static List<Map<String,String>> getExcelData(String sheetName)
	{
		List<Map<String,String>> list = new ArrayList<>();
		try(FileInputStream fis = new FileInputStream(FrameworkConstants.getExcelfilepath());
			XSSFWorkbook workbook = new XSSFWorkbook(fis))		
		{
			
			XSSFSheet sheet = workbook.getSheet(sheetName);

			int rowCount = sheet.getPhysicalNumberOfRows();
			int columnCount = sheet.getRow(0).getLastCellNum();

			Map<String,String> map = null;
			for(int i=1;i<rowCount;i++)
			{
				map = new HashMap<>();
				for(int j=0;j<columnCount;j++)
				{
					String key = sheet.getRow(0).getCell(j).getStringCellValue();
					String value = sheet.getRow(i).getCell(j).getStringCellValue();

					map.put(key, value);
				}
				list.add(map);
			}

		} catch (FileNotFoundException e) {
			throw new com.gunnampalli.exceptions.FileNotFoundException("Excel File Not Found Exception");
		} catch (IOException e) {
			throw new IOFileExceptions();
		}

		return list;
	}

}
