package app;

import javafx.animation.PauseTransition;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class GameTile extends StackPane {

    private final int row;
    private final int col;
    private final String terrainType;
    private final Main gameMain;

    private boolean hasBuilding = false;
    private boolean isConstructing = false;

    private final Rectangle rect;

    public GameTile(int row, int col, Image texture, String terrainType, int tileSize, Main main) {

        this.row = row;
        this.col = col;
        this.terrainType = terrainType;
        this.gameMain = main;

        rect = new Rectangle(tileSize, tileSize);
        rect.setFill(new ImagePattern(texture));
        rect.setStroke(Color.rgb(0, 0, 0, 0.4));
        rect.setStrokeWidth(1);

        getChildren().add(rect);

        // Hover efekti
        setOnMouseEntered(e -> rect.setOpacity(0.85));
        setOnMouseExited(e -> rect.setOpacity(1.0));

        // Sağ tık menü
        setOnMouseClicked(e -> {
            if (e.getButton() == javafx.scene.input.MouseButton.SECONDARY) {
                showContextMenu(e.getScreenX(), e.getScreenY());
            }
        });
    }

    private void showContextMenu(double x, double y) {

        ContextMenu menu = new ContextMenu();
        menu.setStyle("-fx-background-color: #2c3e50; -fx-border-color: #FFD700;");

        MenuItem info = new MenuItem(
                "Arazi: " + terrainType.toUpperCase() +
                " [" + row + "," + col + "]"
        );

        if (terrainType.equals("grass") && !hasBuilding && !isConstructing) {
            MenuItem build = new MenuItem("Kışla İnşa Et (100 Altın)");
            build.setOnAction(e -> startConstruction());
            menu.getItems().add(build);
        }

        menu.getItems().add(info);
        menu.show(this, x, y);
    }

    private void startConstruction() {

        if (gameMain.getPlayerGold() < 100) return;

        gameMain.addGold(-100);
        isConstructing = true;

        rect.setStroke(Color.GOLD);
        rect.setStrokeWidth(3);

        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        delay.setOnFinished(e -> {
            isConstructing = false;
            hasBuilding = true;
            finishConstruction();
        });
        delay.play();
    }

    private void finishConstruction() {

        rect.setStroke(Color.DARKRED);
        rect.setStrokeWidth(4);
        rect.setArcWidth(15);
        rect.setArcHeight(15);

        // İstersen burada bina PNG'si koyabilirsin
        // rect.setFill(new ImagePattern(new Image(...)));
    }
}