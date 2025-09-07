package esi.atl.g43729.othello.controller;

import esi.atl.g43729.othello.model.Game;
import esi.atl.g43729.othello.model.GameModel;
import esi.atl.g43729.othello.view.gameScreen.GameFX;
import esi.atl.g43729.othello.view.introScreen.IntroFX;
import javafx.stage.Stage;

/**
 * Manages the game dynamics.
 *
 * @author Aydouni Chadi - 43729
 */
public final class Controller {

    private final Stage stage;
    private GameModel game;
    private IntroFX introFX;
    private GameFX gameFX;
    private IntroductionController introductionController;
    private GameController gameController;

    /**
     * Constructor of Controller.
     */
    public Controller() {
        // [Initialisation du stage, le même pour tout le jeu]
        stage = new Stage();
        start();
    }

    /**
     * Starts a new game of Othello.
     */
    public void start() {
        // [Initialisation de la scène d'introduction]
        introFX = new IntroFX();
        introFX.getRoot().requestFocus();

        // [Intiailisation du jeu et de sa scène]
        gameFX = new GameFX();

        // [Modification du stage]
        stage.hide();
        stage.setTitle("Othello - version JavaFX");
        stage.setScene(introFX.getScene());
        resizeStageIntroduction();
        stage.show();

        // [Initialisation des sous-contrôleurs]
        introductionController = new IntroductionController(this);
        gameController = new GameController(this);

        // [Lancement du contrôleur d'introduction]
        introductionController.start();
    }

    /**
     * Initializes a new game.
     */
    public void newGame() {
        game = new Game();
    }

    /**
     * Resizes the window to fit the introduction screen.
     */
    public void resizeStageIntroduction() {
        stage.setHeight(270);
        stage.setWidth(500);
        stage.setMinHeight(270);
        stage.setMinWidth(500);
    }

    /**
     * Resizes the window to fit the selection screen.
     */
    public void resizeStageSelection() {
        stage.setHeight(330);
        stage.setWidth(500);
        stage.setMinHeight(330);
        stage.setMinWidth(500);
    }

    /**
     * Resizes the window to fit the game scene.
     */
    public void resizeStageGame() {
        stage.setHeight(750);
        stage.setWidth(1000);
        stage.setMinHeight(750);
        stage.setMinWidth(1000);
    }

    /**
     * Getter of stage.
     *
     * @return the value of stage.
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Getter of game.
     *
     * @return the value of game.
     */
    public GameModel getGame() {
        return game;
    }

    /**
     * Getter of IntroFX.
     *
     * @return the value of introFX.
     */
    public IntroFX getIntroFX() {
        return introFX;
    }

    /**
     * Getter of gameFX.
     *
     * @return the value of gameFX.
     */
    public GameFX getGameFX() {
        return gameFX;
    }

    /**
     * Getter of IntroductionController.
     *
     * @return the value of introductionController.
     */
    public IntroductionController getIntroductionController() {
        return introductionController;
    }

    /**
     * Getter of GameController.
     *
     * @return the value of gameController.
     */
    public GameController getGameController() {
        return gameController;
    }

}
