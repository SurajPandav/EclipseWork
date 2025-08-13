package com.wipro;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileDemo {

	public static void main(String[] args) {

		try {
			FileWriter fileWriter = null;
			try {
				fileWriter = new FileWriter("D:/myfile.txt");
				// inherited method from java.io.OutputStreamWriter
				fileWriter.write(65);
				fileWriter.write(66);
				fileWriter.write(67);
			} catch (Exception e) {
				e.printStackTrace();
			} finally {
				try {
					if (fileWriter != null) {
						fileWriter.flush();
						fileWriter.close();
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

			FileReader rd = new FileReader("myfile.txt");
			int characters;
			while ((characters = rd.read()) != -1) {
				System.out.println("from file");
				System.out.println((char) characters);
			}
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

}
