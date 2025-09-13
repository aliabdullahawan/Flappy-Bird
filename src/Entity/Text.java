package Entity;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Text {
    BufferedImage gameStart, gameOver, zero, one, two, three;

    public Text(){
        try{
            gameOver = ImageIO.read(getClass().getResourceAsStream("/Texts/gameover.png"));
            gameStart = ImageIO.read(getClass().getResourceAsStream("/Texts/message.png"));
            zero = ImageIO.read(getClass().getResourceAsStream("/Texts/0.png"));
            one = ImageIO.read(getClass().getResourceAsStream("/Texts/1.png"));
            two = ImageIO.read(getClass().getResourceAsStream("/Texts/2.png"));
            three = ImageIO.read(getClass().getResourceAsStream("/Texts/3.png"));
        }catch (IOException e){

            e.printStackTrace();
        }
    }

    public void gameover(Graphics2D g2d,  int x, int y){
        g2d.drawImage(gameOver, (x/ 3 - 25), (y / 2), null);
    }

    public void gameStart(Graphics2D g2d ,int x, int y){
        g2d.drawImage(gameStart, (x/ 3 - 20), (y / 4), null);
        g2d.setFont(new Font("Arial", Font.PLAIN, 20));
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.drawString("Press space to start the game" , (x / 2) - 125, (y / 8) + 50);
    }

    public void countDown(Graphics2D g2d, int cd, int x, int y){
        switch (cd) {
            case 0 -> g2d.drawImage(zero, (x / 2- 20), (y / 4), null);
            case 1 -> g2d.drawImage(one, (x / 2 - 20), (y / 4), null);
            case 2 -> g2d.drawImage(two, (x / 2 - 20), (y / 4), null);
            case 3 -> g2d.drawImage(three, (x / 2 - 20), (y / 4), null);
        }
    }

}
