package no.uib.inf101.tetris.controller;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Timer;

import no.uib.inf101.tetris.midi.TetrisSong;
import no.uib.inf101.tetris.model.GameState;
import no.uib.inf101.tetris.view.TetrisView;

/**
 * Implements the KeyListener interface to handle keyboard input for 
 * controlling the game. It manages the game model, view, timer, 
 * and background music. It's responsible for initializing and 
 * controlling the game's components, responding to user input, 
 * updating the game state, and managing the game clock.
 */
public class TetrisController implements KeyListener {
  private ControllableTetrisModel model;
  private TetrisView tetrisView;
  private Timer timer;
  private TetrisSong song;

  /**
   * Manages user input and controls the game based on keyboard events.
   * 
   * @param model The ControllableTetrisModel representing the game model.
   * @param tetrisView The TetrisView representing the game view.
   */
  public TetrisController(ControllableTetrisModel model, TetrisView tetrisView) {
    this.model = model;
    this.tetrisView = tetrisView;
    this.timer = new Timer(getTimerDelay(), this::clockTick);
    this.song = new TetrisSong();

    timer.start();
    tetrisView.addKeyListener(this);
    tetrisView.setFocusable(true);
    song.run();
  }

  @Override
  public void keyTyped(KeyEvent e) {
  }

  @Override
  public void keyPressed(KeyEvent e) {
    if (model.getGameState() == GameState.WELCOME_SCREEN) {
      if (e.getKeyCode() == KeyEvent.VK_ENTER) {
        tetrisView.repaint();
        timer.restart();
        model.startGame();
      }
    }

    else if (model.getGameState() == GameState.ACTIVE_GAME) {
      tetrisView.updateScoreAndLevel(model.getScore(), model.calculateLevel());
      tetrisView.repaint();

      if (e.getKeyCode() == KeyEvent.VK_LEFT) {
        model.moveTetromino(0, -1);
        System.out.println("l");
      }
      else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
        model.moveTetromino(0, 1);
      }
      else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
        boolean moved = model.moveTetromino(1, 0);
        System.out.println("d");

        if (moved) {
          timer.restart();
        }
      }
      else if (e.getKeyCode() == KeyEvent.VK_UP) {
        model.rotateTetromino();
      }
      else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
        model.dropTetromino();
        timer.restart();
        
      }
      else if (e.getKeyCode() == KeyEvent.VK_P) {
        model.pauseGame();
      }
      tetrisView.repaint();
    }

    else if (model.getGameState() == GameState.PAUSE) {
      model.pauseGame();
    } 

    else if (model.getGameState() == GameState.GAME_OVER) {
      if (e.getKeyCode() == KeyEvent.VK_ENTER) {
        model.returnToWelcomeState();
      }
    }
    tetrisView.repaint();
  }

  @Override
  public void keyReleased(KeyEvent e) {
  } 

  private void clockTick(ActionEvent actionEvent) {
    if (model.getGameState() == GameState.ACTIVE_GAME) {
      model.clockTick();
      updateTimerDelay();
      tetrisView.repaint();
    }
  }

  private void updateTimerDelay() {
    int delay = getTimerDelay();
    timer.setDelay(delay);
    timer.setInitialDelay(delay);
  }

  private int getTimerDelay() {
    return model.getMilliseconds();
  }
}
