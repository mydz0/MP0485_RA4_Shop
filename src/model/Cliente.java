package model;

import main.Amount;
import main.Payable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author steph
 */
public class Cliente extends Person implements Payable {

    private final int MEMBER_ID = 456;
    private Amount BALANCE = new Amount(50.00);

    public Cliente(String name) {
        super(name);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public double getBALANCE() {
        return BALANCE.getValue();
    }

    public boolean inicio(int user) {
        if (user == MEMBER_ID) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean pay(Amount amount) {
        //obtener valores actuales
        double currentBalance = BALANCE.getValue();
        double amountPay = amount.getValue();

        //calcular saldo resultante después del pago
        double finalBalance = currentBalance - amountPay;

        //verificar si el saldo resultante es positivo
        BALANCE = new Amount(finalBalance);
        return finalBalance >= 0;

    }

    @Override
    public String toString() {
        return BALANCE.getValue() + " euros";
    }

}
