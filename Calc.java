import java.util.Scanner;

public class Calc {
    public static void main(String[] args) {


        double num1,num2,result;
        char operator;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        num1 = scanner.nextDouble();

        System.out.println("Enter the operator(+,-,*,/):");
        operator = scanner.next().charAt(0);

        System.out.println("Enter the second number: ");
        num2 = scanner.nextDouble();


        switch (operator){
            case '+':
                result = num1 + num2;
                System.out.println(num1 + "+"+ num2 + "= "+ result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println(num1 + "-"+ num2+ "="+ result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println(num1+"*"+ num2 + "=" + result);
                break;

            case '/':
                if (num2 !=0){
                    result = num1/num2;
                    System.out.println(num1 + "/" + num2 + "="+ result);
                } else {
                    System.out.println("Divisible by zero is not allowed. ");
                }
                break;
            default:
                System.out.println("error! Invalid operator .please use + , -,*, or /.");
        }
        scanner.close();
    }

}
