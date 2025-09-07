package esi.atl.g43729.othello.view.gameScreen;

import esi.atl.g43729.othello.model.GameModel;
import esi.atl.g43729.othello.model.PlayerColor;
import esi.atl.g43729.othello.view.gameScreen.board.GameBoard;
import esi.atl.g43729.othello.view.gameScreen.board.GameBoardRectangle;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

/**
 * JavaFX : left area of the game scene.
 *
 * @author Aydouni Chadi - 43729
 */
public final class GameLeftArea extends VBox {

    private GameBoard gameBoard;

    private Separator HSeparator1;
    private Separator HSeparator2;

    private Label turnOfLabel;
    private HBox currentPlayerBox;
    private Label currentPlayerLabel;
    private Circle currentPlayerCircle;

    private ProgressBar progressBar;
    private Label progressBarLabel;

    private ProgressIndicator progressIndicator;
    private Label progressIndicatorLabel;

    private HBox buttonBox;
    private Button abandonButton;
    private Button skipButton;
    private Button retryButton;

    /**
     * Constructor of GameLeftArea.
     */
    public GameLeftArea() {
        // [Initialisation du parent]
        this.setAlignment(Pos.CENTER);

        // [Initialisation des enfants]
        initializeGameBoard();
        initializeCurrentPlayerBox();
        initializeProgressBar();
        initializeProgressIndicator();
        initializeButtonBox();
        initializeSeparators();

        // [Imbrication]
        this.getChildren().addAll(gameBoard, turnOfLabel, currentPlayerBox, HSeparator1, progressBarLabel, progressBar, HSeparator2, progressIndicatorLabel, progressIndicator, buttonBox);
    }

    /**
     * Initializes the game board.
     */
    private void initializeGameBoard() {
        gameBoard = new GameBoard();
    }

    /**
     * Initializes the current player box.
     */
    private void initializeCurrentPlayerBox() {
        currentPlayerBox = new HBox();
        currentPlayerBox.setAlignment(Pos.CENTER);
        currentPlayerBox.setSpacing(2);

        turnOfLabel = new Label("Tour de...");
        turnOfLabel.setStyle("-fx-font-weight: bold");
        turnOfLabel.setFont(new Font("Tahoma", 15));
        turnOfLabel.setPadding(new Insets(5, 5, 0, 5));

        currentPlayerLabel = new Label();
        currentPlayerLabel.setFont(new Font("Tahoma", 15));
        currentPlayerLabel.setPadding(new Insets(5));

        currentPlayerCircle = new Circle(5);
        currentPlayerCircle.setStroke(Color.SILVER);
        currentPlayerBox.getChildren().addAll(currentPlayerLabel, currentPlayerCircle);
    }

    /**
     * Initializes the progress bar and label.
     */
    private void initializeProgressBar() {
        progressBarLabel = new Label("Domination de la partie");
        progressBarLabel.setFont(new Font("Tahoma", 15));
        progressBarLabel.setStyle("-fx-font-weight: bold");
        progressBarLabel.setPadding(new Insets(5));

        progressBar = new ProgressBar();
        progressBar.setStyle("-fx-accent: black;");
        progressBar.setPadding(new Insets(5));
        progressBar.setMinWidth(300);
    }

    /**
     * Initializes the progress indicator.
     */
    private void initializeProgressIndicator() {
        progressIndicatorLabel = new Label("Plateau rempli à...");
        progressIndicatorLabel.setFont(new Font("Tahoma", 15));
        progressIndicatorLabel.setStyle("-fx-font-weight: bold");
        progressIndicatorLabel.setPadding(new Insets(5));

        progressIndicator = new ProgressIndicator();
        progressIndicator.setStyle("-fx-accent: black;");
        progressIndicator.setMaxSize(50, USE_PREF_SIZE);
        progressIndicator.setPadding(new Insets(5));
    }

    /**
     * Initializes the button box.
     */
    private void initializeButtonBox() {
        buttonBox = new HBox();
        buttonBox.setSpacing(5);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(5));

        abandonButton = new Button("Abandonner");
        abandonButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");

        skipButton = new Button("Passer");
        skipButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");

        retryButton = new Button("Recommencer");
        retryButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");

        buttonBox.getChildren().addAll(abandonButton, skipButton, retryButton);
    }

    /**
     * Initializes the separators.
     */
    private void initializeSeparators() {
        HSeparator1 = new Separator();
        HSeparator1.setOrientation(Orientation.HORIZONTAL);

        HSeparator2 = new Separator();
        HSeparator2.setOrientation(Orientation.HORIZONTAL);
    }

    /**
     * Getter of gameBoardRectangle[][].
     *
     * @return the game board array.
     */
    public GameBoardRectangle[][] getGameBoardRectangle() {
        return gameBoard.getGameBoardRectangle();
    }

    /**
     * Getter of the abandon button.
     *
     * @return the value of the abandon button.
     */
    public Button getAbandonButton() {
        return abandonButton;
    }

    /**
     * Getter of the skip button.
     *
     * @return the value of the skip button.
     */
    public Button getSkipButton() {
        return skipButton;
    }

    /**
     * Getter of the retry button.
     *
     * @return the value of the retry button.
     */
    public Button getRetryButton() {
        return retryButton;
    }

    /**
     * Updates itself during the game.
     *
     * @param game the current game.
     * @param playerOneName first player name.
     * @param playerTwoName second player name.
     */
    public void update(GameModel game, String playerOneName, String playerTwoName) {
        // [Mise à jour du plateau]
        gameBoard.update(game);

        // [Mise à jour du label de joueur courant]
        if (game.getCurrent().getColor() == PlayerColor.BLACK) {
            if (playerOneName.length() > 15) {
                currentPlayerLabel.setText(playerOneName.substring(0, 15) + "...");
            } else {
                currentPlayerLabel.setText(playerOneName);
            }
            currentPlayerCircle.setFill(Color.BLACK);
        } else if (game.getCurrent().getColor() == PlayerColor.WHITE) {
            if (playerTwoName.length() > 15) {
                currentPlayerLabel.setText(playerTwoName.substring(0, 15) + "...");
            } else {
                currentPlayerLabel.setText(playerTwoName);
            }
            currentPlayerCircle.setFill(Color.WHITE);
        }

        // [Mise à jour de la barre et de l'indicateur de progression]
        int totalDisks = game.countDiscs(PlayerColor.BLACK) + game.countDiscs(PlayerColor.WHITE);
        double score = (double) game.countDiscs(PlayerColor.BLACK) / totalDisks;
        progressBar.setProgress(score);

        double progress = (double) totalDisks / (game.getBoardColumnSize() * game.getBoardRowSize());
        progressIndicator.setProgress(progress);
    }

}
