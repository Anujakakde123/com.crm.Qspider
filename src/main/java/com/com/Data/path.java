package com.com.Data;

public class path {
	private final String conPath=".\\src\\test\\resources\\comfiguration.properties";
	public String getConPath() {
		return this.conPath;
		}
private static final String dws Login="C:\\Users\\Admin\\Desktop\\DETAIL ANUJA\\DwsLogin.xlsx";	

public static String getDwsLogin(){
	return dwsLogin();
}


	private static final String screenShot="C:\\eclips\\automation\\com.crm.seleniumM8\\ScreenShot\\";
	public static String getScreenPath() {
		return screenShot;
	}
}