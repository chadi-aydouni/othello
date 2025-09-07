package esi.atl.g43729.othello.view.introScreen;

import javafx.event.ActionEvent;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;

/**
 * JavaFX : menu of the introduction scene.
 *
 * @author Aydouni Chadi - 43729
 */
public final class IntroMenu extends MenuBar {

    /**
     * Constructor of IntroMenu.
     */
    public IntroMenu() {
        Menu menuFile = new Menu("Fichier");
        MenuItem quit = new MenuItem("Quitter");
        quit.setOnAction((ActionEvent event) -> {
            System.exit(0);
        });
        menuFile.getItems().addAll(quit);
        this.getMenus().addAll(menuFile);
    }
}
