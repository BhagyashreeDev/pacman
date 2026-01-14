import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        int rowCount = 21;
        int columnCount = 19;
        int tileSize = 32;
        int boardWidth = columnCount * tileSize;
        int boardHeight = rowCount * tileSize;

        JFrame frame = new JFrame("Pac Man");
        // frame.setVisible(true); //making window visible
        frame.setSize(boardWidth, boardHeight); //give the window width and height
        frame.setLocationRelativeTo(null); //set the window loaction to center
        frame.setResizable(false); // i want user should not be able to resize the game window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // on clicking close button the window should close
    
        PacMan pacmanGame = new PacMan(); //we have our own panel
        frame.add(pacmanGame); // we adding panel to the window
        frame.pack(); // for getting full size of panel
        pacmanGame.requestFocus(); //requesting focus for key listener to work
        frame.setVisible(true); //making window visible only after my panel is loaded




    }
}
