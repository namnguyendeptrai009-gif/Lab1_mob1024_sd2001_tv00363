/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lab1_sd2001_tv00363;

import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class Lab1_sd2001_tv00363 {

    public static void main(String[] args) {
        ArrayList<product> listp = new ArrayList<>();
        listp.add(new product("P01", "Bàn phím Aula F75", 1200000));
        listp.add(new product("P02", "Chuột Logitech", 500000));
        listp.add(new product("P03", "Lót chuột", 100000));
        listp.add(new imported("IP01", "iPhone 15", 0.1, 500000, 1000000));
        listp.add(new imported("IP02", "Laptop Gaming", 0.05, 300000, 500000));
        System.out.println("---DANH SÁCH---");
        for (product p : listp) {
            System.out.println(p.toString() + " " + "finalprice: " + p.finalprice());
        }
        listp.sort((p1, p2) -> Double.compare(p2.finalprice(), p1.finalprice()));
        System.out.println("---SẢN PHẨM GIÁ CAO NHẤT NẰM Ở TRÊN CÙNG");
        System.out.println("sản phẩm giá cao nhất: " + listp.get(0).toString() + " giá sản phẩm là: " + listp.get(0).finalprice());
    }
}
