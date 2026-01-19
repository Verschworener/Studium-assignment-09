package Aufgabe1;


import java.util.Scanner;

public class LettersOfTheAlphabet{

    public static void main(String[] args) {
        mainLoop();
    }

    /**
     * This while-loop will run forever:
     * Wait for user input -> process input -> display output -> repeat
     */
    private static void mainLoop() {
        while (true) {
            System.out.println("Geben Sie Ihren Text ein: ");
            Scanner input = new Scanner(System.in);
            String text = input.nextLine();
            System.out.println("Der Text enthält " + numberOfLetters(text) + "/26 Buchstaben des Alphabets");;
        }
    }

    static int numberOfLetters(String text) {
        boolean[] letters = new boolean[26];
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i)-'a' >= 0 && text.charAt(i)-'a' <= 26) {
                letters[text.charAt(i) - 'a'] = true;
            }
            else if (text.charAt(i)-'A' >= 0 && text.charAt(i)-'A' <= 26){
                letters[text.charAt(i) - 'A'] = true;
            }
        }
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (letters[i]) {
                count++;
            }
        }
        return count;
    }
}
