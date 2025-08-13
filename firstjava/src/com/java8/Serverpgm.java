package com.java8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Serverpgm {

	static int port=2024;
	public static void main(String[] args) {
		try {
			ServerSocket s = new ServerSocket(port);
			System.out.println("The server socket is created " +s);
			
			Socket	soc=s.accept();
			System.out.println("The server accepted the client");
			
			BufferedReader br  = new BufferedReader(new InputStreamReader(soc.getInputStream()));
			PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(soc.getOutputStream())),true);
			
			while(true) {
				String str = br.readLine();
				if(str.equals("End")) {
					break;
				}
				System.out.println(str);
				out.println("Ok Received. Thank you !!!");
			}

			
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		

	}

}
