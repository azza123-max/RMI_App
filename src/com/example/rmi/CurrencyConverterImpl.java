package com.example.rmi;


import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;


public class CurrencyConverterImpl extends UnicastRemoteObject implements CurrencyConverter {


// Example conversion rate (1 EUR ≈ 3.3 TND). Adjust as needed.
private static final double RATE = 3.3;


public CurrencyConverterImpl() throws RemoteException {
super();
}


@Override
public double convertToEuro(double amountTND) throws RemoteException {
return amountTND / RATE;
}
}