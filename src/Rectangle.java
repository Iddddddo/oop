package src;

import javax.swing.*;
import java.awt.*;

public class Rectangle extends JPanel {
    private int x, y, w, h;
    private Color color;

    public Rectangle (int c1, int c2, int c3, int c4, Color c) {
        setLayout(null);
        setOpaque(false);
        x = c1;
        y = c2;
        w = c3;
        h = c4;
        color = c;
        this.repaint();
    }

    public Rectangle (int c1, int c2, int c3, int c4) {
        setLayout(null);
        setOpaque(false);
        x = c1;
        y = c2;
        w = c3;
        h = c4;
        color= Color.BLACK;
        this.repaint();
    }

    public void MoveTo(int c1, int c2) {
        x += c1;
        y += c2;
        this.repaint();
    }

    public void chSize(int c1, int c2) {
        w += c1;
        h += c2;
        this.repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.drawRect(x, y, w, h);
        System.out.println("Rectangle {x:y:w:h} - {" + x + ":" + y + ":" + w + ":" + h + "}");
    }
}
