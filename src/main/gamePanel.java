package main;


import Audio.Music;
import Entity.Bird;
import Entity.Text;
import File.highScore;
import Map.Pipe;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;


public class gamePanel extends JPanel implements Runnable, KeyListener, ActionListener, MouseListener {

    public int width = 488;
    public int height = 600;
    BufferedImage Map, Base, pipeUp,pipeDown;

    Timer placePipesTimer;
    Thread gameThread;
    Bird bird;
    Text text;
    Music music;
    ArrayList<Pipe> pipes;
    Random rand = new Random();
    highScore hc;


    final int fps = 30;
    final int gravity = 1;
    int velocityBird= 9;
    int velocityPipe = -4;

    boolean gameOver = false, startGame = false ,start = false;
    int countDown = 4, go = 0;
    double score = 0;
    int time = 2000;

    int birdx, birdy;
    int pipeWidth, pipeHeight;
    int pipeX, pipeY;

    public gamePanel(){
        this.setPreferredSize(new Dimension(width,height));
        this.setBackground(Color.white);
        setFocusable(true);
        addKeyListener(this);

        pipes = new ArrayList<Pipe>();
        bird = new Bird();
        text = new Text();
        music = new Music();
        hc = new highScore();
        hc.loadHighScore();;

        placePipesTimer = new Timer(time, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placePipes();
            }
        });

        birdx = width / 8;
        birdy = height / 2;
        pipeWidth = 52;
        pipeHeight = 360;
        pipeX = width;
        pipeY = 0;

        try{
            Map = ImageIO.read(getClass().getResourceAsStream("/Map/background-day.png"));
            Base = ImageIO.read(getClass().getResourceAsStream("/Map/base.png"));
            pipeUp = ImageIO.read(getClass().getResourceAsStream("/Map/pipe-greenup.png"));
            pipeDown = ImageIO.read(getClass().getResourceAsStream("/Map/pipe-greendown.png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void startGame(){
        gameThread = new Thread(this);
        gameThread.start();
        music.playAudio(11, true);
        music.musicLoop();
    }


    public void paintComponent (Graphics g){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        draw(g2d);

        if(velocityBird > 0){
            bird.drw(g2d, 2, birdx, birdy);
        }else if(velocityBird < 0){
            bird.drw(g2d, 3,birdx, birdy);
        }else{
            bird.drw(g2d, 1,birdx, birdy);
        }
        if(gameOver){
            text.gameover(g2d, width, height);
        }

        if(gameOver){
            g2d.setFont(new Font("Arial", Font.PLAIN, 15));
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2d.drawString("Press r to restart the game" , (width / 3 - 17), (height / 2 - 50));
        }

        g2d.setFont(new Font("Arial", Font.PLAIN, 25));
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.drawString("Score : " + String.valueOf((int)score), 25, 25);
        g2d.drawString("High Score : " + String.valueOf((int)hc.HighScore), 300, 25);

        if(!start){
            text.gameStart(g2d, width, height);
        }
        if (start && countDown >= 0) {
            text.countDown(g2d, countDown, width, height);
        }
    }

    public void draw(Graphics2D g2d){
        g2d.drawImage(Map, 0, 0, width, height, null);
        g2d.drawImage(Base,  0,  475,  width, height, null);
        for(int i = 0; i < pipes.size(); i++){
            Pipe pipe = pipes.get(i);
            g2d.drawImage(pipe.image, pipe.pipex, pipe.pipey, pipe.pipeWidth, pipe.pipeHeight, null);
        }
    }

    public void placePipes(){
        int randPipeY = (int)(pipeY - pipeHeight / 8 - Math.random() * (pipeHeight / 2));
        int divisor = 4 + (int)(Math.random() * 3);
        int openingSpace = height / divisor;
        Pipe topPipe = new Pipe(pipeDown);
        topPipe.pipey = randPipeY;
        pipes.add(topPipe);
        Pipe bottomPipe = new Pipe(pipeUp);
        bottomPipe.pipey = topPipe.pipey + pipeHeight + openingSpace;
        pipes.add(bottomPipe);
    }

    public void update(){
        Music m = new Music();
        Music mscore = new Music();
        if(startGame &&  !gameOver){
            velocityBird += gravity;
            birdy += velocityBird;
            birdy = Math.max(birdy, 0);

            for(int i = 0; i < pipes.size(); i++){
                Pipe pipe = pipes.get(i);
                pipe.pipex += velocityPipe;
                if(!pipe.collision && birdx > (pipe.pipex + pipeWidth)){
                    pipe.collision = true;
                    score += 0.5;
                    if(hc.HighScore < score){
                        hc.saveHighScore(score);
                        hc.HighScore = (int)score;
                    }
                    mscore.playAudio(10, true);
                }
                if (bird.collisionDetection(birdx, birdy, pipe)) {
                    gameOver = true;
                    music.MusicStop();
                    if(go == 0){
                        Music m1 = new Music();
                        m1.playAudio(6, true);
                        try{
                            Thread.sleep(1000);
                        }catch (InterruptedException e){
                            e.printStackTrace();
                        }
                        m.MusicStop();
                        go = 1;
                    }
                    break;
                }
            }
        }



        if(birdy >= (height - 30)){
            gameOver = true;
            music.MusicStop();
            if(go == 0){
                m.playAudio(6, true);
                try{
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
                m.MusicStop();
                go = 1;
            }
        }
    }

    public void countDown() {
        Music m = new Music();
        new Thread(() -> {
            while (countDown >= 0) {
                m.playAudio(4, true);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                countDown--;
                repaint();
            }
            startGame = true;
            placePipesTimer.start();
        }).start();
    }

    public void resetGame() {
        birdx = width / 8;
        birdy = height / 2;
        velocityBird = 9;
        velocityPipe = -4;

        gameOver = false;
        startGame = false;
        start = false;

        countDown = 4;
        go = 0;
        score = 0;

        pipes.clear();
        placePipesTimer.stop();
        music.playAudio(11, true);
        repaint();
    }


    @Override
    public void run(){
        double drawInterval = 1000000000 / fps; // 0.0166sec
        double nextDrawTimer = System.nanoTime() + drawInterval;

        while(gameThread != null)
        {
            repaint();
            update();
            try
            {
                double remainingTimer = nextDrawTimer - System.nanoTime();
                remainingTimer = remainingTimer / 1000000;
                if (remainingTimer < 0)
                {
                    remainingTimer = 0;
                }
                Thread.sleep((long) remainingTimer);
                nextDrawTimer += drawInterval;
            }
            catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        Music m = new Music();
        if(!gameOver && countDown < 0 && e.getButton() == MouseEvent.BUTTON3){
            velocityBird = -9;
            start = true;
            m.playAudio(5, true);
        }
        if (!start && e.getButton() == MouseEvent.BUTTON3) {
            start = true;
            countDown();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        Music m = new Music();
        if (!gameOver && countDown < 0 && e.getKeyChar() == ' ') {
            velocityBird = -9;
            start = true;
            m.playAudio(5, true);
        }
        if (gameOver && (e.getKeyChar() == 'r' || e.getKeyChar() == 'R')) {
            resetGame();
        }
        if (!start && e.getKeyChar() == ' ') {
            start = true;
            countDown();
        }
    }


    @Override
    public void keyPressed(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void actionPerformed(ActionEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
}