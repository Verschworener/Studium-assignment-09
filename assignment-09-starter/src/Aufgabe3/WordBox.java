package Aufgabe3;

import de.ur.mi.oop.colors.Color;
import de.ur.mi.oop.colors.Colors;
import de.ur.mi.oop.graphics.Label;
import de.ur.mi.oop.graphics.Rectangle;

import static Aufgabe3.WordleApp.CANVAS_HEIGHT;
import static Aufgabe3.WordleBoard.BORDER_WIDTH;

public class WordBox {

    public static final int BOX_SIZE = CANVAS_HEIGHT / 6 - BORDER_WIDTH*7/6;

    private Color color;
    private int x;
    private int y;
    private Rectangle box;
    private Label label;

    public WordBox(int x, int y, Color color) {
        this.color = color;
        this.x = x;
        this.y = y;
        box = new Rectangle(x, y, BOX_SIZE, BOX_SIZE, color);
        label = new Label(x, y, " ", Colors.WHITE);
    }

    public void setColor(Color color) {
        this.color = color;
        box = new Rectangle(x, y, BOX_SIZE, BOX_SIZE, color);
    }

    public Color getColor() {
        return color;
    }

    public void draw() {
        this.box.draw();
        if (!label.getText().equals(" ")) {
            label.draw();
        }
    }

    public void addLetter(String letter) {
        label = new Label(0.05f * BOX_SIZE + x, y + 0.85f * BOX_SIZE, letter, Colors.WHITE);
        label.setFont("Courier New");
        label.setFontSize(BOX_SIZE);
    }
}
