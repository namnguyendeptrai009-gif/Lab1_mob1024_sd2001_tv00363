/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lab1_sd2001_tv00363;

/**
 *
 * @author Admin
 */
public class product {

    private String id;
    private String name;
    private double baseprice;

    public product() {
    }

    public product(String id, String name, double baseprice) {
        this.id = id;
        this.name = name;
        this.baseprice = baseprice;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("sai rồi");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseprice() {
        return baseprice;
    }

    public void setBaseprice(double baseprice) {
        if(baseprice <0){
            throw new IllegalArgumentException("giá gốc phải lớn hơn 0");
        }
        this.baseprice = baseprice;
    }

    public double finalprice() {
        return baseprice;
    }

    @Override
    public String toString() {
        return String.format("id: %s, name: %s, baseprice: %f", id, name, baseprice);
    }

}
