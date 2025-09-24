// Задача 17 Создать класс Employee с полем salary и класс Manager, наследующий Employee, с полем bonus.

public class Employee {
   private double salary;
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
}

class Manager extends Employee{
   private double bonus;
    public double getBonus() {
        return bonus;
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}