package app;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.Random;

public class Main extends Application {

    private Stage stage;
    private int playerGold = 500;
    private Label goldLabel;

    // Tema Renkleri
    public final String RED = "#8b0000";
    public final String GOLD = "#FFD700";

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Conquistador");

        // Windows Logosu Ayarı
        try {
            stage.getIcons().add(new Image(getClass().getResourceAsStream("/images/logo.png")));
        } catch (Exception ignored) {}

        // OYUN ANA MENÜ İLE BAŞLAR
        showMainMenu();

        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }

    // ================= EKONOMİ YÖNETİMİ =================
    public int getPlayerGold() { return playerGold; }
    
    public void addGold(int amount) {
        playerGold += amount;
        if (goldLabel != null) goldLabel.setText("HAZİNE: " + playerGold + " ALTIN");
    }

    // ================= YARDIMCI METODLAR =================
    private Background createBackground() {
        Image bg = new Image(getClass().getResource("/images/loginimg.png").toExternalForm());
        return new Background(new BackgroundImage(
                bg, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER, new BackgroundSize(100, 100, true, true, false, true)
        ));
    }

    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(350); // Tüm butonlar aynı boyutta
        btn.setPrefHeight(60);
        btn.setStyle("-fx-background-color: " + RED + "; -fx-text-fill: " + GOLD + 
                     "; -fx-font-size: 22px; -fx-font-weight: bold; -fx-border-color: " + GOLD + 
                     "; -fx-border-width: 2px; -fx-cursor: hand;");
        
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #a50000; -fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold; -fx-border-color: white; -fx-border-width: 2px; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + RED + "; -fx-text-fill: " + GOLD + "; -fx-font-size: 22px; -fx-font-weight: bold; -fx-border-color: " + GOLD + "; -fx-border-width: 2px;"));
        
        return btn;
    }

    // ================= ANA MENÜ (SOLA YASLI) =================
    private void showMainMenu() {
        BorderPane root = new BorderPane();
        root.setBackground(createBackground());

        VBox leftPanel = new VBox(25);
        leftPanel.setAlignment(Pos.CENTER_LEFT);
        leftPanel.setPadding(new Insets(0, 0, 0, 80)); // Soldan boşluk
        leftPanel.setStyle("-fx-background-color: rgba(0,0,0,0.4);"); // Hafif gölge
        leftPanel.setPrefWidth(500);

        Button newGame = createStyledButton("YENİ OYUN");
        Button loadGame = createStyledButton("OYUNU YÜKLE");
        Button settings = createStyledButton("AYARLAR");
        Button exit = createStyledButton("ÇIKIŞ");

        newGame.setOnAction(e -> showLoginScene());
        exit.setOnAction(e -> stage.close());

        leftPanel.getChildren().addAll(newGame, loadGame, settings, exit);
        root.setLeft(leftPanel);

        updateScene(root);
    }

    // ================= GİRİŞ EKRANI =================
    private void showLoginScene() {
        StackPane root = new StackPane();
        root.setBackground(createBackground());

        VBox panel = new VBox(20);
        panel.setAlignment(Pos.CENTER);
        panel.setMaxWidth(400);
        panel.setStyle("-fx-background-color: rgba(0,0,0,0.85); -fx-padding: 50; -fx-background-radius: 20; -fx-border-color: " + GOLD + "; -fx-border-width: 3;");

        Label title = new Label("KOMUTAN KAYDI");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 28; -fx-font-weight: bold;");

        TextField user = new TextField();
        user.setPromptText("Kullanıcı Adı");
        user.setPrefHeight(45);

        PasswordField pass = new PasswordField();
        pass.setPromptText("Şifre");
        pass.setPrefHeight(45);

        Button startBtn = createStyledButton("FETİHE BAŞLA");
        startBtn.setPrefWidth(300);
        startBtn.setOnAction(e -> showGameScene());

        Button backBtn = new Button("GERİ DÖN");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-cursor: hand;");
        backBtn.setOnAction(e -> showMainMenu());

        panel.getChildren().addAll(title, user, pass, startBtn, backBtn);
        root.getChildren().add(panel);

        updateScene(root);
    }

    // ================= OYUN SAHNESİ =================
    private void showGameScene() {
        BorderPane root = new BorderPane();
        GridPane map = new GridPane();
        map.setAlignment(Pos.CENTER);

        String[] resPaths = {"grass", "forest", "mountain", "water"};
        Image[] textures = new Image[4];
        for (int i = 0; i < 4; i++) {
            textures[i] = new Image(getClass().getResource("/images/" + resPaths[i] + ".png").toExternalForm());
        }

        Random rnd = new Random();
        for (int r = 0; r < 20; r++) {
            for (int c = 0; c < 20; c++) {
                int idx = rnd.nextInt(4);
                GameTile tile = new GameTile(r, c, textures[idx], resPaths[idx], 64, this);
                map.add(tile, c, r);
            }
        }

        ScrollPane scroll = new ScrollPane(map);
        scroll.setPannable(true);
        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);
        scroll.setStyle("-fx-background: #000; -fx-background-color: transparent;");

        goldLabel = new Label("HAZİNE: " + playerGold + " ALTIN");
        goldLabel.setStyle("-fx-text-fill: " + GOLD + "; -fx-font-size: 26; -fx-font-weight: bold;");

        HBox topBar = new HBox(goldLabel);
        topBar.setAlignment(Pos.CENTER);
        topBar.setStyle("-fx-background-color: " + RED + "; -fx-padding: 15; -fx-border-color: " + GOLD + "; -fx-border-width: 0 0 4 0;");

        root.setTop(topBar);
        root.setCenter(scroll);

        updateScene(root);
    }

    private void updateScene(Pane root) {
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setFullScreen(true);
    }

    public static void main(String[] args) { launch(args); }
}