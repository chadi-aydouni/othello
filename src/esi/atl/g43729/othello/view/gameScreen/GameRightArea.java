package esi.atl.g43729.othello.view.gameScreen;

import esi.atl.g43729.othello.model.PlayerColor;
import esi.atl.g43729.othello.model.GameModel;
import esi.atl.g43729.othello.model.Move;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

/**
 * JavaFX : right area of the game scene.
 *
 * @author Aydouni Chadi - 43729
 */
public final class GameRightArea extends VBox {

    private HBox scoreArea;

    private GridPane firstPlayerScore;
    private Label playerOneName;
    private Label playerOneScore;

    private GridPane secondPlayerScore;
    private Label playerTwoName;
    private Label playerTwoScore;

    private TableView moveTable;

    private final Background scoreBackground = new Background(new BackgroundFill(Color.rgb(219, 219, 219), new CornerRadii(5), Insets.EMPTY));
    private final Border scoreBorder = new Border(new BorderStroke(Color.rgb(176, 176, 176), BorderStrokeStyle.SOLID, new CornerRadii(5), new BorderWidths(2)));

    /**
     * Constructor of GameRightArea.
     */
    public GameRightArea() {
        // [Initialisation du parent]
        this.setSpacing(10);

        // [Initialisation des enfants]
        initializeScoreArea();
        initializeFirstPlayerScore();
        initializeSecondPlayerScore();
        initializeMoveTable();

        // [Imbrication]
        scoreArea.getChildren().addAll(firstPlayerScore, secondPlayerScore);
        this.getChildren().addAll(scoreArea, moveTable);
    }

    /**
     * Initializes the score area of the interface.
     */
    private void initializeScoreArea() {
        scoreArea = new HBox();
        scoreArea.setSpacing(10);
        scoreArea.setPadding(new Insets(0, 5, 5, 5));
        scoreArea.setAlignment(Pos.CENTER);
    }

    /**
     * Initializes the first player score.
     *
     */
    private void initializeFirstPlayerScore() {
        // [Structure principale]
        firstPlayerScore = new GridPane();
        firstPlayerScore.setBackground(scoreBackground);
        firstPlayerScore.setBorder(scoreBorder);
        firstPlayerScore.setPadding(new Insets(10, 10, 10, 10));
        firstPlayerScore.setHgap(40);
        firstPlayerScore.setVgap(5);
        ColumnConstraints cc = new ColumnConstraints();
        cc.setHgrow(Priority.ALWAYS);
        firstPlayerScore.getColumnConstraints().addAll(new ColumnConstraints(60), cc, cc);

        // [Label de nom]
        Label nameLabel = new Label("Nom");
        nameLabel.setFont(new Font("Tahoma", 15));
        nameLabel.setPadding(new Insets(5, 0, 0, 5));
        firstPlayerScore.add(nameLabel, 0, 0);

        // [Label de pion]
        Label diskLabel = new Label("Pion");
        diskLabel.setFont(new Font("Tahoma", 15));
        firstPlayerScore.add(diskLabel, 1, 0);

        // [Label de score]
        Label scoreLabel = new Label("Score");
        scoreLabel.setFont(new Font("Tahoma", 15));
        nameLabel.setPadding(new Insets(0, 5, 0, 0));
        firstPlayerScore.add(scoreLabel, 2, 0);

        // [Nom du premier joueur]
        playerOneName = new Label();
        playerOneName.setFont(new Font("Tahoma", 12));
        firstPlayerScore.add(playerOneName, 0, 1);

        // [Pion noir]
        Circle playerOneCircle = new Circle(5, Color.BLACK);
        firstPlayerScore.add(playerOneCircle, 1, 1);

        // [Score du premier joueur]
        playerOneScore = new Label();
        firstPlayerScore.add(playerOneScore, 2, 1);

        // [Alignement]
        for (Node child : firstPlayerScore.getChildren()) {
            GridPane.setHalignment(child, HPos.CENTER);
            GridPane.setValignment(child, VPos.CENTER);
        }
    }

    /**
     * Initializes the second player score.
     *
     * @return a GridPane containing all information about the second player.
     *
     */
    private void initializeSecondPlayerScore() {
        // [Structure principale]
        secondPlayerScore = new GridPane();
        secondPlayerScore.setBackground(scoreBackground);
        secondPlayerScore.setBorder(scoreBorder);
        secondPlayerScore.setPadding(new Insets(10, 10, 10, 10));
        secondPlayerScore.setHgap(40);
        secondPlayerScore.setVgap(5);
        ColumnConstraints cc = new ColumnConstraints();
        cc.setHgrow(Priority.ALWAYS);
        secondPlayerScore.getColumnConstraints().addAll(new ColumnConstraints(60), cc, cc);

        // [Label de nom]
        Label nameLabel = new Label("Nom");
        nameLabel.setFont(new Font("Tahoma", 15));
        nameLabel.setPadding(new Insets(5, 0, 0, 5));
        secondPlayerScore.add(nameLabel, 0, 0);

        // [Label de pion]
        Label diskLabel = new Label("Pion");
        diskLabel.setFont(new Font("Tahoma", 15));
        secondPlayerScore.add(diskLabel, 1, 0);

        // [Label de score]
        Label scoreLabel = new Label("Score");
        scoreLabel.setFont(new Font("Tahoma", 15));
        nameLabel.setPadding(new Insets(0, 5, 0, 0));
        secondPlayerScore.add(scoreLabel, 2, 0);

        // [Nom du second joueur]
        playerTwoName = new Label();
        playerTwoName.setFont(new Font("Tahoma", 12));
        secondPlayerScore.add(playerTwoName, 0, 1);

        // [Pion blanc]
        Circle playerTwoCircle = new Circle(5, Color.WHITE);
        secondPlayerScore.add(playerTwoCircle, 1, 1);

        // [Score du premier joueur]
        playerTwoScore = new Label();
        secondPlayerScore.add(playerTwoScore, 2, 1);

        // [Alignement]
        for (Node child : secondPlayerScore.getChildren()) {
            GridPane.setHalignment(child, HPos.CENTER);
            GridPane.setValignment(child, VPos.CENTER);
        }
    }

    /**
     * Initializes the move table.
     */
    public void initializeMoveTable() {
        // [Table]
        moveTable = new TableView();
        moveTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        moveTable.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        moveTable.setSelectionModel(null);
        moveTable.setFixedCellSize(25);
        moveTable.setPrefHeight(550);

        // [Colonnes]
        TableColumn<Integer, GameViewMove> idColumn = new TableColumn<>("ID");
        idColumn.setStyle("-fx-alignment: CENTER;");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.setSortable(false);

        TableColumn<String, GameViewMove> nameColumn = new TableColumn<>("Nom");
        nameColumn.setStyle("-fx-alignment: CENTER;");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("playerName"));
        nameColumn.setSortable(false);

        TableColumn<String, GameViewMove> actionColumn = new TableColumn<>("Action");
        actionColumn.setStyle("-fx-alignment: CENTER;");
        actionColumn.setCellValueFactory(new PropertyValueFactory<>("action"));
        actionColumn.setSortable(false);

        TableColumn<String, GameViewMove> positionColumn = new TableColumn<>("Position");
        positionColumn.setStyle("-fx-alignment: CENTER;");
        positionColumn.setCellValueFactory(new PropertyValueFactory<>("position"));
        positionColumn.setSortable(false);

        TableColumn<Integer, GameViewMove> takenColumn = new TableColumn<>("Prises");
        takenColumn.setStyle("-fx-alignment: CENTER;");
        takenColumn.setCellValueFactory(new PropertyValueFactory<>("amountDiscs"));
        takenColumn.setSortable(false);

        // [Imbrication]
        moveTable.getColumns().addAll(idColumn, nameColumn, actionColumn, positionColumn, takenColumn);
    }

    /**
     * Updates itself during the game.
     *
     * @param game the current game.
     * @param playerOneName the first player name.
     * @param playerTwoName the second player name.
     */
    public void update(GameModel game, String playerOneName, String playerTwoName) {
        // [Score]
        this.playerOneName.setText(playerOneName);
        this.playerTwoName.setText(playerTwoName);
        this.playerOneScore.setText(Integer.toString(game.countDiscs(PlayerColor.BLACK)));
        this.playerTwoScore.setText(Integer.toString(game.countDiscs(PlayerColor.WHITE)));

        // [Tableau de coups] 
        this.moveTable.getItems().add(getLastMove(game));
        int size = moveTable.getItems().size();
        this.moveTable.scrollTo(size - 1);
    }

    /**
     * Gives the last move of the game.
     *
     * @param game the current game.
     * @return the last move.
     */
    private GameViewMove getLastMove(GameModel game) {
        int i = game.getGameMoves().size() - 1;
        String playerName;
        Move lastMove = game.getGameMoves().get(i);

        // [Vérification du nom de joueur]
        if (lastMove.getPlayer().getColor() == PlayerColor.BLACK) {
            playerName = playerOneName.getText();
        } else {
            playerName = playerTwoName.getText();
        }

        return new GameViewMove(i, playerName, lastMove);
    }

}
