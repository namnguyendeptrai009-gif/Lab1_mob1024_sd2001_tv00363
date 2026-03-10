/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

/**
 *
 * @author Admin
 */
public class ftem extends nhanvien{
    private double bonus;
    private double penalty;

    public ftem() {
    }

    public ftem(double bonus, double penalty) {
        this.bonus = bonus;
        this.penalty = penalty;
    }

    public ftem(String id, String name, double bonus, double penalty,  double basicsalary) {
        super(id, name, basicsalary);
        this.bonus = bonus;
        this.penalty = penalty;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if(bonus < 0) throw new IllegalArgumentException("không được bé hơn 0");
        this.bonus = bonus;
    }

    public double getPenalty() {
        return penalty;
    }

    public void setPenalty(double penalty) {
        if(penalty < 0) throw new IllegalArgumentException("không được bé hơn 0");
        this.penalty = penalty;
    }
    @Override
    public double income(){
        return getBasicsalary() + bonus - penalty;
    }
}
