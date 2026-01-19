package Aufgabe3;

import de.ur.mi.oop.colors.Color;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.graphics.Rectangle;

import static Aufgabe3.WordBox.BOX_SIZE;
import static Aufgabe3.WordleApp.CANVAS_HEIGHT;


public class WordleBoard {

    // da vertikal sieben Borderlinien vorhanden sind:
    public static final int BORDER_WIDTH = CANVAS_HEIGHT / 10 / 7;

    private WordBox [][] board;
    private int x;
    private int y;

    public WordleBoard() {
        x = 5;
        y = 6;
        board = new WordBox[x][y];
        for (int yy = 0; yy < y; yy++) {
            for (int xx = 0; xx < x; xx++) {
                int posX = BORDER_WIDTH + (BOX_SIZE + BORDER_WIDTH) * xx;
                int posY = BORDER_WIDTH + (BOX_SIZE + BORDER_WIDTH) * yy;
                if (yy == 0) {
                    board[xx][yy] = new WordBox(posX, posY, Colors.GREY);
                }
                else {
                    board[xx][yy] = new WordBox(posX, posY, Colors.BLACK);
                }
            }
        }
    }

    public void draw() {
        for (int yy = 0; yy < y; yy++) {
            for (int xx = 0; xx < x; xx++) {
                board [xx][yy].draw();
            }
        }
    }

    public void setColor(int x, int y, Color color) {
        board [x][y].setColor(color);
    }

    public Color getColor(int x, int y) {
        return board [x][y].getColor();
    }

    public void addLetter(int x, int y, String letter) {
        board [x][y].addLetter(letter);
    }
}

