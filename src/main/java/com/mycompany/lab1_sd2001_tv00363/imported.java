/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1_sd2001_tv00363;

/**
 *
 * @author Admin
 */
public class imported extends product{
    private double importtaxrate;
    private double shippingfee;

    public imported() {
    }

    public imported(double importtaxrate, double shippingfee) {
        this.importtaxrate = importtaxrate;
        this.shippingfee = shippingfee;
    }

    public imported(String id, String name, double importtaxrate, double shippingfee, double baseprice) {
        super(id, name, baseprice);
        this.importtaxrate = importtaxrate;
        this.shippingfee = shippingfee;
    }
    @Override
    public double finalprice(){
        return getBaseprice() + getBaseprice()*importtaxrate + shippingfee;
    }
}
