package esi.atl.g43729.othello.view.introScreen;

import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * JavaFX : root of the introduction screen.
 *
 * @author Aydouni Chadi - 43729
 */
public class IntroRoot extends VBox {

    private final IntroMenu introMenu;
    private final IntroMainArea introMainArea;

    /**
     * Constructor of IntroRoot.
     */
    public IntroRoot() {
        // [Initialisation des enfants]
        introMenu = new IntroMenu();
        introMainArea = new IntroMainArea();

        // [Imbrication]
        this.getChildren().addAll(introMenu, introMainArea);
    }

    /**
     * Shows the main screen of the introduction.
     */
    public void showMainScreen() {
        introMainArea.showMainScreen();
    }

    /**
     * Shows the PVP selection screen.
     */
    public void showPVPSelection() {
        introMainArea.showPVPSelection();
    }

    /**
     * Shows the PVC selection screen.
     */
    public void showPVCSelection() {
        introMainArea.showPVCSelection();
    }

    /**
     * Getter of introMenu.
     *
     * @return the value of introMenu.
     */
    public IntroMenu getIntroMenu() {
        return introMenu;
    }

    /**
     * Getter of introMainArea.
     *
     * @return the value of introMainArea.
     */
    public IntroMainArea getIntroMainArea() {
        return introMainArea;
    }

    /**
     * Getter of PVPButton.
     *
     * @return the value of PVPButton.
     */
    public Button getPVPButton() {
        return introMainArea.getPVPButton();
    }

    /**
     * Getter of pvpPlayButton.
     *
     * @return the value of pvpPlayButton.
     */
    public Button getPvpPlayButton() {
        return introMainArea.getPvpPlayButton();
    }

    /**
     * Getter of PVCButton.
     *
     * @return the value of PVCButton.
     */
    public Button getPVCButton() {
        return introMainArea.getPVCButton();
    }

    /**
     * Getter of pvcPlayButton.
     *
     * @return the value of pvcPlayButton.
     */
    public Button getPvcPlayButton() {
        return introMainArea.getPvcPlayButton();
    }

    /**
     * Getter of returnButton.
     *
     * @return the value of returnButton.
     */
    public Button getReturnButton() {
        return introMainArea.getReturnButton();
    }

    /**
     * Getter of PlayerOneField.
     *
     * @return the value of PlayerOneField.
     */
    public TextField getPlayerOneField() {
        return introMainArea.getPlayerOneField();
    }

    /**
     * Getter of PlayerTwoField.
     *
     * @return the value of PlayerTwoField.
     */
    public TextField getPlayerTwoField() {
        return introMainArea.getPlayerTwoField();
    }

    /**
     * Getter of difficultyChoiceBox.
     *
     * @return the value of difficultyChoiceBox.
     */
    public ChoiceBox getDifficultyChoiceBox() {
        return introMainArea.getDifficultyChoiceBox();
    }

}
