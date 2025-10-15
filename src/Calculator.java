import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) throws Exception {
       

        Scanner sc = new Scanner(System.in);
        System.out.println("=====Simple Calculator=====");
System.out.println("Enter first number : ");
        double num1 = sc.nextDouble();
        System.out.println("Enter Second number : ");
        double num2 = sc.nextDouble();

        System.out.println("Choose Operation +, -, *, /");
        String operator = sc.next();

        double result = 0;

        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
        case "-": 
        result = num1 - num2;
        break;
        case "*" :
        result = num1 * num2;
        break;
        case "/":
        if(num2 !=0){
result = num1/num2;
        }
        else{
             System.out.println("Error! Division by zero.");
             return;
        }
        break;
            default:
              System.out.println("Invalid operator!");
              return;
                

        }
           System.out.println("Result: " + result);
           
           sc.close();
    }
}
