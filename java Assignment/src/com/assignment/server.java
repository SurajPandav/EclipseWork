package com.assignment;

import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8888)) {
            System.out.println("Server started. Waiting for clients...");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket);

                // Handle client request in a separate thread
                new ClientHandler(socket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static class ClientHandler extends Thread {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());

                // Read serialized object from client
                Object request = objectInputStream.readObject();
                if (request instanceof Request) {
                    Request req = (Request) request;
                    double result = compute(req.getNum1(), req.getNum2(), req.getOperation());

                    // Send result back to client
                    objectOutputStream.writeObject(result);
                }

                objectInputStream.close();
                objectOutputStream.close();
                socket.close();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }

        private double compute(double num1, double num2, String operation) {
            switch (operation) {
                case "+":
                    return num1 + num2;
                case "-":
                    return num1 - num2;
                case "*":
                    return num1 * num2;
                case "/":
                    if (num2 != 0) {
                        return num1 / num2;
                    } else {
                        return Double.NaN; // Indicate division by zero
                    }
                default:
                    return Double.NaN; // Invalid operation
            }
        }
    }
}
