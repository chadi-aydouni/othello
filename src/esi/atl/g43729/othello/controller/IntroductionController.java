package esi.atl.g43729.othello.controller;

import esi.atl.g43729.othello.model.opponents.*;
import java.util.Locale;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;

/**
 * Controller of the introduction part.
 *
 * @author Aydouni Chadi - 43729
 */
public class IntroductionController {

    private final Controller ctrl;

    /**
     * Constructor of the introduction controller.
     *
     * @param ctrl the main controller.
     */
    public IntroductionController(Controller ctrl) {
        this.ctrl = ctrl;
    }

    /**
     * Starts the introduction controller.
     */
    public void start() {

        // [Bouton de mode PVP]
        ctrl.getIntroFX().getPVPButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            ctrl.getIntroFX().showPVPSelection();
            ctrl.resizeStageSelection();
        });

        // [Bouton jouer en mode PVP]
        ctrl.getIntroFX().getPvpPlayButton().addEventHandler(ActionEvent.ACTION, new EventHandler<ActionEvent>() {

            /**
             * Handles the pvpPlayButton when an ActionEvent occurs.
             *
             * @param event an event.
             */
            @Override
            public void handle(ActionEvent event) {
                if (ctrl.getIntroFX().getPlayerOneField().getText().isEmpty() || ctrl.getIntroFX().getPlayerTwoField().getText().isEmpty()) {
                    errorHandler();
                } else {
                    String playerOneName = ctrl.getIntroFX().getPlayerOneField().getText();
                    String playerTwoName = ctrl.getIntroFX().getPlayerTwoField().getText();

                    // [Initialisation du jeu]
                    ctrl.newGame();
                    ctrl.getGame().initialize();
                    ctrl.getGame().start();

                    // [Initialisation de la scène]
                    ctrl.getGameFX().initialize(playerOneName, playerTwoName, ctrl.getGame());
                    ctrl.getGameFX().getRoot().requestFocus();

                    // [Initialisation du stage et lancement du contrôleur]
                    initializeGameStage();
                }
            }

            /**
             * Handles the error when the name fields are empty.
             */
            private void errorHandler() {
                Alert nameAlert = new Alert(Alert.AlertType.ERROR);
                nameAlert.setTitle("Erreur d'encodage");
                nameAlert.setHeaderText("Les champs ne sont pas complétés.");
                nameAlert.setContentText("Vous devez encoder le nom des deux joueurs.");
                nameAlert.showAndWait();
            }
        });

        // [Bouton de mode PVC]
        ctrl.getIntroFX().getPVCButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            ctrl.getIntroFX().showPVCSelection();
            ctrl.resizeStageSelection();
        });

        // [Bouton jouer en mode PVC]
        ctrl.getIntroFX().getPvcPlayButton().addEventHandler(ActionEvent.ACTION, new EventHandler<ActionEvent>() {

            /**
             * Handles the pvcPlayButton when an ActionEvent occurs.
             *
             * @param event an event.
             */
            @Override
            public void handle(ActionEvent event) {
                if (ctrl.getIntroFX().getPlayerOneField().getText().isEmpty()) {
                    errorHandler();
                } else {
                    // [Récupération et conversion des noms]
                    String strategyName = ctrl.getIntroFX().getDifficultyChoiceBox().getValue().toString().toLowerCase(Locale.ENGLISH);
                    ComputerStrategy strategy = stringToComputerStrategy(strategyName);

                    String playerOneName = ctrl.getIntroFX().getPlayerOneField().getText();
                    String playerTwoName = "CPU (" + strategyName + ")";

                    // [Initialisation du jeu]
                    ctrl.newGame();
                    ctrl.getGame().initialize(strategy);
                    ctrl.getGame().start();

                    // [Initialisation de la scène]
                    ctrl.getGameFX().initialize(playerOneName, playerTwoName, ctrl.getGame());
                    ctrl.getGameFX().getRoot().requestFocus();

                    // [Initialisation du stage et lancement du contrôleur]
                    initializeGameStage();
                }
            }

            /**
             * Handles the error when the name field is empty.
             */
            private void errorHandler() {
                Alert nameAlert = new Alert(Alert.AlertType.ERROR);
                nameAlert.setTitle("Erreur d'encodage");
                nameAlert.setHeaderText("Le champ n'est pas complété.");
                nameAlert.setContentText("Vous devez encoder le nom du premier joueur.");
                nameAlert.showAndWait();
            }

            /**
             * Generates the appropriate strategy according to the given string.
             *
             * @param strategyName the strategy name.
             * @return a computer strategy according to the given string.
             * @throws IllegalArgumentException if the string doesn't correspond
             * to any known computer strategy.
             */
            private ComputerStrategy stringToComputerStrategy(String strategyName) {
                switch (strategyName) {
                    case "aléatoire":
                        return new RandomStrategy();
                    case "optimal":
                        return new BestStrategy();
                    default:
                        throw new IllegalArgumentException("the string doesn't correspond to any known computer strategy.");
                }
            }
        }
        );

        // [Bouton retour]
        ctrl.getIntroFX().getReturnButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            ctrl.getIntroFX().showMainScreen();
            ctrl.resizeStageIntroduction();
        });
    }

    /**
     * Initializes the game stage and starts it.
     */
    private void initializeGameStage() {
        ctrl.getStage().hide();
        ctrl.getStage().setScene(ctrl.getGameFX().getScene());
        ctrl.resizeStageGame();
        ctrl.getStage().show();

        ctrl.getGameController().start();
    }

}
