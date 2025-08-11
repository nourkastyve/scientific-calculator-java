import java.math.BigDecimal;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScientificCalculator calculator = new ScientificCalculator();
        System.out.println("Welcome to the scientifique calculator !");

        while (true){
            //list of operators
            System.out.println("\nChoisissez une opération :");
            System.out.println("1. Addition (+)");
            System.out.println("2. Subtraction (-)");
            System.out.println("3. Multiplication (*)");
            System.out.println("4. Division (/)");
            System.out.println("5. Sqrt (√)");
            System.out.println("6. square (x²)");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            if(choice == 7){
                System.out.println("Au revoir!");
                break;
            }
            // Creating num1, num2
            BigDecimal num1, num2;

            switch (choice){
                case 1:
                    System.out.println("Adding two numbers together.");
                    System.out.println("Enter the first Number.");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("Enter the second Number.");
                    num2 = scanner.nextBigDecimal();
                    System.out.println("the solution is : "+ calculator.add(num1,num2));
                    break;
                case 2:
                    System.out.println("Substracting two numbers together.");
                    System.out.println("Enter the first Number");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("Enter the second number.");
                    num2 = scanner.nextBigDecimal();
                    System.out.println("The solution of this operation is:" +calculator.substract(num1,num2));
                case 3:
                    System.out.println("Multiplication of two numbers");
                    System.out.println("Enter the first Number");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("Enter the second number.");
                    num2 = scanner.nextBigDecimal();
                    System.out.println("The solution to this operation is:" +calculator.multiplication(num1,num2));
                case 4:
                    System.out.println("division of two numbers");
                    System.out.println("Enter the first Number");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("Divided by, Enter the second number.");
                    num2 = scanner.nextBigDecimal();
                    if (num2.compareTo(BigDecimal.ZERO) == 0){
                        System.out.println("Number not divisible by zero.");
                    }else{
                        System.out.println("The solution of this operation is:" +calculator.division(num1,num2));
                    }
                case 5:
                    System.out.println("Sqrt of a nmber.");
                    System.out.println("Enter the first Number");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("The solution to this operation is:" +calculator.sqrt(num1));
                case 6:
                    System.out.println("Sqare of a nmber.");
                    System.out.println("Enter the first Number");
                    num1 = scanner.nextBigDecimal();
                    System.out.println("The solution to this operation is:" +calculator.square(num1));
                default:
                    System.out.println("Choice invalid, please try again.");
            }
        }
        scanner.close();
    }

}