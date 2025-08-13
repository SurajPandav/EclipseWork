package com.assignment;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Contact {
    private TreeMap<String, String> nwContact;

    public Contact() {
        nwContact = new TreeMap<>();
    }

   
    public void addContact(String name, String phNumber) {
        nwContact.put(name, phNumber);
        System.out.println("Contact added Successfully");
    }
    
    public void deleteContact(String name) {
        if(nwContact.containsKey(name))
        {
        	nwContact.remove(name);
        }
        System.out.println("Contact deleted Successfully");
    }

   
    public String getContact(String name) {
        return nwContact.get(name);
    }

    
    public void displayContacts() {
        for (Map.Entry<String, String> entry : nwContact.entrySet()) {
            System.out.println("Name= " + entry.getKey() + ", Number= " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Contact con = new Contact();
        Scanner scanner = new Scanner(System.in);
        
        con.addContact("Suraj", "4569325454");
        con.addContact("Rahul", "646546544");
        con.addContact("Mahesh", "8544571144");
        con.addContact("Pratik", "4569325454");
       con.displayContacts();
        
       System.out.println(con.getContact("Pratik"));
        }
    
}
