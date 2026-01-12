import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BaseMultiResolutionImage;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
public class Flappy extends JPanel implements ActionListener, KeyListener {
    int boardwidth=360;
    int boardheight=640;

    //image
    Image backgroundimg;
    Image birdimage;
    Image toppipeimg;
    Image bottompipeimg;

    //pipes
    int pipex=boardwidth;
    int pipey=0;
    int pipewidth=64;
    int pipeheight=512;
    class pipes{
        int x=pipex;
        int y=pipey;
        int height=pipeheight;
        int wid=pipewidth;
        Image img;
        boolean passed=false;

        pipes(Image img){
            this.img=img;
        }
    }


    //bird
    int birdx=boardwidth/8;
    int birdy=boardheight/2;
    int birdheight=24;
    int birdwidth=34;



    class Bird{
        int x=birdx;
        int y=birdy;
        int height=birdheight;
        int width=birdwidth;
        Image img;

        Bird(Image img){
            this.img=img;
        }
    }

    //game logic
    Bird bird;
    int velocityx=-4;
    int velocityY=0;
    int gravity=1;
    ArrayList<pipes>pipes;

    Random random=new Random();


    Timer gameloop;
    Timer placepipetimer;
    boolean gameover=false;
    double score=0;


    Flappy(){
        setPreferredSize(new Dimension(boardwidth,boardheight));
        //setBackground(Color.blue);
        setFocusable(true);
        addKeyListener(this);

        backgroundimg=new ImageIcon(getClass().getResource("./flappybirdbg.png")).getImage();
        birdimage=new ImageIcon(getClass().getResource("./flappybird.png")).getImage();
        toppipeimg=new ImageIcon(getClass().getResource("./toppipe.png")).getImage();
        bottompipeimg= new ImageIcon(getClass().getResource("./bottompipe.png")).getImage();

        //timer pipes
        placepipetimer=new Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placepipes();
            }
        });


        bird=new Bird(birdimage);
        pipes=new ArrayList<pipes>();

        placepipetimer.start();

        //time game
        gameloop=new Timer(1000/60,this);
        gameloop.start();
    }
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void placepipes(){
        int randompipey=(int)(pipey-pipeheight/4-Math.random()*(pipeheight/2));
        int openingspace=boardheight/4;
        pipes toppipe=new pipes(toppipeimg);
        toppipe.y=randompipey;
        pipes.add(toppipe);
        pipes bottompipe=new pipes(bottompipeimg);
        bottompipe.y=toppipe.y+toppipe.height+openingspace;
        pipes.add(bottompipe);

    }

    public void draw(Graphics g){
        g.drawImage(backgroundimg,0,0,boardwidth,boardheight,null);
        g.drawImage(bird.img,bird.x,bird.y,bird.width,bird.height,null);

        //pipes
        for(int i=0;i<pipes.size();i++){
            pipes pipe=pipes.get(i);
            g.drawImage(pipe.img,pipe.x,pipe.y,pipe.wid,pipe.height,null);

        }
        g.setColor(Color.white);
        g.setFont(new Font("Arial",Font.PLAIN,32));
        if(gameover){
            g.drawString("game over:"+String.valueOf((int) score), 10,35);
        }
        else{
            g.drawString(String.valueOf((int) score),10,35);
        }


    }

    public void move(){
        //bird
        velocityY+=gravity;
        bird.y +=velocityY;
        bird.y=Math.max(bird.y,0);

        //pipes
        for(int i=0;i<pipes.size();i++){
            pipes pipe=pipes.get(i);
           pipe.x += velocityx;

           if(!pipe.passed && bird.x>pipe.x+pipe.wid){
               pipe.passed=true;
               score+=0.5;
           }
           if(colli(bird,pipe))gameover=true;

        }
        if(bird.y>boardheight)gameover=true;


    }
    public boolean colli(Bird a,pipes b){
        return a.x < b.x + b.wid &&
                a.x+a.width > b.x &&
                a.y< b.y + b.height &&
                a.y+a.height>b.y;
    }

    public void actionPerformed(ActionEvent e) {

        move();
        repaint();
        if(gameover){placepipetimer.stop();
        gameloop.stop();}

    }


    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_SPACE){velocityY=-9;
            if(gameover){
                bird.y = birdy;
                velocityY = 0;
                pipes.clear();
                score = 0;
                gameover = false;
                gameloop.start();
                placepipetimer.start();
            }}

        }
    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}

