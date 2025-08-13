package com.wipro;


import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;


public class Mnioc {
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
                System.out.println("File created at " + cFile.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void readFile() {
        Path f = Paths.get(fileName);
        try (FileChannel fileChannel = FileChannel.open(f, StandardOpenOption.READ)) {
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            while (fileChannel.read(buffer) > 0) {
                buffer.flip();
                while (buffer.hasRemaining()) {
                    System.out.print((char) buffer.get());
                }
                buffer.clear();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void writeFile(String fileName) {
        Path f = Paths.get(fileName);
        try (FileChannel fileChannel = FileChannel.open(f, StandardOpenOption.WRITE, StandardOpenOption.CREATE)) {
            String content = "Johny Johny, Yes Papa,\nEating sugar? No Papa";
            ByteBuffer buffer = ByteBuffer.wrap(content.getBytes());
            fileChannel.write(buffer);
            System.out.println("Data Written Successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void appendFile(String fileName) {
        Path f = Paths.get(fileName);
        try (FileChannel fileChannel = FileChannel.open(f, StandardOpenOption.APPEND)) {
            String content = "\nTelling Lies? No Papa,\nOpen your Mouth, Ha Ha Ha :)";
            ByteBuffer buffer = ByteBuffer.wrap(content.getBytes());
            fileChannel.write(buffer);
            System.out.println("Data Appended Successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Mnioc mn = new Mnioc();

        // Create a directory
        mn.createDirectory();

        // Create a file
        mn.createFile("mydir/rhymes.txt");
        System.out.println("--Writing ---");
        // Write to a file
        mn.writeFile(mn.fileName);
        System.out.println("--Reading ---");
        // Read from file
        mn.readFile();
        System.out.println("--Appending ---");
        // Append to a file
        mn.appendFile(mn.fileName);
        System.out.println("--Read after append ---");
        // Read from file
        mn.readFile();
    }
}
