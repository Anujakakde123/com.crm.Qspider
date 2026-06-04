package com.com.FileUtility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.com.Data.path;

public class SamebutDiffrent {
@DataProvider(name="DwsLogin")
public Object[][] sender() throws EncryptedDocumentExcepton ,IOException{
	Object[][] obj=new Object[3][2];
	FileInputStream fis=new FileInputStream(path.getDwsLogin());
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("Login");
	obj[0][1]=sh.getRow(0).getCell(1).toString();
	obj[0][1]=sh.getRow(0).getCell(1).toString();
	obj[1][0]=sh.getRow(1).getCell(0).toString();
	obj[1][1]=sh.getRow(1).getCell(1).toString();
	obj[2][0]=sh.getRow(2).getCell(0).toString();
	obj[2][1]=sh.getRow(2).getCell(1).toString();
	String[][] Obj= Readfromexcel.multipleData(path.getDwsLogin(),"Login");
	return obj;
}
@Test(dataprovider="dwsLogin")
public void reciver(String)
	
}
}
