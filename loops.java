package wisdom_sprouts;
public class loops {
    public static void main(String[] args) {

        // 1. Even or Odd
        int num = 7;

        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // 2. Table using for loop
        int table = 5;

        for (int i = 1; i <= 10; i++) {
            System.out.println(table + " x " + i + " = " + (table * i));
        }

        // 3. Sum using while loop
        int i = 1;
        int sum = 0;

        while (i <= 100) {
            sum += i;
            i++;
        }

        System.out.println("Sum = " + sum);

        // 4. Grade System
        int marks = 85;

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 40) {
            System.out.println("Grade D");
        } else {
            System.out.println("Fail");
        }

        // 5. Greeting Method
        greet(10);

        // 6. Calculator using switch
        int a = 20;
        int b = 5;
        char operator = '+';

        switch (operator) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println((double) a / b);
                }
                break;
            default:
                System.out.println("Invalid operator");
        }

        // 7. Table using while loop
        int number = 3;
        int j = 1;

        while (j <= 10) {
            System.out.println(number + " x " + j + " = " + (number * j));
            j++;
        }
    }

    // Greeting Method
    public static void greet(int hour) {
        if (hour < 12) {
            System.out.println("Good Morning");
        } else if (hour < 17) {
            System.out.println("Good Afternoon");
        } else {
            System.out.println("Good Evening");
        }
    }
}