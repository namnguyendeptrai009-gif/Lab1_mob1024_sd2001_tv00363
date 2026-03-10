/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author Admin
 */
public class pem extends nhanvien{
    private double workingHours;
    private double hourlyRate;

    public pem() {
    }

    public pem(double workingHours, double hourlyRate) {
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public pem(double workingHours, double hourlyRate, String id, String name, double basicsalary) {
        super(id, name, basicsalary);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public double getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(double workingHours) {
        if(workingHours < 0) throw new IllegalArgumentException("Giờ làm không được bé hơn 0");
        this.workingHours = workingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if(hourlyRate < 0) throw new IllegalArgumentException("Lương giờ không được bé hơn 0");
        this.hourlyRate = hourlyRate;
    }
    
    @Override
    public double income(){
        return workingHours * hourlyRate;
    }
}
