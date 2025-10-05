import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;


public class SnakeGame extends JPanel implements ActionListener , KeyListener {
    private class Tile{
        int x;
        int y;

        Tile(int x , int y){
            this.x = x;
            this.y = y;
        }
    }
    int boardWith;
    int boardHeight;
    int tileSize = 10;

    //SNAKE
    Tile snakeHead ;
    ArrayList<Tile> snakeBody ;

    //FOOD
    Tile food ;
    Random random;

    //game logic
    Timer gameloop ;
    int velocityx ;
    int velocityy ;
    Boolean gameOver = false ;

    //base constructor
    SnakeGame(int boardWith , int boardHeight){
        this.boardWith = boardWith ; 
        this.boardHeight = boardHeight ;

        addKeyListener(this);
        setFocusable(true);

        setPreferredSize(new Dimension(this.boardWith , this.boardHeight));
        setBackground(Color.black);

        snakeHead = new Tile(5, 5);

        //snake arraylist body 
        snakeBody = new ArrayList<Tile>();


        food = new Tile(10, 10);

        random = new Random();
        placefood();

        velocityx = 0;
        velocityy = 0;

        gameloop = new Timer(100, this);
        gameloop.start();
    }


    //place food 
    private void placefood() {
        food.x = random.nextInt(boardHeight/tileSize - 2);
        food.y = random.nextInt(boardWith/tileSize - 2);
        if(food.x < 2) food.x += 2;
        if(food.y < 2) food.y += 2;
    }

    //reaction snake and food 
    public Boolean collision( Tile tile1 , Tile tile2){
        return tile1.x == tile2.x && tile1.y == tile2.y ;
    }


    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        //Grid
        //for draw line in frame 
        for (int i = 2 ; i < (boardHeight / tileSize) - 1 ; i++){
            //(x1 , y1 , x2 , y2)
            g.drawLine( 2*tileSize, i*tileSize, boardWith - 2*tileSize , i*tileSize);
            g.drawLine(i*tileSize, 2*tileSize , i*tileSize , boardWith - 2*tileSize);
        }


        //food
        g.setColor(Color.red);
        g.fillRect(food.x * tileSize , food.y * tileSize, tileSize , tileSize);


        //snake Head
        g.setColor(Color.GREEN);
        g.fillRect(snakeHead.x * tileSize , snakeHead.y * tileSize, tileSize , tileSize);

        //snake body 
        for (int i = 0 ; i < snakeBody.size() ; i++){
            Tile snakePart = snakeBody.get(i);
            g.fillRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize);
        }

        //score 
        g.setFont(new Font("Arial" , Font.PLAIN , 16));
        if(gameOver){
            g.setColor(Color.red);
            g.drawString("Game Over" + String.valueOf(snakeBody.size()), tileSize - 5 , tileSize + 5);
        }

        else{
            g.drawString("Score " + String.valueOf(snakeBody.size()), tileSize - 5, tileSize + 5);
        }

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if ( gameOver == true) gameloop.stop();
    }

    public void move(){
        //eat food
        if(collision(snakeHead, food)){
            snakeBody.add(new Tile(food.x , food.y));
            placefood();
        }

        //sanke body
        for (int i = snakeBody.size() - 1 ; i >= 0 ; i--){
            if(velocityx == 0 && velocityy == 0){
                
            }
            else{
                Tile snakepart = snakeBody.get(i);
                if (i == 0) {
                    snakepart.x = snakeHead.x ; 
                    snakepart.y = snakeHead.y ;
                }else{
                    Tile prevSnakePart = snakeBody.get(i - 1);
                    snakepart.x = prevSnakePart.x ; 
                    snakepart.y = prevSnakePart.y ;
                }
            }
        }

        //snak Head
        snakeHead.x += velocityx ;
        snakeHead.y += velocityy ;

        //game over conditions 
        for ( int i = 0 ; i < snakeBody.size() ; i ++){
            Tile snakepart = snakeBody.get(i) ;
            if(collision(snakeHead, snakepart)){
                gameOver = true ;
            }
        }

        if(
            snakeHead.x < 0
         || snakeHead.x*tileSize > boardWith
         || snakeHead.y < 0 
         || snakeHead.y*tileSize > boardHeight){

            gameOver = true;
        }
    }


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP && velocityy != 1){
            velocityx = 0;
            velocityy = -1;
        }

        if(e.getKeyCode() == KeyEvent.VK_DOWN && velocityy != -1){
            velocityx = 0;
            velocityy = 1;
        }

        if(e.getKeyCode() == KeyEvent.VK_LEFT && velocityx != 1){
            velocityx = -1;
            velocityy = 0;
        }

        if(e.getKeyCode() == KeyEvent.VK_RIGHT && velocityx != -1){
            velocityx = 1;
            velocityy = 0;
        }

        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            velocityx = 0;
            velocityy = 0;
            repaint();
        } 
    }

    @Override
    public void keyTyped(KeyEvent e) {}


    @Override
    public void keyReleased(KeyEvent e) {}

}