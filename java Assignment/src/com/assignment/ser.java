package com.assignment;

import java.io.*;


class CusObj implements Serializable {
 private String name;
 private int age;

 public CusObj(String name, int age) {
     this.name = name;
     this.age = age;
 }

 public String getName() {
     return name;
 }

 public int getAge() {
     return age;
 }
}

public class ser {
 public static void main(String[] args) {
     
     CusObj obj = new CusObj("Suraj", 24);

    
     try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("object.ser"))) {
         outputStream.writeObject(obj);
         System.out.println("Object serialized successfully.");
     } catch (IOException e) {
         e.printStackTrace();
     }

     
     try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("object.ser"))) {
         CusObj deserializedObj = (CusObj) inputStream.readObject();
         System.out.println("Object deserialized successfully.");
         System.out.println("Name: " + deserializedObj.getName());
         System.out.println("Age: " + deserializedObj.getAge());
     } catch (IOException | ClassNotFoundException e) {
         e.printStackTrace();
     }
 }
}