package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class Player extends Entity{

    GamePanel gp;
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH) {

        this.gp = gp;
        this.keyH = keyH;

        setDefaultValues();
        try {
            getPlayerImage();
        }
        catch (Exception e) {
            System.out.println("getPlayerImage() is not working");
        }
    }

    public void setDefaultValues() {
        x = 100;
        y = 100;
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage() {
        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/up_walk-1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/up_walk-2.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/player/up_walk-3.png"));

            down1 = ImageIO.read(getClass().getResourceAsStream("/player/down_walk_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/down_walk_2.png"));
            down3 = ImageIO.read(getClass().getResourceAsStream("/player/down_walk_3.png"));

            left1 = ImageIO.read(getClass().getResourceAsStream("/player/left_walk_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/left_walk_2.png"));
            left3 = ImageIO.read(getClass().getResourceAsStream("/player/left_walk_3.png"));

            right1 = ImageIO.read(getClass().getResourceAsStream("/player/right_walk_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/right_walk_2.png"));
            right3 = ImageIO.read(getClass().getResourceAsStream("/player/right_walk_3.png"));
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public void update() {

        if (keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true) {
            // In Java the upper left corner is X=0 Y=0
            if(keyH.upPressed) {
                //  y -= speed;
                direction = "up";
                y = y - speed;
            }
            else if (keyH.downPressed) {
                direction = "down";
                y += speed;
            }
            else if (keyH.leftPressed) {
                direction = "left";
                x -= speed;
            }
            else if (keyH.rightPressed) {
                direction = "right";
                x += speed;
            }

            spriteCounter++;
            if(spriteCounter > 4) {
                if(spriteNum == 1) {
                    spriteNum = 2;
                }
                else if (spriteNum == 2) {
                    spriteNum = 3;
                }
                else if(spriteNum == 3) {
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }

    }
    public void draw(Graphics2D g2) {

//        g2.setColor(Color.white);
//
//        g2.fillRect(x, y, gp.TILE_SIZE, gp.TILE_SIZE);

        BufferedImage image = null;

        switch(direction) {
            case "up":
                if(spriteNum == 1) {
                    image = up1;
                }
                if(spriteNum == 2) {
                    image = up2;
                }
                if(spriteNum == 3) {
                    image = up3;
                }
                break;
            case "down":
                if(spriteNum == 1) {
                    image = down1;
                }
                if(spriteNum == 2) {
                    image = down2;
                }
                if(spriteNum == 3) {
                    image = down3;
                }
                break;
            case "left":
                if(spriteNum == 1) {
                    image = left1;
                }
                if(spriteNum == 2) {
                    image = left2;
                }
                if(spriteNum == 3) {
                    image = left3;
                }
                break;
            case "right":
                if(spriteNum == 1) {
                    image = right1;
                }
                if(spriteNum == 2) {
                    image = right2;
                }
                if(spriteNum == 3) {
                    image = right3;
                }
                break;
        }

        g2.drawImage(image, x, y, gp.TILE_SIZE, gp.TILE_SIZE, null);

    }
}
