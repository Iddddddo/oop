import javax.swing.*;
import java.awt.*;

import src.Circle;
import src.Line;
import src.Rectangle;
import src.Triangle;
import src.Ring;
import src.House;

public class Window {
    
    private JFrame f = new JFrame("lab 1");

    private JButton but0 = new JButton("back");

    private JButton but1 = new JButton("Line");
    private JButton but2 = new JButton("Circle");
    private JButton but3 = new JButton("Rectangle");
    private JButton but4 = new JButton("Triangle");
    private JButton but18 = new JButton("Ring");
    private JButton but19 = new JButton("House");

    private JButton but5 = new JButton("create");
    private JButton but6 = new JButton("move");
    private JButton but7 = new JButton("change");
    private JButton but8 = new JButton("delete");

    private JButton but9 = new JButton("one el");
    private JButton but10 = new JButton("massive(10 el)");

    private JButton but11 = new JButton("draw random");
    private JButton but12 = new JButton("draw");

    private JButton but13 = new JButton("move random");
    private JButton but14 = new JButton("move");

    private JButton but15 = new JButton("change random");
    private JButton but16 = new JButton("change");

    private JButton but17 = new JButton("confirm?");

    private JTextField X1 = new JTextField("0");
    private JTextField Y1 = new JTextField("0");
    private JTextField X2 = new JTextField("0");
    private JTextField Y2 = new JTextField("0");
    private JTextField RADIUS = new JTextField("0");

    private JLabel label1 = new JLabel("a");
    private JLabel label2 = new JLabel("b");
    private JLabel label3 = new JLabel("center");
    private JLabel label4 = new JLabel("radius");
    private JLabel label5 = new JLabel("h");

    private int ch1, ch2, ch3, ch4, ch5 = 0; // Для случайных координат
    private int x1, x2, y1, y2, r = 0; // Для ввода координат
    private int dx, dy, dr = 0; // Для ввода случайных значений в change и move

    private int site = 0; // Кодировка в схеме
    private int m, d, obj = 0;

    private JPanel cP = centerPanel();
    private JPanel bP = buttonPanel();

    private JPanel line = null;
    private Line [] lines = null;
    private JPanel circle = null;
    private Circle [] circles = null;
    private JPanel rectangle = null;
    private Rectangle [] rectangles = null;
    private JPanel triangle = null;
    private Triangle [] triangles = null;
    private JPanel ring = null;
    private Ring [] rings = null;
    private JPanel house = null;
    private House [] houses = null;

    private Window(){
        f.setLayout(new BorderLayout());
        f.setSize(920, 810);
        f.add(cP, BorderLayout.CENTER);
        f.add(bP, BorderLayout.WEST);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    private JPanel centerPanel(){ // Рабочая область
        JPanel p = new JPanel();
        p.setLayout(new BorderLayout());
        p.setSize(new Dimension(790, 800));
        p.setBackground(Color.white);
        return p;
    }

    private JPanel buttonPanel(){ // Область кнопок
        JPanel p = new JPanel();
        p.setLayout(new GridLayout(16, 1));
        p.setPreferredSize(new Dimension(120, 360));
        p.setBackground(Color.GRAY);

        but0.addActionListener( e -> {
            bP.removeAll();

            if (m>0) {
                m = 0;
                bP.add(but9);
                bP.add(but10);
                bP.add(Box.createVerticalGlue());
                bP.add(but0);
            }
            else if (d>0) {
                d = 0;
                bP.add(but5);
                bP.add(but6);
                bP.add(but7);
                bP.add(but8);
                bP.add(Box.createVerticalGlue());
                bP.add(but0);
            }
            else if (obj>0) {
                obj = 0;
                bP.add(but1);
                bP.add(but2);
                bP.add(but3);
                bP.add(but4);
                bP.add(but18);
                bP.add(but19);
            }
            bP.revalidate();
            bP.repaint();
        });

        but1.addActionListener( e -> {
            obj = 1;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but2.addActionListener( e -> {
            obj = 2;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but3.addActionListener( e -> {
            obj = 3;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but4.addActionListener( e -> {
            obj = 4;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but18.addActionListener( e -> {
            obj = 5;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but19.addActionListener( e -> {
            obj = 6;
            bP.removeAll();
            bP.add(but5);
            bP.add(but6);
            bP.add(but7);
            bP.add(but8);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but5.addActionListener( e -> {
            d = 1;
            bP.removeAll();
            bP.add(but9);
            bP.add(but10);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but6.addActionListener( e -> {
            d = 2;
            bP.removeAll();
            bP.add(but9);
            bP.add(but10);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });
        
        but7.addActionListener( e -> {
            d = 3;
            bP.removeAll();
            bP.add(but9);
            bP.add(but10);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });
        
        but8.addActionListener( e -> {
            d = 4;
            bP.removeAll();
            bP.add(but9);
            bP.add(but10);
            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but9.addActionListener( e -> {
            m = 1;
            site = d*10+obj;
            bP.removeAll();
            if (site == 11 || site == 13 || site == 15) {
                bP.add(but11);
                bP.add(but12);
                bP.add(label1);
                X1.setToolTipText("x1");
                bP.add(X1);
                Y1.setToolTipText("y1"); 
                bP.add(Y1);
                bP.add(label2);
                X2.setToolTipText("x2");
                bP.add(X2);
                Y2.setToolTipText("y2");
                bP.add(Y2);
                if (site == 15) {
                    bP.add(label4);
                    RADIUS.setToolTipText("inner radius");
                    bP.add(RADIUS);
                }
            }
            else if (site == 12) {
                bP.add(but11);
                bP.add(but12);
                bP.add(label3);
                X1.setToolTipText("x");
                bP.add(X1);
                Y1.setToolTipText("y"); 
                bP.add(Y1);
                bP.add(label4);
                RADIUS.setToolTipText("radius");
                bP.add(RADIUS);
            }
            else if (site == 14) {
                bP.add(but11);
                bP.add(but12);
                bP.add(label1);
                X1.setToolTipText("x1");
                bP.add(X1);
                Y1.setToolTipText("y1"); 
                bP.add(Y1);
                bP.add(label2);
                X2.setToolTipText("x2");
                bP.add(X2);
                Y2.setToolTipText("y2");
                bP.add(Y2);
                bP.add(label5);
                RADIUS.setToolTipText("height");
                bP.add(RADIUS);
            }
            else if (site == 16) {
                bP.add(but11);
                bP.add(but12);
                bP.add(label3);
                X1.setToolTipText("x");
                bP.add(X1);
                Y1.setToolTipText("y"); 
                bP.add(Y1);
                bP.add(label2);
                X2.setToolTipText("width");
                bP.add(X2);
                Y2.setToolTipText("height");
                bP.add(Y2);
            }
            else if (d == 2) {
                bP.add(but13);
                bP.add(but14);
                X1.setToolTipText("delta x");
                bP.add(X1);
                Y1.setToolTipText("delta y"); 
                bP.add(Y1);
            }
            else if (site == 31 || site == 33 || site == 34 || site == 35 || site == 36) {
                bP.add(but15);
                bP.add(but16);
                X1.setToolTipText("new x");
                bP.add(X1);
                Y1.setToolTipText("new y"); 
                bP.add(Y1);
            }
            else if (site == 32) {
                bP.add(but15);
                bP.add(but16);
                X1.setToolTipText("new radius");
                bP.add(RADIUS);
            }
            else if (d == 4) {
                bP.add(but17);
            }

            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but10.addActionListener( e -> {
            m = 2;
            site = d*10+obj;
            bP.removeAll();
            if (site == 11 || site == 13 || site == 15) {
                bP.add(but11);
            }
            else if (site == 12) {
                bP.add(but11);
            }
            else if (site == 14) {
                bP.add(but11);
            }
            else if (site == 16) {
                bP.add(but11);
            }
            else if (d == 2) {
                bP.add(but13);
                bP.add(but14);
                X1.setToolTipText("delta x");
                bP.add(X1);
                Y1.setToolTipText("delta y"); 
                bP.add(Y1);
            }
            else if (site == 31 || site == 33 || site == 34 || site == 35 || site == 36) {
                bP.add(but15);
            }
            else if (site == 32) {
                bP.add(but15);
            }
            else if (d == 4) {
                bP.add(but17);
            }

            bP.add(Box.createVerticalGlue());
            bP.add(but0);
            bP.revalidate();
            bP.repaint();
        });

        but11.addActionListener( e -> { // draw random
            ch1 = 50 + (int) (Math.random() * 750);
            ch2 = 50 + (int) (Math.random() * 750);
            ch3 = 50 + (int) (Math.random() * 750);
            ch4 = 50 + (int) (Math.random() * 750);
            ch5 = 50 + (int) (Math.random() * 750);
            if (obj == 1) {
                if ( m == 1 ) {
                    line = new Line(ch1, ch2, ch3, ch4, Color.RED);
                    cP.add(line, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    lines = new Line[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 750);
                        ch4 = 50 + (int) (Math.random() * 750);
                        lines[i] = new Line(ch1, ch2, ch3, ch4, Color.RED);
                        cP.add(lines[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
            else if (obj == 2) {
                if ( m == 1 ) {
                    circle = new Circle(ch1, ch2, ch3, Color.BLUE);
                    cP.add(circle, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    circles = new Circle[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 750);
                        circles[i] = new Circle(ch1, ch2, ch3, Color.BLUE);
                        cP.add(circles[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
            else if (obj == 3) {
                if ( m == 1 ) {
                    rectangle = new Rectangle(ch1, ch2, ch3, ch4, Color.MAGENTA);
                    cP.add(rectangle, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    rectangles = new Rectangle[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 750);
                        ch4 = 50 + (int) (Math.random() * 750);
                        rectangles[i] = new Rectangle(ch1, ch2, ch3, ch4, Color.MAGENTA);
                        cP.add(rectangles[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
            else if (obj == 4) {
                if ( m == 1 ) {
                    triangle = new Triangle(ch1, ch2, ch3, ch4, ch5, ch1, Color.gray);
                    cP.add(triangle, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    triangles = new Triangle[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 750);
                        ch4 = 50 + (int) (Math.random() * 750);
                        ch5 = 50 + (int) (Math.random() * 750);
                        triangles[i] = new Triangle(ch1, ch2, ch3, ch4, ch5, ch1, Color.gray);
                        cP.add(triangles[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
            else if (obj == 5) {
                if ( m == 1 ) {
                    int innerRadius = ch3 / 2;
                    ring = new Ring(ch1, ch2, ch3, innerRadius, Color.ORANGE);
                    cP.add(ring, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    rings = new Ring[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 200);
                        int innerRadius = ch3 / 2;
                        rings[i] = new Ring(ch1, ch2, ch3, innerRadius, Color.ORANGE);
                        cP.add(rings[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
            else if (obj == 6) {
                if ( m == 1 ) {
                    house = new House(ch1, ch2, ch3, ch4, Color.GREEN);
                    cP.add(house, BorderLayout.CENTER);
                    cP.revalidate();
                }
                else if ( m == 2 ) {
                    houses = new House[10];
                    for (int i = 0; i < 10; i++) {
                        ch1 = 50 + (int) (Math.random() * 750);
                        ch2 = 50 + (int) (Math.random() * 750);
                        ch3 = 50 + (int) (Math.random() * 200);
                        ch4 = 50 + (int) (Math.random() * 200);
                        houses[i] = new House(ch1, ch2, ch3, ch4, Color.GREEN);
                        cP.add(houses[i], BorderLayout.CENTER);
                        cP.validate();
                        cP.repaint();
                    }
                }
            }
        });

        but12.addActionListener( e -> { // draw
            if ( obj == 1 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    x2 = Integer.parseInt(X2.getText().trim());
                    y2 = Integer.parseInt(Y2.getText().trim());
                    line = new Line(x1, y1, x2, y2);
                    cP.add(line, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
            else if ( obj == 2 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    r = Integer.parseInt(RADIUS.getText().trim());
                    circle = new Circle(x1, y1, 2*r);
                    cP.add(circle, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
            else if ( obj == 3 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    x2 = Integer.parseInt(X2.getText().trim());
                    y2 = Integer.parseInt(Y2.getText().trim());
                    rectangle = new Rectangle(x1, y1, x2, y2);
                    cP.add(rectangle, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
            else if ( obj == 4 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    x2 = Integer.parseInt(X2.getText().trim());
                    y2 = Integer.parseInt(Y2.getText().trim());
                    r = Integer.parseInt(RADIUS.getText().trim());
                    triangle = new Triangle(x1, y1, x2, y2, y2, r);
                    cP.add(triangle, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
            else if ( obj == 5 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    x2 = Integer.parseInt(X2.getText().trim());
                    y2 = Integer.parseInt(Y2.getText().trim());
                    r = Integer.parseInt(RADIUS.getText().trim());
                    ring = new Ring(x1, y1, x2, r);
                    cP.add(ring, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
            else if ( obj == 6 ) {
                try {
                    x1 = Integer.parseInt(X1.getText().trim());
                    y1 = Integer.parseInt(Y1.getText().trim());
                    x2 = Integer.parseInt(X2.getText().trim());
                    y2 = Integer.parseInt(Y2.getText().trim());
                    house = new House(x1, y1, x2, y2, Color.GREEN);
                    cP.add(house, BorderLayout.CENTER);
                    cP.revalidate();
                } 
                catch (NumberFormatException err) {
                    JOptionPane.showMessageDialog(f, "Input error: " + err);
                }
            }
        });

        but13.addActionListener( e -> { // move random
            dx = -50 + (int) (Math.random() * 100);
            dy = -50 + (int) (Math.random() * 100);
            if ( obj == 1 ) {
                if ( m == 1 ) {
                    if ( line != null) {
                        ((Line) line).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Line is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( lines != null ) {
                        for (int i = 0; i < 10; i++) {
                            lines[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 2 ) {
                if ( m == 1 ) {
                    if ( circle != null) {
                        ((Circle) circle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Circle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( circles != null ) {
                        for (int i = 0; i < 10; i++) {
                            circles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 3 ) {
                if ( m == 1 ) {
                    if ( rectangle != null) {
                        ((Rectangle) rectangle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Rectangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rectangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            rectangles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 4 ) {
                if ( m == 1 ) {
                    if ( triangle != null) {
                        ((Triangle) triangle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Triangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( triangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            triangles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 5 ) {
                if ( m == 1 ) {
                    if ( ring != null) {
                        ((Ring) ring).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Ring is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rings != null ) {
                        for (int i = 0; i < 10; i++) {
                            rings[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 6 ) {
                if ( m == 1 ) {
                    if ( house != null) {
                        ((House) house).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "House is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( houses != null ) {
                        for (int i = 0; i < 10; i++) {
                            houses[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
        });

        but14.addActionListener( e -> { // move
            try{
                dx = Integer.parseInt(X1.getText().trim());
                dy = Integer.parseInt(Y1.getText().trim());
            }
            catch (NumberFormatException err) {
                JOptionPane.showMessageDialog(f, "Input error: " + err);
            }
            if ( obj == 1 ) {
                if ( m == 1 ) {
                    if ( line != null) {
                        ((Line) line).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Line is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( lines != null ) {
                        for (int i = 0; i < 10; i++) {
                            lines[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 2 ) {
                if ( m == 1 ) {
                    if ( circle != null) {
                        ((Circle) circle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Circle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( circles != null ) {
                        for (int i = 0; i < 10; i++) {
                            circles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 3 ) {
                if ( m == 1 ) {
                    if ( rectangle != null) {
                        ((Rectangle) rectangle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Rectangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rectangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            rectangles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 4 ) {
                if ( m == 1 ) {
                    if ( triangle != null) {
                        ((Triangle) triangle).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Triangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( triangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            triangles[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 5 ) {
                if ( m == 1 ) {
                    if ( ring != null) {
                        ((Ring) ring).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Ring is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rings != null ) {
                        for (int i = 0; i < 10; i++) {
                            rings[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 6 ) {
                if ( m == 1 ) {
                    if ( house != null) {
                        ((House) house).MoveTo(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "House is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( houses != null ) {
                        for (int i = 0; i < 10; i++) {
                            houses[i].MoveTo(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
        });

        but15.addActionListener( e -> { // change random
            dx = -50 + (int) (Math.random() * 100);
            dy = -50 + (int) (Math.random() * 100);
            dr = 10 + (int) (Math.random() * 100);
            if ( obj == 1 ) {
                if ( m == 1 ) {
                    if ( line != null) {
                        ((Line) line).Ch(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Line is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( lines != null ) {
                        for (int i = 0; i < 10; i++) {
                            lines[i].Ch(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 2 ) {
                if ( m == 1 ) {
                    if ( circle != null) {
                        ((Circle) circle).ChRad(dr);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Circle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( circles != null ) {
                        for (int i = 0; i < 10; i++) {
                            circles[i].ChRad(dr);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 3 ) {
                if ( m == 1 ) {
                    if ( rectangle != null) {
                        ((Rectangle) rectangle).chSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Rectangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rectangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            rectangles[i].chSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 4 ) {
                if ( m == 1 ) {
                    if ( triangle != null) {
                        ((Triangle) triangle).chSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Triangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( triangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            triangles[i].chSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 5 ) {
                if ( m == 1 ) {
                    if ( ring != null) {
                        ((Ring) ring).changeRadii(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Ring is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rings != null ) {
                        for (int i = 0; i < 10; i++) {
                            rings[i].changeRadii(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 6 ) {
                if ( m == 1 ) {
                    if ( house != null) {
                        ((House) house).changeSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "House is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( houses != null ) {
                        for (int i = 0; i < 10; i++) {
                            houses[i].changeSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
        });

        but16.addActionListener( e -> { // change
            try {
                dx = Integer.parseInt(X1.getText().trim());
                dy = Integer.parseInt(Y1.getText().trim());
                dr = Integer.parseInt(RADIUS.getText().trim());
            } catch (NumberFormatException err) {
                JOptionPane.showMessageDialog(f, "Input error: " + err);
            }
            if ( obj == 1 ) {
                if ( m == 1 ) {
                    if ( line != null) {
                        ((Line) line).Ch(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Line is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( lines != null ) {
                        for (int i = 0; i < 10; i++) {
                            lines[i].Ch(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 2 ) {
                if ( m == 1 ) {
                    if ( circle != null) {
                        ((Circle) circle).ChRad(dr);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Circle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( circles != null ) {
                        for (int i = 0; i < 10; i++) {
                            circles[i].ChRad(dr);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 3 ) {
                if ( m == 1 ) {
                    if ( rectangle != null) {
                        ((Rectangle) rectangle).chSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Rectangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rectangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            rectangles[i].chSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 4 ) {
                if ( m == 1 ) {
                    if ( triangle != null) {
                        ((Triangle) triangle).chSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Triangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( triangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            triangles[i].chSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 5 ) {
                if ( m == 1 ) {
                    if ( ring != null) {
                        ((Ring) ring).changeRadii(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Ring is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rings != null ) {
                        for (int i = 0; i < 10; i++) {
                            rings[i].changeRadii(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 6 ) {
                if ( m == 1 ) {
                    if ( house != null) {
                        ((House) house).changeSize(dx, dy);
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "House is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( houses != null ) {
                        for (int i = 0; i < 10; i++) {
                            houses[i].changeSize(dx, dy);
                            cP.repaint();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
        });
        
        but17.addActionListener( e -> { // delete
            if ( obj == 1 ) {
                if ( m == 1 ) {
                    if ( line != null) {
                        cP.remove(line);
                        line = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Line is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( lines != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(lines[i]);
                        }
                        lines = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 2 ) {
                if ( m == 1 ) {
                    if ( circle != null) {
                        cP.remove(circle);
                        circle = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Circle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( circles != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(circles[i]);
                        }
                        circles = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 3 ) {
                if ( m == 1 ) {
                    if ( rectangle != null) {
                        cP.remove(rectangle);
                        rectangle = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Rectangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rectangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(rectangles[i]);
                        }
                        rectangles = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 4 ) {
                if ( m == 1 ) {
                    if ( triangle != null) {
                        cP.remove(triangle);
                        triangle = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Triangle is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( triangles != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(triangles[i]);
                        }
                        triangles = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 5 ) {
                if ( m == 1 ) {
                    if ( ring != null) {
                        cP.remove(ring);
                        ring = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Ring is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( rings != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(rings[i]);
                        }
                        rings = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
            else if ( obj == 6 ) {
                if ( m == 1 ) {
                    if ( house != null) {
                        cP.remove(house);
                        house = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "House is not exist!");
                    }
                }
                else if ( m == 2 ) {
                    if ( houses != null ) {
                        for (int i = 0; i < 10; i++) {
                            cP.remove(houses[i]);
                        }
                        houses = null;
                        cP.revalidate();
                        cP.repaint();
                    }
                    else {
                        JOptionPane.showMessageDialog(f, "Massive is not exist!");
                    }
                }
            }
        });

        p.add(but1);
        p.add(but2);
        p.add(but3);
        p.add(but4);
        p.add(but18);
        p.add(but19);
        return p;
    }

    public static void main(String[] argc){
        SwingUtilities.invokeLater(Window::new);
    }
}