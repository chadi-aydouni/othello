package esi.atl.g43729.othello.view.introScreen;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

/**
 * JavaFX : introduction scene of the game.
 *
 * @author Aydouni Chadi - 43729
 */
public class IntroFX {

    private final Scene scene;
    private final IntroRoot root;

    /**
     * Constructor of IntroFX.
     */
    public IntroFX() {
        root = new IntroRoot();
        scene = new Scene(root);
    }

    /**
     * Shows the main screen of the introduction.
     */
    public void showMainScreen() {
        root.showMainScreen();
    }

    /**
     * Shows the PVP selection screen.
     */
    public void showPVPSelection() {
        root.showPVPSelection();
    }

    /**
     * Shows the PVC selection screen.
     */
    public void showPVCSelection() {
        root.showPVCSelection();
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
    public IntroRoot getRoot() {
        return root;
    }

    /**
     * Getter of PVPButton.
     *
     * @return the value of PVPButton.
     */
    public Button getPVPButton() {
        return root.getPVPButton();
    }

    /**
     * Getter of pvpPlayButton.
     *
     * @return the value of pvpPlayButton.
     */
    public Button getPvpPlayButton() {
        return root.getPvpPlayButton();
    }

    /**
     * Getter of PVCButton.
     *
     * @return the value of PVCButton.
     */
    public Button getPVCButton() {
        return root.getPVCButton();
    }

    /**
     * Getter of pvcPlayButton.
     *
     * @return the value of pvcPlayButton.
     */
    public Button getPvcPlayButton() {
        return root.getPvcPlayButton();
    }

    /**
     * Getter of returnButton.
     *
     * @return the value of returnButton.
     */
    public Button getReturnButton() {
        return root.getReturnButton();
    }

    /**
     * Getter of PlayerOneField.
     *
     * @return the value of PlayerOneField.
     */
    public TextField getPlayerOneField() {
        return root.getPlayerOneField();
    }

    /**
     * Getter of PlayerTwoField.
     *
     * @return the value of PlayerTwoField.
     */
    public TextField getPlayerTwoField() {
        return root.getPlayerTwoField();
    }

    /**
     * Getter of difficultyChoiceBox.
     *
     * @return the value of difficultyChoiceBox.
     */
    public ChoiceBox getDifficultyChoiceBox() {
        return root.getDifficultyChoiceBox();
    }

}
