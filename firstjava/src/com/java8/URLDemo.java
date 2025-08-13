package com.java8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class URLDemo {

	public static void main(String[] args) {
		try {
			URL url = new URL("http://www.example.com");
			
			URLConnection urlcon = url.openConnection();
			
			BufferedReader br  = new BufferedReader(new InputStreamReader(urlcon.getInputStream()));
			
			String line;
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
			br.close();
			
			
		} catch (MalformedURLException e) {
		
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}

	}

}