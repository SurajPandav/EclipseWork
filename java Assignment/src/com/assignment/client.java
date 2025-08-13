package com.assignment;

import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int serverPort = 8888;

        try (Socket socket = new Socket(serverAddress, serverPort)) {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());

            // Create and send serialized object to server
            Request request = new Request(2, 5, "+");
            objectOutputStream.writeObject(request);

            // Receive result from server
            double result = (double) objectInputStream.readObject();
            System.out.println("Result from server: " + result);

            objectInputStream.close();
            objectOutputStream.close();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

class Request implements Serializable {
    private static final long serialVersionUID = 1L;
    private double num1;
    private double num2;
    private String operation;

    public Request(double num1, double num2, String operation) {
        this.num1 = num1;
        this.num2 = num2;
        this.operation = operation;
    }

    public double getNum1() {
        return num1;
    }

    public double getNum2() {
        return num2;
    }

    public String getOperation() {
        return operation;
    }
}
