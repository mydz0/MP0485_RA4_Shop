package model;

import java.util.ArrayList;
import main.Amount;

public class Sale {

    Cliente client;
    ArrayList<Product> products;
    Amount amount;//change to Amount class

    public Sale(Cliente client, ArrayList<Product> products, Amount amount) {
        this.client = client;
        this.products = products;
        this.amount = amount;
    }

    public Cliente getClient() {
        return client;
    }

    public void setClient(Cliente client) {
        this.client = client;
    }

    
    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<Product> products) {
        this.products = products;
    }

    public Amount getAmount() {
        return amount;
    }

    public void setAmount(Amount amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        String info = " ";
        for (Product product : products) {
            if (product != null) {
                info += product.getName() + " ,";
            }
        }
        return "\nSale \n Client= " + client.getName() + "|| Products=" + info + " || Amount=" + amount;
    }

}
