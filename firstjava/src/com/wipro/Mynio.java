package com.wipro;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Iterator;
import java.util.List;

public class Mynio {
	String fileName = "mydir/rhymes.txt";
	public void createDirectory() {
		Path p = Paths.get("mydir");
		try {
			if (Files.exists(p)) {
				System.out.println("Directory already exists");
			} else {
				Path cPath = Files.createDirectories(p);
				System.out.println("Directory created at " + cPath.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void createFile(String fileName) {
		Path f = Paths.get(fileName);
		try {
			if (Files.exists(f)) {
				System.out.println("File already exists");
			} else {
				Path cFile = Files.createFile(f);
				System.out.println("Directory created at " + cFile.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void readFile() {
		Path f = Paths.get(fileName);
		try {
			List<String> data = Files.readAllLines(f);
			for (String str : data) {
				System.out.println(str);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void writeFile(String fileName) {
		Path f = Paths.get(fileName);
		try {
			String content = " Johny Johny , Yes Papa,\n Eating sugar ? No Papa";
			Files.write(f, content.getBytes());
			System.out.println("Data Written Successfully");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void appendFile(String fileName) {
		Path f = Paths.get(fileName);
		try {
			String content = "\n Telling Lies ? No Papa,\n Open your Mouth, Ha Ha Ha :)";
			Files.write(f, content.getBytes(), StandardOpenOption.APPEND);
			System.out.println("Data Appended Successfully");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		Mynio mn = new Mynio();
		
		// Create a directory
		mn.createDirectory();
		
		// Create a file
		mn.createFile("mydir/rhymes.txt");

		// Read from file
		mn.readFile();
		// Write to a file
		mn.writeFile(mn.fileName);

		// Read from file
		mn.readFile();

		// Append to a file
		mn.appendFile(mn.fileName);
		// Read from file
		mn.readFile();
	}

}
