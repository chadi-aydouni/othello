package esi.atl.g43729.othello.controller;

import esi.atl.g43729.othello.model.dp.Observer;
import esi.atl.g43729.othello.model.PlayerColor;
import esi.atl.g43729.othello.model.Position;
import esi.atl.g43729.othello.view.gameScreen.board.GameBoardRectangle;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;

/**
 * Controller of the game part.
 *
 * @author Aydouni Chadi - 43729
 */
public class GameController implements Observer {

    private final Controller ctrl;

    /**
     * Constructor of the game controller.
     *
     * @param ctrl the main controller.
     */
    public GameController(Controller ctrl) {
        this.ctrl = ctrl;
    }

    /**
     * Starts the game controller.
     */
    public void start() {
        // [Enregistrement en tant qu'observateur]
        if (ctrl.getGame() == null) {
            throw new IllegalArgumentException("Error : game is null.");
        }
        ctrl.getGame().registerObserver(this);

        // [Menu : nouvelle partie]
        ctrl.getGameFX().getNewGame().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            ctrl.start();
        });

        // [Jeu : boutons abandonner, passer et recommencer]
        ctrl.getGameFX().getAbandonButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            boolean retry = ctrl.getGameFX().showAbandonEnding(ctrl.getGame().getCurrent(), ctrl.getGameFX().getPlayerOneName(), ctrl.getGameFX().getPlayerTwoName());
            finalAnswerCheck(retry);
        });

        ctrl.getGameFX().getSkipButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            ctrl.getGame().skipTurn();
        });

        ctrl.getGameFX().getRetryButton().addEventHandler(ActionEvent.ACTION, (ActionEvent event) -> {
            finalAnswerCheck(true);
        });

        //  [Plateau : rectangles]
        for (int i = 0; i < ctrl.getGame().getBoardRowSize(); i++) {
            for (int j = 0; j < ctrl.getGame().getBoardColumnSize(); j++) {
                GameBoardRectangle rectangle = ctrl.getGameFX().getGameBoardRectangle()[i][j];

                // [Cliquer sur un rectangle]
                rectangle.addEventHandler(MouseEvent.MOUSE_CLICKED, (MouseEvent event) -> {
                    if (!ctrl.getGame().isVsComputer() || ctrl.getGame().getCurrent().getColor() != PlayerColor.WHITE) {
                        try {
                            ctrl.getGame().play(rectangle.getPosition());
                            rectangle.setDefaultSkin();
                        } catch (Exception e) {
                            System.out.println("Mouvement impossible");
                        }
                    }
                });

                // [Passer sa souris sur un rectangle]
                rectangle.addEventHandler(MouseEvent.MOUSE_ENTERED, (MouseEvent event) -> {
                    if (!ctrl.getGame().isVsComputer() || ctrl.getGame().getCurrent().getColor() != PlayerColor.WHITE) {
                        Position rectanglePosition = rectangle.getPosition();
                        if (ctrl.getGame().isNextToExistingDisc(rectanglePosition) && ctrl.getGame().getBoard().isFree(rectanglePosition)) {
                            List<Position> flippablePositions = ctrl.getGame().checkPosition(rectanglePosition, ctrl.getGame().getCurrent());
                            if (flippablePositions.isEmpty()) {
                                rectangle.setIllegalSkin();
                            } else {
                                rectangle.setLegalSkin();
                            }
                        }
                    }
                });

                // [Quitter le rectangle]
                rectangle.addEventHandler(MouseEvent.MOUSE_EXITED, (MouseEvent event) -> {
                    rectangle.setDefaultSkin();
                });
            }
        }

    }

    /**
     * Updates the controller when the game is over.
     */
    @Override
    public void update() {
        if (ctrl.getGame().isOver()) {
            boolean retry = ctrl.getGameFX().showEnding(ctrl.getGame().getWinners(), ctrl.getGameFX().getPlayerOneName(), ctrl.getGameFX().getPlayerTwoName());
            finalAnswerCheck(retry);
        }
    }

    /**
     * Acts accordingly to the final screen answer.
     *
     * @param retry true if the players want to retry, false otherwise.
     */
    public void finalAnswerCheck(boolean retry) {
        if (retry) {
            if (ctrl.getGame().isVsComputer()) {
                ctrl.getIntroFX().getPvcPlayButton().fire();
            } else {
                ctrl.getIntroFX().getPvpPlayButton().fire();
            }
        } else {
            ctrl.start();
        }
    }

}
