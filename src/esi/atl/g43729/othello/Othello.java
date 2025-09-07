package esi.atl.g43729.othello;

import esi.atl.g43729.othello.controller.Controller;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Othello is a strategy board game for two players, played on an 8×8
 * uncheckered board.
 *
 * @author Aydouni Chadi - 43729
 */
public class Othello extends Application {

    /**
     * Instance of the game.
     *
     * @param args input arguments.
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Starts the application.
     *
     * @param primaryStage the primary stage of the application.
     */
    @Override
    public void start(Stage primaryStage) {
        // Initialisation du contrôleur 
        Controller ctrl = new Controller();

        // Application de la scène 
        primaryStage = ctrl.getStage();

        // Affichage
        primaryStage.show();
    }

}
