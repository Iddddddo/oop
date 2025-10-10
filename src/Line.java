package src;

import javax.swing.*;
import java.awt.*;

public class Line extends JPanel {
    private Point start;
    private Point end;
    private Color color;

    public Line(int x1, int y1, int x2, int y2, Color c) {
        setLayout(null);
        setOpaque(false);
        
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
        this.color = c;
        
        System.out.println("Создан объект Line: начало " + start + ", конец " + end);
        this.repaint();
    }

    public Line(int x1, int y1, int x2, int y2) {
        this(x1, y1, x2, y2, Color.BLACK);
    }

    public void MoveTo(int dx, int dy) {
        // Перемещаем обе точки
        start.move(dx, dy);
        end.move(dx, dy);
        this.repaint();
    }

    public void Ch(int newX2, int newY2) {
        // Изменяем конечную точку
        end.setPosition(newX2, newY2);
        this.repaint();
    }

    public void Turn() {
        // Поворот относительно начальной точки
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        
        double newDx = dx * Math.cos(Math.toRadians(45)) - dy * Math.sin(Math.toRadians(45));
        double newDy = dx * Math.sin(Math.toRadians(45)) + dy * Math.cos(Math.toRadians(45));
        
        end.setPosition(start.getX() + (int)newDx, start.getY() + (int)newDy);
        this.repaint();
    }
    
    // Get-методы
    public Point getStart() { return start; }
    public Point getEnd() { return end; }
    public Color getColor() { return color; }
    
    // Set-методы
    public void setStart(Point start) { this.start = start; }
    public void setEnd(Point end) { this.end = end; }
    public void setColor(Color color) { this.color = color; }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.drawLine(start.getX(), start.getY(), end.getX(), end.getY());
        System.out.println("Отрисована линия: начало " + start + ", конец " + end);
    }
}