package com.com.FileUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Readfromexcel {
	public static Sheet singleData(String path,String sheet,int row,int colom) throws IOException{
	FileInputStream fis=new FileInputStream(path);
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet(sheet);
	String data=sh.getRow(row).getCell(colom).toString();
	return sh;
	}
}