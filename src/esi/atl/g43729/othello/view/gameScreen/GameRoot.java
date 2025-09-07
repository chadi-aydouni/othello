package esi.atl.g43729.othello.view.gameScreen;

import esi.atl.g43729.othello.model.Player;
import esi.atl.g43729.othello.model.PlayerColor;
import esi.atl.g43729.othello.view.gameScreen.board.GameBoardRectangle;
import java.util.List;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * JavaFX : root of the game screen.
 *
 * @author Aydouni Chadi - 43729
 */
public final class GameRoot extends VBox {

    private final GameMenu gameMenu;
    private final HBox gameMainArea;
    private final GameLeftArea gameLeftArea;
    private final GameRightArea gameRightArea;

    private final Alert endingAlert;
    private Optional<ButtonType> endingResult;

    /**
     * Constructor of GameRoot.
     */
    public GameRoot() {
        // [Initialisation des enfants]
        this.gameMenu = new GameMenu();
        this.gameMainArea = new HBox();
        this.gameLeftArea = new GameLeftArea();
        this.gameRightArea = new GameRightArea();
        this.endingAlert = new Alert(AlertType.CONFIRMATION);

        // [Configuration des enfants]
        gameMainArea.setPadding(new Insets(10, 15, 0, 15));
        gameMainArea.setSpacing(20);

        //[Imbrication]
        this.gameMainArea.getChildren().addAll(gameLeftArea, gameRightArea);
        this.getChildren().addAll(gameMenu, gameMainArea);
    }

    /**
     * Getter of the newGame menu item.
     *
     * @return the value of the newGame menu item.
     */
    public MenuItem getNewGame() {
        return this.gameMenu.getNewGame();
    }

    /**
     * Getter of gameMenu.
     *
     * @return the value of gameMenu.
     */
    public GameMenu getGameMenu() {
        return gameMenu;
    }

    /**
     * Getter of mainArea.
     *
     * @return the value of mainArea.
     */
    public HBox getGameMainArea() {
        return gameMainArea;
    }

    /**
     * Getter of gameLeftArea.
     *
     * @return the value of gameLeftArea.
     */
    public GameLeftArea getGameLeftArea() {
        return gameLeftArea;
    }

    /**
     * Getter of gameRightArea.
     *
     * @return the value of gameRightArea.
     */
    public GameRightArea getGameRightArea() {
        return gameRightArea;
    }

    /**
     * Getter of gameBoardRectangle[][].
     *
     * @return the game board array.
     */
    public GameBoardRectangle[][] getGameBoardRectangle() {
        return gameLeftArea.getGameBoardRectangle();
    }

    /**
     * Getter of the abandon button.
     *
     * @return the value of the abandon button.
     */
    public Button getAbandonButton() {
        return gameLeftArea.getAbandonButton();
    }

    /**
     * Getter of the skip button.
     *
     * @return the value of the skip button.
     */
    public Button getSkipButton() {
        return gameLeftArea.getSkipButton();
    }

    /**
     * Getter of the retry button.
     *
     * @return the value of the retry button.
     */
    public Button getRetryButton() {
        return gameLeftArea.getRetryButton();
    }

    /**
     * Shows the appropriate ending to the winner(s) and returns their choice.
     *
     * @param winners a list of winners.
     * @param playerOneName first player name.
     * @param playerTwoName second player name.
     * @return true if they want to replay the game, false otherwise.
     */
    public boolean showEnding(List<Player> winners, String playerOneName, String playerTwoName) {
        endingAlert.setTitle("Fin de partie");

        if (winners.size() == 2) {
            endingAlert.setHeaderText("Félicitations aux deux joueurs !");
        } else {
            for (Player winner : winners) {
                if (winner.getColor() == PlayerColor.BLACK) {
                    endingAlert.setHeaderText("Félicitations à " + playerOneName + " !");
                } else if (winner.getColor() == PlayerColor.WHITE) {
                    endingAlert.setHeaderText("Félicitations à " + playerTwoName + " !");
                }
            }
        }

        endingAlert.setContentText("Souhaitez-vous recommencer une partie ?");
        ButtonType alertRetryButton = new ButtonType("Recommencer");
        ButtonType alertStopButton = new ButtonType("Quitter");

        endingAlert.getButtonTypes().setAll(alertRetryButton, alertStopButton);
        endingResult = endingAlert.showAndWait();

        return endingResult.get() == alertRetryButton;
    }

    /**
     * Shows the abandon ending to the winner(s) and returns their choice.
     *
     * @param current the player who abandoned.
     * @param playerOneName first player name.
     * @param playerTwoName second player name.
     * @return true if they want to replay the game, false otherwise.
     */
    public boolean showAbandonEnding(Player current, String playerOneName, String playerTwoName) {
        endingAlert.setTitle("Abandon de partie");

        if (current.getColor() == PlayerColor.BLACK) {
            endingAlert.setHeaderText("Félicitations à " + playerTwoName + " !");
        } else {
            endingAlert.setHeaderText("Félicitations à " + playerOneName + " !");
        }

        endingAlert.setContentText("Souhaitez-vous recommencer une partie ?");
        ButtonType alertRetryButton = new ButtonType("Recommencer");
        ButtonType alertStopButton = new ButtonType("Quitter");

        endingAlert.getButtonTypes().setAll(alertRetryButton, alertStopButton);
        endingResult = endingAlert.showAndWait();

        return endingResult.get() == alertRetryButton;
    }

}
