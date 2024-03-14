package no.uib.inf101.tetris.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import no.uib.inf101.tetris.model.GameState;
import no.uib.inf101.tetris.view.TetrisView;

public class TetrisController implements KeyListener {
  private ControllableTetrisModel model;
  private TetrisView tetrisView;

  public TetrisController(ControllableTetrisModel model, TetrisView tetrisView) {
    this.model = model;
    this.tetrisView = tetrisView;

    tetrisView.addKeyListener(this);
    tetrisView.setFocusable(true);
  }

  @Override
  public void keyTyped(KeyEvent e) {
  }

  @Override
  public void keyPressed(KeyEvent e) {
    if (model.getGameState() == GameState.ACTIVE_GAME) {
      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
        model.moveTetromino(0, -1);
        System.out.println("l");
      }
      else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
        model.moveTetromino(0, 1);
      }
      else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
        model.moveTetromino(1, 0);
        System.out.println("d");
      }
      else if (e.getKeyCode() == KeyEvent.VK_UP) {
        model.rotateTetromino();
      }
      else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
        model.dropTetromino();
      }
      
      tetrisView.repaint();
    }
    else if (model.getGameState() == GameState.GAME_OVER) {

    }
    tetrisView.repaint();
    
    
  }

  @Override
  public void keyReleased(KeyEvent e) {
  } 
}
