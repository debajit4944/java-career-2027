package day01;

public class LargestOfThree {
    public static void main(String[] args){
        int firstNumber = 5268;
        int secondNumber = 5968;
        int thirdNumber = 12589;
        System.out.println("First Number : "+ firstNumber);
        System.out.println("Second Number : "+ secondNumber);
        System.out.println("Third Number : "+ thirdNumber);

        if(firstNumber != secondNumber && secondNumber != thirdNumber){
            if(firstNumber > secondNumber && firstNumber > thirdNumber){
                System.out.println(firstNumber+" is the Largest");
            } else if (secondNumber > firstNumber && secondNumber > thirdNumber) {
                System.out.println(secondNumber+" is the Largest");
            } else{
                System.out.println(thirdNumber+" is the Largest");
            }
        }
        else{
            System.out.println("Duplicate numbers detected");
        }

    }
}
