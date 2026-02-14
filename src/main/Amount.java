package main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author steph
 */
public class Amount {
    private double value;
    private final String currency;


    //no need to add a String, bc is a fixed value ang the toString code is fixing it.
    public Amount(double amount) {
        this.value = amount;
        this.currency = "euros";
    }

    public double getValue() {
        return value;
    }
    
    public void setValue(double value) {
        this.value = value;
    }
    
    //method that sums the amount of the initial cash with the sale
    public void sumAmount(double totalAmount){
        this.value += totalAmount;
    }
    
    
    @Override
    public String toString() {
        return  " " + value + " " + currency;
    }
    

    
    
    
}
