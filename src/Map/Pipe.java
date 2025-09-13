package Map;

import java.awt.*;

public class Pipe {
    public  int pipex ,pipey, pipeWidth, pipeHeight;
    public Image image;
    public boolean collision;

    public Pipe(Image image) {
        pipex = 488;
        pipey = 0;
        pipeWidth = 52;
        pipeHeight = 360;
        collision = false;
        this.image = image;
    }
}
