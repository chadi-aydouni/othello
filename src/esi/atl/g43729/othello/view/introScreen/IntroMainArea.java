package esi.atl.g43729.othello.view.introScreen;

import javafx.collections.FXCollections;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * JavaFX : main area of the introduction screen.
 *
 * @author Aydouni Chadi - 43729
 */
public final class IntroMainArea extends VBox {

    // [Titres]
    private Label introLabel;
    private Label introSubLabel;

    // [Zone principale]
    private GridPane mainArea;

    private Label playerOneLabel;
    private TextField playerOneField;
    private Label playerTwoLabel;
    private TextField playerTwoField;

    private Button pvpButton;
    private Button pvpPlayButton;
    private Button pvcButton;
    private Button pvcPlayButton;

    private Button returnButton;

    private ChoiceBox difficultyChoiceBox;
    private Label difficultyLabel;

    /**
     * Constructor of IntroMainArea.
     */
    public IntroMainArea() {
        // [Initialisation des éléments]
        initializeTitle();
        initializeMainArea();
        initializePlayersLabelsAndFields();
        initializeReturnButton();
        initializePVPElements();
        initializePVCElements();

        // [Alignement et imbrication]
        for (Node child : mainArea.getChildren()) {
            GridPane.setHalignment(child, HPos.CENTER);
            GridPane.setValignment(child, VPos.CENTER);
        }
        this.getChildren().addAll(introLabel, introSubLabel, mainArea);
        this.setAlignment(Pos.TOP_CENTER);

        // [Affichage]
        showMainScreen();
    }

    /**
     * Initializes the title.
     */
    private void initializeTitle() {
        introLabel = new Label("Othello");
        introLabel.setFont(new Font("Tahoma", 100));
        DropShadow shadow = new DropShadow();
        shadow.setOffsetY(3);
        shadow.setRadius(10);
        shadow.setColor(Color.rgb(0, 0, 0, 0.5));
        introLabel.setEffect(shadow);
        introLabel.setPadding(new Insets(5, 10, -20, 10));

        introSubLabel = new Label("Version JavaFX");
        introSubLabel.setFont(new Font("Tahoma", 20));
        introSubLabel.setPadding(new Insets(0, 0, 10, 0));
    }

    /**
     * Initializes the field area.
     */
    private void initializeMainArea() {
        mainArea = new GridPane();
        mainArea.setPadding(new Insets(5));
        mainArea.setAlignment(Pos.CENTER);
        mainArea.setGridLinesVisible(false);
        mainArea.setVgap(8);
        mainArea.setHgap(15);
    }

    /**
     * Initializes the players labels and fields.
     */
    private void initializePlayersLabelsAndFields() {
        playerOneLabel = new Label("Joueur 1");
        GridPane.setHalignment(playerOneLabel, HPos.CENTER);
        playerOneField = new TextField();
        playerOneField.setPrefColumnCount(16);
        playerOneField.setPromptText("Nom du joueur");
        playerOneField.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");

        playerTwoLabel = new Label("Joueur 2");
        GridPane.setHalignment(playerTwoLabel, HPos.CENTER);
        playerTwoField = new TextField();
        playerTwoField.setPrefColumnCount(16);
        playerTwoField.setPromptText("Nom du joueur");
        playerTwoField.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
    }

    /**
     * Initializes the return button.
     */
    private void initializeReturnButton() {
        returnButton = new Button("Retour");
        returnButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        returnButton.setPadding(new Insets(10, 40, 10, 40));
        returnButton.setMaxWidth(Double.MAX_VALUE);
    }

    /**
     * Initializes the PVP elements.
     */
    private void initializePVPElements() {
        pvpButton = new Button("Joueur contre joueur");
        pvpButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        pvpButton.setPadding(new Insets(10, 40, 10, 40));

        pvpPlayButton = new Button("Commencer la partie");
        pvpPlayButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        pvpPlayButton.setPadding(new Insets(10));
        pvpPlayButton.setMaxWidth(Double.MAX_VALUE);

    }

    /**
     * Initializes the PVC elements.
     */
    private void initializePVCElements() {
        pvcButton = new Button("Joueur contre ordinateur");
        pvcButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        pvcButton.setPadding(new Insets(10, 40, 10, 40));

        pvcPlayButton = new Button("Commencer la partie");
        pvcPlayButton.setStyle("-fx-focus-color: silver;-fx-faint-focus-color: transparent;");
        pvcPlayButton.setPadding(new Insets(10, 50, 10, 50));

        difficultyChoiceBox = new ChoiceBox();
        difficultyChoiceBox.setItems(FXCollections.observableArrayList("Aléatoire", "Optimal"));
        difficultyChoiceBox.getSelectionModel().selectFirst();
        GridPane.setHalignment(difficultyChoiceBox, HPos.CENTER);

        difficultyLabel = new Label("Stratégie de l'ordinateur");
        GridPane.setHalignment(difficultyLabel, HPos.CENTER);
    }

    /**
     * Shows the main screen of the introduction.
     */
    public void showMainScreen() {
        mainArea.getChildren().clear();
        mainArea.setVgap(8);
        mainArea.setHgap(15);
        mainArea.add(pvpButton, 0, 0);
        mainArea.add(pvcButton, 1, 0);
    }

    /**
     * Shows the PVP selection screen.
     */
    public void showPVPSelection() {
        mainArea.getChildren().clear();
        mainArea.setVgap(8);
        mainArea.setHgap(35);
        mainArea.add(playerOneLabel, 0, 0);
        mainArea.add(playerTwoLabel, 1, 0);
        mainArea.add(playerOneField, 0, 1);
        mainArea.add(playerTwoField, 1, 1);
        mainArea.add(returnButton, 0, 2, 1, 1);
        mainArea.add(pvpPlayButton, 1, 2, 1, 1);
    }

    /**
     * Shows the PVC selection screen.
     */
    public void showPVCSelection() {
        mainArea.getChildren().clear();
        mainArea.setVgap(8);
        mainArea.setHgap(35);
        mainArea.add(playerOneLabel, 0, 0);
        mainArea.add(playerOneField, 0, 1);
        mainArea.add(difficultyLabel, 1, 0);
        mainArea.add(difficultyChoiceBox, 1, 1);
        mainArea.add(returnButton, 0, 2, 1, 1);
        mainArea.add(pvcPlayButton, 1, 2, 1, 1);
    }

    /**
     * Getter of pvpButton.
     *
     * @return the value of PVPButton.
     */
    public Button getPVPButton() {
        return pvpButton;
    }

    /**
     * Getter of pvcButton.
     *
     * @return the value of PVCButton.
     */
    public Button getPVCButton() {
        return pvcButton;
    }

    /**
     * Getter of pvpPlayButton.
     *
     * @return the value of pvpPlayButton.
     */
    public Button getPvpPlayButton() {
        return pvpPlayButton;
    }

    /**
     * Getter of pvcPlayButton.
     *
     * @return the value of pvcPlayButton.
     */
    public Button getPvcPlayButton() {
        return pvcPlayButton;
    }

    /**
     * Getter of returnButton.
     *
     * @return the value of returnButton.
     */
    public Button getReturnButton() {
        return returnButton;
    }

    /**
     * Getter of PlayerOneField.
     *
     * @return the value of PlayerOneField.
     */
    public TextField getPlayerOneField() {
        return playerOneField;
    }

    /**
     * Getter of PlayerTwoField.
     *
     * @return the value of PlayerTwoField.
     */
    public TextField getPlayerTwoField() {
        return playerTwoField;
    }

    /**
     * Getter of difficultyChoiceBox.
     *
     * @return the value of difficultyChoiceBox.
     */
    public ChoiceBox getDifficultyChoiceBox() {
        return difficultyChoiceBox;
    }

}
