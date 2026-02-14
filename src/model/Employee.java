package model;

import main.Logable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author steph
 */
public class Employee extends Person implements Logable {

    private final int EMPLOYEE_ID = 123;
    private final String PASSWORD = "test";

    public Employee(String name) {
        super(name);
    }

    public int getEMPLOYEE_ID() {
        return EMPLOYEE_ID;
    }

    public String getPASSWORD() {
        return PASSWORD;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    public boolean login(String nombre, int user, String password) {
        if (user == 123 && "test".equals(password)) {
            return true;
        } else {
            return false;
        }
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean login(int user, String password) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
