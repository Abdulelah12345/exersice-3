import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =========================================================
        // 1. Write a program that prints the numbers from 1 to 100 such that:
        //   - If the number is a multiple of 3, print "Fizz" instead of that number.
        //   - If the number is a multiple of 5, print "Buzz" instead of that number.
        //   - If the number is a multiple of both 3 and 5, print "FizzBuzz" instead of that number.
        // =========================================================

        for (int i = 1; i <= 100; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FIZZ BUZZ");
            } else if (i % 5 == 0) {
                System.out.println("BUZZ");
            } else if (i % 3 == 0) {
                System.out.println("FIZZ");
            } else {
                System.out.println(i);
            }
        }


        // =========================================================
        //2. Write a Java program to reverse a string.
        // =========================================================

        sc.nextLine();

        System.out.println("\nEnter a sentence:");
        String input = sc.nextLine();

        System.out.println("Reversed sentence:");

        for (int i = input.length() - 1; i >= 0; i--) {
            System.out.print(input.charAt(i));
        }

        System.out.println();


        // =========================================================
        // 3. Write a program to find the factorial value of any number entered through the keyboard.
        // =========================================================

        System.out.println("\nEnter a value to get the factorial:");
        int num = sc.nextInt();

        int factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }

        System.out.println("Factorial = " + factorial);


        // =========================================================
        // 4. Two numbers are entered through the keyboard. Write a program to find the
        //   value of one number raised to the power of another.
        // =========================================================

        System.out.println("\nEnter the number:");
        int number1 = sc.nextInt();

        System.out.println("Enter the power:");
        int number2 = sc.nextInt();

        int result = 1;

        for (int j = 0; j < number2; j++) {
            result = result * number1;
        }

        System.out.println(number1 + "^" + number2 + " = " + result);


        // =========================================================
        // 5. Write a program that reads a set of integers, and then prints the sum of
        //   the even and odd integers.
        // =========================================================

        int list = 1;
        int even = 0;
        int odd = 0;

        System.out.println("\nEnter numbers.");
        System.out.println("Enter 0 if you want to exit.");

        while (true) {

            list = sc.nextInt();

            if (list == 0) {
                break;
            }

            if (list % 2 == 0) {
                even = even + list;
            } else {
                odd = odd + list;
            }
        }

        System.out.println("Even sum: " + even);
        System.out.println("Odd sum: " + odd);


        // =========================================================
        // 6. Write a program that prompts the user to input a positive integer.
        //   It should then output a message indicating whether the number is a
        //   prime number.
        // =========================================================

        System.out.println("\nEnter a number to check if it is prime:");
        int positive = sc.nextInt();

        boolean isPrime = true;

        if (positive < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i < positive; i++) {

                if (positive % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("It is a prime number.");
        } else {
            System.out.println("It is not a prime number.");
        }


        // =========================================================
        // 7. Use a for loop to print headings for four weeks (Weeks 1 - 4).
        //   Then use another for loop to print the days (Days 1 - 7) for each week.
        // =========================================================

        System.out.println("\nWeeks and Days:");

        for (int w = 1; w <= 4; w++) {

            System.out.println("Week: " + w);

            for (int d = 1; d <= 7; d++) {
                System.out.println("Day: " + d);
            }
        }


        // =========================================================
        // 8. Write a program that checks if the word is a palindrome or not.
        // =========================================================

        sc.nextLine();

        System.out.println("\nEnter a word:");
        String palin = sc.nextLine();

        int left = 0;
        int right = palin.length() - 1;

        boolean isPalindrome = true;

        while (left < right) {

            if (palin.charAt(left) != palin.charAt(right)) {
                isPalindrome = false;
                break;
            }

            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("It is not a palindrome.");
        }


        sc.close();
    }
}