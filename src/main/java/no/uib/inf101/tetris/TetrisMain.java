package no.uib.inf101.tetris;

//import javax.smartcardio.TerminalFactorySpi;
import javax.swing.JFrame;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.tetris.controller.TetrisController;
import no.uib.inf101.tetris.model.TetrisBoard;
import no.uib.inf101.tetris.model.TetrisModel;
import no.uib.inf101.tetris.model.tetromino.RandomTetrominoFactory;
import no.uib.inf101.tetris.model.tetromino.TetrominoFactory;
import no.uib.inf101.tetris.view.TetrisView;

/**
 * The main class for starting the Tetris game.
 */
@SuppressWarnings("unused")
public class TetrisMain {
  public static final String WINDOW_TITLE = "INF101 Tetris";
  public static final int cellSize = 20;
  public static final int margin = 3; 
  
  /**
   * The main method that starts the Tetris game.
   * 
   * @param args The command line arguments.
   */
  public static void main(String[] args) {
    TetrisBoard board = new TetrisBoard(20, 10);
    TetrominoFactory tetrominoFactory = new RandomTetrominoFactory();
    TetrisModel model = new TetrisModel(board, tetrominoFactory);
    TetrisView view = new TetrisView(model, cellSize, margin);
    TetrisController controller = new TetrisController(model, view);

    // The JFrame is the "root" application window.
    // We here set som properties of the main window, 
    // and tell it to display our tetrisView
    JFrame frame = new JFrame(WINDOW_TITLE);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    // Here we set which component to view in our window
    frame.setContentPane(view);
    
    // Call these methods to actually display the window
    frame.pack();
    frame.setVisible(true);
  }
}
