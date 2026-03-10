package bai2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Admin
 */
public class nhanvien {

    private String id;
    private String name;
    private double basicsalary;

    public nhanvien() {
    }

    public nhanvien(String id, String name, double basicsalary) {
        this.id = id;
        this.name = name;
        this.basicsalary = basicsalary;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("id không được phép trống");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBasicsalary() {
        return basicsalary;
    }

    public void setBasicsalary(double basicsalary) {
        if (basicsalary < 0) {
            throw new IllegalArgumentException("Lương cơ bản không được bé hơn 0.");
        }
        this.basicsalary = basicsalary;
    }
    public double income(){
        return basicsalary;
    }
    @Override
    public String toString(){
        return String.format("id: %s, name: %s, salary: %f", id ,name, basicsalary);
    }
}
