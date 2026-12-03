package day01;
import java.time.LocalDate;

public class PersonalIntro {
    public static void main (String[] args){
        String Name = "Debajit";
        int age = 34;
        String Designation = "Web Developer";
        LocalDate myDate = LocalDate.of(2027, 02, 28);

        // Printing the Name
        System.out.println("My name is " + Name);
        // Printing the Age
        System.out.println("I am " + age + " years old");
        // Printing the targeted Designation
        System.out.println("I want to become a " + Designation);
        // Printing directly without DateTimeFormatter
        System.out.println("by " + myDate);
    }
}
