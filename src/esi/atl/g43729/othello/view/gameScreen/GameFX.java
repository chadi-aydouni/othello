package esi.atl.g43729.othello.view.gameScreen;

import esi.atl.g43729.othello.model.dp.Observer;
import esi.atl.g43729.othello.model.GameModel;
import esi.atl.g43729.othello.model.Player;
import esi.atl.g43729.othello.view.gameScreen.board.GameBoardRectangle;
import java.util.List;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;

/**
 * JavaFX : game scene.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameFX implements Observer {

    private GameModel game;
    private String playerOneName;
    private String playerTwoName;

    private Scene scene;
    private GameRoot root;

    /**
     * Initializes the game scene.
     *
     * @param playerOneName first player name.
     * @param playerTwoName second player name.
     * @param game the current game.
     */
    public void initialize(String playerOneName, String playerTwoName, GameModel game) {
        if (game == null) {
            throw new IllegalArgumentException("Error : game is null.");
        }
        this.game = game;
        game.registerObserver(this);

        this.playerOneName = playerOneName;
        this.playerTwoName = playerTwoName;
        this.root = new GameRoot();
        this.scene = new Scene(root);
        update();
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
     * Getter of scene.
     *
     * @return the value of scene.
     */
    public Scene getScene() {
        return scene;
    }

    /**
     * Getter of root.
     *
     * @return the value of root.
     */
    public GameRoot getRoot() {
        return root;
    }

    /**
     * Getter of the newGame menu item.
     *
     * @return the value of the newGame menu item.
     */
    public MenuItem getNewGame() {
        return root.getNewGame();
    }

    /**
     * Getter of the abandon button.
     *
     * @return the value of the abandon button.
     */
    public Button getAbandonButton() {
        return root.getAbandonButton();
    }

    /**
     * Getter of the skip button.
     *
     * @return the value of the skip button.
     */
    public Button getSkipButton() {
        return root.getSkipButton();
    }

    /**
     * Getter of the retry button.
     *
     * @return the value of the retry button.
     */
    public Button getRetryButton() {
        return root.getRetryButton();
    }

    /**
     * Getter of gameBoardRectangle[][].
     *
     * @return the game board array.
     */
    public GameBoardRectangle[][] getGameBoardRectangle() {
        return root.getGameBoardRectangle();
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
        return root.showEnding(winners, playerOneName, playerTwoName);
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
        return root.showAbandonEnding(current, playerOneName, playerTwoName);
    }

    /**
     * Getter of playerOneName.
     *
     * @return the value of playerOneName.
     */
    public String getPlayerOneName() {
        return playerOneName;
    }

    /**
     * Getter of playerTwoname.
     *
     * @return the value of playerTwoName.
     */
    public String getPlayerTwoName() {
        return playerTwoName;
    }

    /**
     * Updates itself during the game.
     */
    @Override
    public void update() {
        root.getGameRightArea().update(game, playerOneName, playerTwoName);
        root.getGameLeftArea().update(game, playerOneName, playerTwoName);
    }

}
