import java.util.Scanner;

public class Exercies_Methods {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("input the first number :");
        double number = input.nextDouble();
        System.out.println("input the Second number :");
        double number2 = input.nextDouble();
        System.out.println("input the third number :");
        double number3 = input.nextDouble();
        System.out.println("the smallest value is " + smallest(number, number2, number3));
        check();
        System.out.print("Input a password: ");
        String password = input.nextLine();
        if (validPassword(password))
            System.out.println("Password is valid");
        else
            System.out.println("Password is not valid");
    }

    public static double smallest(double number, double number2, double number3) {
        if (number < number2 && number < number3) {
            return number;
        } else if (number2 < number && number2 < number3) {
            return number2;
        } else return number3;
    }

    public static void check() {
        System.out.println("enter the number to check ");
        Scanner input = new Scanner(System.in);
        int number4 = input.nextInt();
        if (number4 > 0) {
            System.out.println("Positive");
        } else if (number4 < 0) {
            System.out.println("Negative");
        } else
            System.out.println("zore");
    }

    public static boolean validPassword(String password) {

        int digitCount = 0;

        if (password.length() < 8)
            return false;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (!Character.isLetterOrDigit(ch))
                return false;

            if (Character.isDigit(ch))
                digitCount++;
        }

        return digitCount >= 2;
    }
}


