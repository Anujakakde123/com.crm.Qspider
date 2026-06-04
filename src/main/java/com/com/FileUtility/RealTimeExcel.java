package com.com.FileUtility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

public class RealTimeExcel {
	public void main()  throws EncryptedDocumentException ,IOException{
		String username1 =Readfromexcel.singleData(Path, getDwsLogin(), "sheet1", 0 ,0);
		System.out.println(username1);
		String password1= Readfromexcel.singleData(Path, getDwsLogin(),"sheet1", 0, 1);
		System.out.println(password1);
		String username2 = Readfromexcel.singleData(Path,getDwsLogin(),"sheet1",1,0);
		System.out.println(username2);
		String password2 = Readfromexcel.singleData(Path,getDwsLogin(),"sheet1",1,0);
		System.out.println(password2);

	}

}
