package main;

import entity.Player;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel implements Runnable{

    // SCREEN SETTINGS

    // Many games use 16 px x 16 px in artwork
    final int ORIGINAL_TILE_SIZE = 16; // 16 x 16 tile
    final int SCALE = 3;

    public final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE; // 48px x 48px scaled tile size
    final int MAX_SCREEN_COL = 16;
    final int MAX_SCREEN_ROW = 12;
    final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COL; // 768 pixels
    final int SCREEN_HEIGHT = TILE_SIZE * MAX_SCREEN_ROW; // 576 pixels

    // FPS

    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;
    Player player = new Player(this, keyH);

    public GamePanel() {
        // JPanel function from extension
        // Setting size of the desired gamePanel
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        // Sets background to the color black
        this.setBackground(Color.black);
        // allows for better rendering performance (unsure how)
        this.setDoubleBuffered(true);
        // This function allows the GamePanel to recognize the key input from the users keyboard
        this.addKeyListener(keyH);
        // With this, this GamePanel can be "focused" to receive key input
        this.setFocusable(true);
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {

        double drawInterval = 1000000000 / FPS; // 0.01666 seconds
//        double nextDrawTime = System.nanoTime() + drawInterval;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        // ************** "Sleep Method" ***************** //

//        while(gameThread != null) {
//
//            // nanoTime() returns the current value of the running Java Virtual Machine's high-resolution time source, in nanoseconds
//            // 1 million nanoseconds = 1 second
//            // you could also use currentTimeMillis() which also returns the time but in milliseconds
//            // 1 thousand milliseconds = 1 second
//            // nanoseconds are obviously more precise
//
//            // long currentTime = System.nanoTime();
//            // System.out.println("current time: " + currentTime);
//
//            // Update: update information such as the character positions
//            update();
//            // Draw: draw the screen with the updated information
//            repaint();
//
//            try {
//                double remainingTime = nextDrawTime - System.nanoTime();
//                remainingTime = remainingTime/1000000;
//
//                if(remainingTime < 0) {
//                    remainingTime = 0;
//                }
//
//                Thread.sleep((long) remainingTime);
//
//                nextDrawTime += drawInterval;
//            }
//            catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//        }

        // ************** "Delta Method" ***************** //

        while (gameThread != null) {

            currentTime = System.nanoTime();

            delta += (currentTime - lastTime) / drawInterval;

            lastTime = currentTime;

            if(delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }

    }

    public void update() {

        player.update();
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;

        player.draw(g2);

        g2.dispose();
    }
}
