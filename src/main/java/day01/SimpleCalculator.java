package day01;

public class SimpleCalculator {
    public static void main (String[] args){
        double firstNumber = 568;
        double secondNumber = 889;

        double addition = firstNumber + secondNumber;
        double subtraction = secondNumber - firstNumber;
        double multiplication = firstNumber * secondNumber;
        double division = secondNumber / firstNumber;


        System.out.println(firstNumber+" + "+secondNumber+" = "+addition);
        System.out.println(firstNumber+" - "+secondNumber+" = "+subtraction);
        System.out.println(firstNumber+" x "+secondNumber+" = "+multiplication);
        System.out.println(firstNumber+" / "+secondNumber+" = "+division);

    }
}
