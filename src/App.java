import javax.swing.*;




public class App {
    public static void main(String[] args) throws Exception{




        //Game Window
        int boardWidth = 360;       //same dimension as background image
        int boardHeight = 640;




        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);    //center allignment
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);




        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);       //?
        frame.pack();                //excludes the title bar from domension of game window
        flappyBird.requestFocus();   //?
        frame.setVisible(true);      //afteradding frame to jpanel




    }
}











