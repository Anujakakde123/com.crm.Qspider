package com.com.FileUtility;
import java.time.LocalDateTime;

public class screnshotfactory {


		public static String createFile(String baseName) {
			
	        LocalDateTime dateTime=LocalDateTime.now();//java class
			String dynamic=dateTime.toString().replaceAll(":","-");
			System.out.println(dynamic);
			String fileName = baseName + dynamic;

	        return fileName;
		}

	}

