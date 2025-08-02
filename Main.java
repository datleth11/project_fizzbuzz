import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer: ");
        int number = sc.nextInt();

        if (number % 5 == 0 && number % 3 == 0) {
            System.out.println("FizzBuzz");
        }else if (number % 5 ==0 && number % 3 !=0) {
            System.out.println("Buzz");
        }else if (number % 3 ==0 && number % 5 !=0) {
            System.out.println("Fizz");
        }else System.out.println("This number neither divides by 3 nor 5");
    }
}