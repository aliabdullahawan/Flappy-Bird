package Entity;

import Map.Pipe;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Bird {

    public int birdWidth = 34;
    public int birdHeight = 24;
    BufferedImage birdMid, birdUp, birdDown;

    public Bird(){
        try{
            birdMid = ImageIO.read(getClass().getResourceAsStream("/Entity/yellowbird-midflap.png"));
            birdUp =  ImageIO.read(getClass().getResourceAsStream("/Entity/yellowbird-upflap.png"));
            birdDown = ImageIO.read(getClass().getResourceAsStream("/Entity/yellowbird-downflap.png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void drw(Graphics2D g2d, int code, int x, int y){
        switch (code) {
            case 1 -> g2d.drawImage(birdMid, x, y, birdWidth, birdHeight, null);
            case 2 -> g2d.drawImage(birdDown, x, y, birdWidth, birdHeight, null);
            case 3 -> g2d.drawImage(birdUp, x, y, birdWidth, birdHeight, null);
        }
    }

    public boolean collisionDetection (int birdx, int birdy, Pipe pipe){
        return (birdx < pipe.pipex + pipe.pipeWidth &&
                     birdx + birdWidth > pipe.pipex &&
                     birdy < pipe.pipey + pipe.pipeHeight &&
                     birdy + birdHeight > pipe.pipey);
    }

}
