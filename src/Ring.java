package src;

import javax.swing.*;
import java.awt.*;

public class Ring extends JPanel {
    private Circle outerCircle;
    private Circle innerCircle;
    private Color color;
    
    public Ring(int x, int y, int outerRadius, int innerRadius, Color c) {
        setLayout(null);
        setOpaque(false);
        
        // Создаем внешнюю и внутреннюю окружности
        this.outerCircle = new Circle(x, y, outerRadius, c);
        this.innerCircle = new Circle(x, y, innerRadius, c);
        this.color = c;
        
        System.out.println("Создан объект Ring: центр (" + x + ", " + y + 
                          "), внешний радиус=" + outerRadius + 
                          ", внутренний радиус=" + innerRadius);
    }
    
    public Ring(int x, int y, int outerRadius, int innerRadius) {
        this(x, y, outerRadius, innerRadius, Color.BLACK);
    }
    
    public void MoveTo(int dx, int dy) {
        // Перемещаем обе окружности
        outerCircle.MoveTo(dx, dy);
        innerCircle.MoveTo(dx, dy);
        repaint();
    }
    
    public void changeRadii(int dOuter, int dInner) {
        outerCircle.ChRad(outerCircle.getRadius() + dOuter);
        innerCircle.ChRad(innerCircle.getRadius() + dInner);
        repaint();
    }
    
    // Get-методы
    public Circle getOuterCircle() { return outerCircle; }
    public Circle getInnerCircle() { return innerCircle; }
    public Point getCenter() { return outerCircle.getCenter(); }
    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Рисуем внешнюю окружность
        Point center = outerCircle.getCenter();
        int outerRadius = outerCircle.getRadius();
        g.setColor(color);
        g.drawOval((int)center.getX() - outerRadius/2, (int)center.getY() - outerRadius/2, 
                  outerRadius, outerRadius);
        
        // Рисуем внутреннюю окружность
        int innerRadius = innerCircle.getRadius();
        g.drawOval((int)center.getX() - innerRadius/2, (int)center.getY() - innerRadius/2, 
                  innerRadius, innerRadius);
        
        System.out.println("Отрисовано кольцо: центр " + center + 
                          ", внешний радиус=" + outerRadius + 
                          ", внутренний радиус=" + innerRadius);
    }
}