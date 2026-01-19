package Aufgabe3;

import de.ur.mi.oop.app.GraphicsApp;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.events.GraphicsAppKeyEvent;
import de.ur.mi.oop.events.KeyPressedEvent;
import de.ur.mi.oop.launcher.GraphicsAppLauncher;


public class WordleApp extends GraphicsApp {

    private static final int FRAMERATE = 60;
    public static final int CANVAS_WIDTH = 500;
    public static final int CANVAS_HEIGHT = 600;
    private static final String SOLUTION = "flown";

    private static char [][] letters;
    private boolean gameFinished = false;
    private static WordleBoard board;
    private static int x;
    private static int y;
    private static int currentLine;
    private static int currentRow;

    public WordleApp() {
        x = 5;
        y = 6;
        letters = new char[x][y];
        currentLine = 0;
        currentRow = 0;
    }

    public static void main(String[] args) {
        GraphicsAppLauncher.launch();
        board = new WordleBoard();
    }

    /*
    * Die initialize-Methode wird einmal zu Beginn des Programms aufgerufen.
    * */
    @Override
    public void initialize() {
        setFrameRate(FRAMERATE);
        setCanvasSize(CANVAS_WIDTH, CANVAS_HEIGHT);
    }

    /*
    * Die draw-Methode wird immer wieder aufgerufen, solange das Programm läuft.
    */
    @Override
    public void draw() {
        drawBackground(Colors.BLUE);
        board.draw();
    }

    /**
     * Solange das Spiel noch nicht beendet ist, wird bei Tastendruck überprüft:
     * - ob ein neues Wort eingeloggt wurde (Enter)
     * - ob der letzte Buchstabe gelöscht wurde (Backspace)
     * - ob ein neuer Buchstabe eingegeben wurde
     * @param event KeyPressedEvent (enthält Information, welche Taste gedrückt wurde)
     */
    @Override
    public void onKeyPressed(KeyPressedEvent event) {
        if (!gameFinished) {
            if (event.getKeyCode() == GraphicsAppKeyEvent.VK_ENTER) {
                for (int i = 0; i < x; i++) {
                    for (int j = 0; j < x; j++) {
                        if (letters[i][currentLine] == SOLUTION.charAt(j)) {
                            if (i == j) {
                                board.setColor(i, currentLine, Colors.GREEN);
                            }
                            else {
                                board.setColor(i, currentLine, Colors.ORANGE);
                            }
                        }
                    }
                }
                int sum = 0;
                for (int i = 0; i < x; i++) {
                    if (board.getColor(i, currentLine) == Colors.GREEN) {
                        sum++;
                    }
                }
                if (sum == 5) {
                    gameFinished = true;
                    System.out.println("Du hast das Wort erraten, Glückwunsch!");
                    return;
                }
                if (currentLine >= y-1) {
                    gameFinished = true;
                    System.out.println("Du hast das Wort nicht erraten, es war " + SOLUTION + ".");
                    return;
                }
                currentLine++;
                currentRow = 0;
                for (int i = 0; i < x; i++) {
                    board.setColor(i, currentLine, Colors.GREY);
                }
            } else if (event.getKeyCode() == GraphicsAppKeyEvent.VK_BACK_SPACE) {
                if (currentRow > 0) {
                    currentRow--;
                    letters[currentRow][currentLine] = ' ';
                    board.addLetter(currentRow, currentLine, Character.toString(letters[currentRow][currentLine]));
                }
            } else if (event.getKeyChar() >= 'a' && event.getKeyChar() <= 'z'){
                if (currentRow < 5) {
                    letters[currentRow][currentLine] = event.getKeyChar();
                    board.addLetter(currentRow, currentLine, Character.toString(letters[currentRow][currentLine]).toUpperCase());
                    currentRow++;
                }
            }
        }
    }
}
