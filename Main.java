import javax.swing.*;
public class Main {
    public static void main(String[] args) {

        int boardheight=640;
        int boardwidth=360;
        JFrame frame=new JFrame("frappy bird");
        //frame.setVisible(true);
        frame.setSize(boardwidth,boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Flappy flappybird=new Flappy();
        frame.add(flappybird);
        frame.pack();
        flappybird.requestFocus();
        frame.setVisible(true);

    }
}