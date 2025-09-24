package src;

import javax.swing.*;
import java.awt.*;

public class Circle extends JPanel {
    private int x, y, r = 0;
    private Color color;
    
    public Circle (int x, int y, int r, Color c) {
        setLayout(null);
        setOpaque(false);

        this.x = x;
        this.y = y;
        this.r = r;
        color = c;   
    }

    public Circle (int x, int y, int r) {
        setLayout(null);
        setOpaque(false);

        this.x = x;
        this.y = y;
        this.r = r;
        color = Color.BLACK;   
    }

    public void MoveTo (int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void ChRad (int dr) {
        this.r = dr;
    }

    protected void paintComponent (Graphics g) {
        super.paintComponents(g);
        g.setColor(color);
        g.drawOval(x-r, y-r, r, r);
        System.out.println("Circle x:y = {" + x + ":" + y + "}");
    }
}
