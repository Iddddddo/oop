package src;

import javax.swing.*;
import java.awt.*;

public class Rectangle extends JPanel {
    private Point topLeft;
    private int width, height;
    private Color color;

    public Rectangle(int x, int y, int w, int h, Color c) {
        setLayout(null);
        setOpaque(false);
        
        this.topLeft = new Point(x, y);
        this.width = w;
        this.height = h;
        this.color = c;
        
        System.out.println("Создан объект Rectangle: верхний левый угол " + topLeft + 
                          ", ширина=" + width + ", высота=" + height);
        this.repaint();
    }

    public Rectangle(int x, int y, int w, int h) {
        this(x, y, w, h, Color.BLACK);
    }

    public void MoveTo(int dx, int dy) {
        topLeft.move(dx, dy);
        this.repaint();
    }

    public void chSize(int dw, int dh) {
        this.width += dw;
        this.height += dh;
        this.repaint();
    }
    
    // Get-методы
    public Point getTopLeft() { return topLeft; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Color getColor() { return color; }
    
    // Set-методы
    public void setTopLeft(Point topLeft) { this.topLeft = topLeft; }
    public void setWidth(int width) { this.width = width; }
    public void setHeight(int height) { this.height = height; }
    public void setColor(Color color) { this.color = color; }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.drawRect((int)topLeft.getX(), (int)topLeft.getY(), width, height);
        System.out.println("Отрисован прямоугольник: верхний левый угол " + topLeft + 
                          ", ширина=" + width + ", высота=" + height);
    }
}