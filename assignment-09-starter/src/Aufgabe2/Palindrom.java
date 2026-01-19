package Aufgabe2;

import java.util.Scanner;

public class Palindrom{

    private static boolean running = true;

    public static void main(String[] args) {
        System.out.println("Beenden Sie das Programm mithilfe von 'exit'");
        mainLoop();
    }

    public static void mainLoop() {
        while (running) {
            System.out.println("Geben Sie Ihren Text ein: ");
            Scanner input = new Scanner(System.in);
            String text = input.nextLine();
            text = text.toLowerCase();
            if (text.equals("exit")) {
                running = false;
                System.out.println("Programm beendet");
            }
            else if (isPalindrome(text)) {
                System.out.println("Der Text ist ein Palindrom");
            }
            else {
                System.out.println("Der Text ist kein Palindrom");
            }
        }
    }

    public static boolean isPalindrome(String s) {
        for (int i = 0; i < s.length()/2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }
}
