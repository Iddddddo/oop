package src;

import javax.swing.*;
import java.awt.*;

public class Triangle extends JPanel {
    private Point point1, point2, point3;
    private Color color;

    public Triangle(int x1, int y1, int x2, int y2, int x3, int y3, Color c) {
        setLayout(null);
        setOpaque(false);
        
        this.point1 = new Point(x1, y1);
        this.point2 = new Point(x2, y2);
        this.point3 = new Point(x3, y3);
        this.color = c;
        
        System.out.println("Создан объект Triangle: точки " + point1 + ", " + point2 + ", " + point3);
    }

    public Triangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        this(x1, y1, x2, y2, x3, y3, Color.BLACK);
    }

    public void MoveTo(int dx, int dy) {
        point1.move(dx, dy);
        point2.move(dx, dy);
        point3.move(dx, dy);
    }

    public void chSize(int dx, int dy) {
        // Изменяем размер путем модификации координат точек
        point2.setX((int)point2.getX() + dx);
        point3.setY((int)point3.getY() + dy);
    }
    
    // Get-методы
    public Point getPoint1() { return point1; }
    public Point getPoint2() { return point2; }
    public Point getPoint3() { return point3; }
    public Color getColor() { return color; }
    
    // Set-методы
    public void setPoint1(Point point1) { this.point1 = point1; }
    public void setPoint2(Point point2) { this.point2 = point2; }
    public void setPoint3(Point point3) { this.point3 = point3; }
    public void setColor(Color color) { this.color = color; }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.drawPolygon(new int[] {(int)point1.getX(), (int)point2.getX(), (int)point3.getX()}, 
                     new int[] {(int)point1.getY(), (int)point2.getY(), (int)point3.getY()}, 3);
        System.out.println("Отрисован треугольник: точки " + point1 + ", " + point2 + ", " + point3);
    }
}