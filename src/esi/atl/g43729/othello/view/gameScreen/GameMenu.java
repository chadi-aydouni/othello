package esi.atl.g43729.othello.view.gameScreen;

import javafx.event.ActionEvent;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

/**
 * JavaFX : game menu of the interface.
 *
 * @author Aydouni Chadi - 43729
 */
public final class GameMenu extends MenuBar {

    private final Menu menuFile;
    private final MenuItem quit;
    private final MenuItem newGame;

    /**
     * Constructor of GameMenu.
     */
    public GameMenu() {
        menuFile = new Menu("Fichier");
        quit = new MenuItem("Quitter");
        quit.setOnAction((ActionEvent event) -> {
            System.exit(0);
        });
        newGame = new MenuItem("Nouvelle partie");
        menuFile.getItems().addAll(quit, newGame);
        this.getMenus().addAll(menuFile);
    }

    /**
     * Getter of the newGame menuitem.
     *
     * @return the value of the newGame menuitem.
     */
    public MenuItem getNewGame() {
        return newGame;
    }

}
