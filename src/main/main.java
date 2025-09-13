package main;
import javax.swing.*;
public class main {
    public static void main(String[] args) {

        JFrame window=new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("Flappy Bird");
        window.setIconImage(new ImageIcon("res/Icon/icon.png").getImage());

        gamePanel gp=new gamePanel();
        window.add(gp);
        window.pack();

        gp.startGame();
        gp.requestFocus();

        window.setVisible(true);
        window.setLocationRelativeTo(null);
    }
}