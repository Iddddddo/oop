package src;

import javax.swing.*;
import java.awt.*;

public class Circle extends JPanel {
    private Point center;
    private int radius;
    private Color color;
    
    public Circle(int x, int y, int r, Color c) {
        setLayout(null);
        setOpaque(false);
        
        // Проверка и корректировка радиуса
        if (r < 0) r = 10; // минимальный радиус
        if (x - r < 0) x = r;
        if (y - r < 0) y = r;
        
        this.center = new Point(x, y);
        this.radius = r;
        this.color = c;
        
        System.out.println("Создан объект Circle: центр " + center + ", радиус=" + radius);
    }

    public Circle(int x, int y, int r) {
        this(x, y, r, Color.BLUE);
    }

    public void MoveTo(int dx, int dy) {
        // Используем метод move класса Point вместо прямой модификации координат
        center.move(dx, dy);
        repaint();
    }

    public void ChRad(int dr) {
        this.radius = dr;
        repaint();
    }
    
    // Get-методы для доступа к свойствам
    public Point getCenter() { return center; }
    public int getRadius() { return radius; }
    public Color getColor() { return color; }
    
    // Set-методы
    public void setCenter(Point center) { this.center = center; }
    public void setRadius(int radius) { this.radius = radius; }
    public void setColor(Color color) { this.color = color; }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        // Используем Get-методы для получения координат
        int x = (int)center.getX() - radius/2;
        int y = (int)center.getY() - radius/2;
        g.drawOval(x, y, radius, radius);
        System.out.println("Отрисована окружность: центр " + center + ", радиус=" + radius);
    }
}