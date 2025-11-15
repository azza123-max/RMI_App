package com.example.rmi;


import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class Server {
public static final String SERVICE_NAME = "CurrencyConverterService";


public static void main(String[] args) {
try {
// Create registry on port 1099
Registry registry = LocateRegistry.createRegistry(1099);


// Create service object
CurrencyConverterImpl converter = new CurrencyConverterImpl();


// Bind service
registry.rebind(SERVICE_NAME, converter);


System.out.println("CurrencyConverterService is running...");
} catch (Exception e) {
System.err.println("Server error: " + e);
e.printStackTrace();
}
}
}