package esi.atl.g43729.othello.view.gameScreen.board;

import esi.atl.g43729.othello.model.GameModel;
import esi.atl.g43729.othello.model.PlayerColor;
import esi.atl.g43729.othello.model.Position;
import javafx.geometry.Insets;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

/**
 * JavaFX : board of the current game.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameBoard extends GridPane {

    private final BackgroundFill bgf = new BackgroundFill(Color.rgb(23, 76, 102), CornerRadii.EMPTY, Insets.EMPTY);
    private GameBoardRectangle[][] gameBoardRectangle;

    /**
     * Constructor of GameBoard.
     */
    public GameBoard() {
        // [Configuration du gridPane]
        this.setBackground(new Background(bgf));
        this.setPadding(new Insets(10));
        this.setHgap(2);
        this.setVgap(2);
    }

    /**
     * Getter of gameBoardRectangle[][].
     *
     * @return the game board array.
     */
    public GameBoardRectangle[][] getGameBoardRectangle() {
        return gameBoardRectangle.clone();
    }

    /**
     * Updates itself during the game.
     *
     * @param game the current game.
     */
    public void update(GameModel game) {
        // [Initialisation]
        if (gameBoardRectangle == null) {
            gameBoardRectangle = new GameBoardRectangle[game.getBoardRowSize()][game.getBoardColumnSize()];
            for (int i = 0; i < game.getBoardRowSize(); i++) {
                for (int j = 0; j < game.getBoardColumnSize(); j++) {
                    this.gameBoardRectangle[i][j] = new GameBoardRectangle(new Position(i, j));
                    this.add(gameBoardRectangle[i][j], j, i);
                }
            }
        }

        // [Sinon, ajout de pièces]
        for (int i = 0; i < game.getBoardRowSize(); i++) {
            for (int j = 0; j < game.getBoardColumnSize(); j++) {
                GameBoardRectangle rectangle = gameBoardRectangle[i][j];
                if (game.getBoardSquares()[i][j].hasColor(PlayerColor.BLACK)) {
                    if (rectangle.isFree()) {
                        rectangle.setDisc(new GameBoardDisc(Color.BLACK));
                        this.add(rectangle.getDisc(), j, i);
                    } else if (rectangle.getDiscColor() == Color.WHITE) {
                        rectangle.flip();
                    }
                } else if (game.getBoardSquares()[i][j].hasColor(PlayerColor.WHITE)) {
                    if (rectangle.isFree()) {
                        rectangle.setDisc(new GameBoardDisc(Color.WHITE));
                        this.add(rectangle.getDisc(), j, i);
                    } else if (rectangle.getDiscColor() == Color.BLACK) {
                        rectangle.flip();
                    }
                }
            }
        }
    }

}
