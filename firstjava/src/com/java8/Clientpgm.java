package com.java8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Clientpgm {

	public static void main(String[] args) {
		try {
			InetAddress addr = InetAddress.getByName("localhost");
			Socket soc = new Socket(addr, Serverpgm.port);
			System.out.println(soc);
			
			BufferedReader br  = new BufferedReader(new InputStreamReader(soc.getInputStream()));
			PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(soc.getOutputStream())),true);
			
			for(int i =1;i<=10;i++) {
				out.println("Hello Server take " + i);
			}
		
			out.println("End");
			System.out.println(br.readLine());
		} catch (UnknownHostException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}