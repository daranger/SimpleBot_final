package uz.aut.hyperskill;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String botName = "Simple Bot";
        int botBirthYear = 2026;
        Scanner scanner = new Scanner(System.in);
        String greeting = String.format("""
                Hello! My name is %s.
                I was created in %d.
                Please, remind me your name.""", botName, botBirthYear);
        System.out.println(greeting);
        String guestName = scanner.nextLine();
        System.out.printf("""
                What a great name you have, %s!
                Let me guess your age.
                Enter remainders of dividing your age by 3, 5 and 7.
                """, guestName);
        int remainder3 = scanner.nextInt();
        int remainder5 = scanner.nextInt();
        int remainder7 = scanner.nextInt();
        int age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;
        System.out.printf("Your age is %d; that's a good time to start programming!\n", age);
        System.out.println("Now I will prove to you that I can count to any number you want.");
        int number = scanner.nextInt();
        for (int i = 0; i <= number; i++) {
            System.out.println(i + "!");
        }
        System.out.printf("""
                Completed, have a nice day!
                Let's test your programming knowledge.
                Why do we use methods?
                1. To repeat a statement multiple times.
                2. To decompose a program into several small subroutines.
                3. To determine the execution time of a program.
                4. To interrupt the execution of a program.""");
        int choose = scanner.nextInt();
        while (choose != 2) {
            System.out.println("Please, try again.");
            choose = scanner.nextInt();
        }
        System.out.println("Congratulations, have a nice day!");
    }
}
