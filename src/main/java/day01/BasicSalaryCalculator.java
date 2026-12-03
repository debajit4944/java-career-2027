package day01;

public class BasicSalaryCalculator {
    public static void main (String[] args){
        double salary = 25000;
        double allowances = 8000;
        double grossSalary = salary+allowances;

        System.out.println("Salary : ₹" + salary);
        System.out.println("Allowance : ₹" + allowances);
        System.out.println("Gross Salary : ₹" + grossSalary);
    }

}
