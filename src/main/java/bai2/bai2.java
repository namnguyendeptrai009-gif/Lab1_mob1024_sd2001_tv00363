package bai2;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Admin
 */
public class bai2 {

    public static void main(String[] args) {
        ArrayList<nhanvien> listnv = new ArrayList<>();
        listnv.add(new ftem("NV01", "Nguyễn Văn A", 10000000, 2000000, 500000));
        listnv.add(new ftem("NV02", "Trần Thị B", 12000000, 1000000, 200000));
        listnv.add(new pem(160, 50000, "NV03", "Lê Văn C", 0));
        listnv.add(new pem(100, 45000, "NV04", "Phạm Thị D", 0));
        listnv.add(new ftem("NV05", "Hoàng Văn E", 15000000, 500000, 1000000));
        System.out.println("--- DANH SÁCH---");
        for (nhanvien nv : listnv) {
            System.out.println(nv.toString() + " thu nhập: " + nv.income());
        }
        listnv.sort((nv1, nv2) -> Double.compare(nv2.income(), nv1.income()));
        System.out.println("\n--- NHÂN VIÊN CÓ THU NHẬP CAO NHẤT ---");
        System.out.println(listnv.get(0).getName() + " maxincome: " + listnv.get(0).income());
    }
}
