package com.example.rmi;


import java.rmi.Remote;
import java.rmi.RemoteException;


public interface CurrencyConverter extends Remote {
double convertToEuro(double amountTND) throws RemoteException;
}