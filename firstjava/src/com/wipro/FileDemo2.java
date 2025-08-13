package com.wipro;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileDemo2 {

	public static void main(String[] args) {
		try {
			File f = new File("D:/one.txt");

			if(f.createNewFile()) {
				System.out.println("File Created");
			}else {
				System.out.println("File not created");
			}

			if (f.exists()) {

				System.out.println(f.getName());
				System.out.println(f.getPath());
				System.out.println(f.length());
				f.setReadable(false);
				System.out.println(f.canRead());
				FileReader rd = new FileReader("one.txt");
				int characters;
				while ((characters = rd.read()) != -1) {
					System.out.println("from file");
					System.out.println((char) characters);
				}
			}
			
			
			
		/*	File f1 = new File("D:\\two.txt");
			if(f.renameTo(f1)){
				System.out.println("File Renamed");
			
			}else {
				System.out.println("File not renamed");
			}
			
			if(f1.delete()){
				System.out.println("File Deleted");
			
			}else {
				System.out.println("File not Deleted");
			}
		*/	
			File mydir = new File("D:/AAA/bbb");
			if(mydir.mkdir()){
				System.out.println("Direc created" + mydir.getAbsolutePath());
			
			}else {
				System.out.println("Direc NOT created");
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
