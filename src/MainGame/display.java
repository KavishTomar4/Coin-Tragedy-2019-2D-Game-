/*
 * Decompiled with CFR 0.152.
 */
package MainGame;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class display {
    public JFrame frame;
    String title;
    int width;
    int height;
    private Canvas canvas;
    JTextField jtf;

    public display(String title, int width, int height) {
        this.title = title;
        this.width = width;
        this.height = height;
        this.frame = new JFrame(title);
        this.frame.setSize(width, height);
        this.frame.setIconImage(Toolkit.getDefaultToolkit().getImage(this.getClass().getResource("/Models/gameIcon.png")));
        this.frame.setBackground(Color.BLUE);
        this.frame.setDefaultCloseOperation(3);
        this.frame.setResizable(false);
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
        this.canvas = new Canvas();
        this.canvas.setPreferredSize(new Dimension(width, height));
        this.canvas.setMaximumSize(new Dimension(width, height));
        this.canvas.setMinimumSize(new Dimension(width, height));
        this.canvas.setFocusable(false);
        this.frame.add(this.canvas);
        this.frame.pack();
    }

    public Canvas getCanvas() {
        return this.canvas;
    }

    public JFrame getFrame() {
        return this.frame;
    }
}

