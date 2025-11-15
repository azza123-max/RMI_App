package com.example.rmi;


import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;


public class Client {
public static void main(String[] args) {
try {
Scanner sc = new Scanner(System.in);
System.out.print("Enter amount in TND to convert: ");
double amount = sc.nextDouble();


Registry registry = LocateRegistry.getRegistry("localhost", 1099);
CurrencyConverter stub = (CurrencyConverter) registry.lookup(Server.SERVICE_NAME);


double result = stub.convertToEuro(amount);


System.out.println(amount + " TND = " + result + " EUR");
} catch (Exception e) {
System.err.println("Client error: " + e);
e.printStackTrace();
}
}
}