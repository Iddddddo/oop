package src;

import javax.swing.*;
import java.awt.*;

public class House extends JPanel {
    private Rectangle base;
    private Triangle roof;
    private Rectangle door;
    private Rectangle window;
    
    public House(int x, int y, int width, int height, Color color) {
        setLayout(null);
        setOpaque(false);
        
        // Основание дома
        this.base = new Rectangle(x, y + height/2, width, height/2);
        
        // Крыша
        this.roof = new Triangle(x, y + height/2, x + width/2, y, x + width, y + height/2);
        
        // Дверь
        int doorWidth = width/5;
        int doorHeight = height/3;
        this.door = new Rectangle(x + width/2 - doorWidth/2, 
                                 y + height - doorHeight, 
                                 doorWidth, doorHeight);
        
        // Окно
        int windowSize = width/4;
        this.window = new Rectangle(x + width/4, 
                                   y + height/2 + height/8, 
                                   windowSize, windowSize);
        
        System.out.println("Создан объект House: позиция (" + x + ", " + y + 
                          "), размер " + width + "x" + height);
    }
    
    public void MoveTo(int dx, int dy) {
        base.MoveTo(dx, dy);
        roof.MoveTo(dx, dy);
        door.MoveTo(dx, dy);
        window.MoveTo(dx, dy);
        repaint();
    }
    
    public void changeSize(int dw, int dh) {
        // Здесь можно реализовать сложную логику изменения размеров
        base.chSize(dw, dh);
        roof.chSize(dw, dh/2);
        repaint();
    }
    
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Рисуем основание
        base.paintComponent(g);
        
        // Рисуем крышу
        roof.paintComponent(g);
        
        // Рисуем дверь
        door.paintComponent(g);
        
        // Рисуем окно
        window.paintComponent(g);
        
        System.out.println("Отрисован дом");
    }
}