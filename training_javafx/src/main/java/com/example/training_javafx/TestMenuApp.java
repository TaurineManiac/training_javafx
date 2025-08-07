package com.example.training_javafx;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class TestMenuApp extends Application {

    private StackPane root;
    private WinMenu winMenu;
    private LoseMenu loseMenu;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        root = new StackPane();
        root.setStyle("-fx-background-color: #f0f0f0;");

        // Создаем тестовую кнопку для демонстрации
        Button testButton = new Button("Тест меню");
        testButton.setOnAction(e -> showTestMenu());
        //чо-то новый коммент для гита

        root.getChildren().add(testButton);

        // Инициализируем меню
        winMenu = new WinMenu(this::hideMenu, this::returnToMainMenu);
        loseMenu = new LoseMenu(this::hideMenu, this::returnToMainMenu);

        Scene scene = new Scene(root, 400, 400);
        primaryStage.setTitle("Тест меню");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showTestMenu() {
        // Для теста показываем меню победы
        // Можно заменить на loseMenu.show() для теста поражения
        winMenu.show(root);
    }

    private void hideMenu() {
        root.getChildren().removeIf(node -> node == winMenu.getView() || node == loseMenu.getView());
    }

    private void returnToMainMenu() {
        System.out.println("Возврат в главное меню");
        // Здесь будет логика возврата
    }

    // Класс меню победы
    public static class WinMenu {
        private final StackPane view;

        public WinMenu(Runnable onContinue, Runnable onMainMenu) {
            view = new StackPane();
            view.setStyle("-fx-background-color: rgba(0,0,0,0.5);");

            VBox content = new VBox(20);
            content.setAlignment(Pos.CENTER);
            content.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 10;");

            Label title = new Label("ПОБЕДА!");
            title.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #2ecc71;");

            Button continueBtn = new Button("Продолжить");
            continueBtn.setStyle("-fx-base: #2ecc71; -fx-text-fill: white;");
            continueBtn.setOnAction(e -> onContinue.run());

            Button menuBtn = new Button("Главное меню");
            menuBtn.setOnAction(e -> onMainMenu.run());

            content.getChildren().addAll(title, continueBtn, menuBtn);
            view.getChildren().add(content);
        }

        public void show(StackPane parent) {
            Platform.runLater(() -> {
                if (!parent.getChildren().contains(view)) {
                    parent.getChildren().add(view);
                }
            });
        }

        public StackPane getView() {
            return view;
        }
    }

    // Класс меню поражения
    public static class LoseMenu {
        private final StackPane view;

        public LoseMenu(Runnable onContinue, Runnable onMainMenu) {
            view = new StackPane();
            view.setStyle("-fx-background-color: rgba(0,0,0,0.5);");

            VBox content = new VBox(20);
            content.setAlignment(Pos.CENTER);
            content.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 10;");

            Label title = new Label("ПОРАЖЕНИЕ");
            title.setStyle("-fx-font-size: 24; -fx-font-weight: bold; -fx-text-fill: #e74c3c;");

            Button continueBtn = new Button("Попробовать снова");
            continueBtn.setStyle("-fx-base: #e74c3c; -fx-text-fill: white;");
            continueBtn.setOnAction(e -> onContinue.run());

            Button menuBtn = new Button("Главное меню");
            menuBtn.setOnAction(e -> onMainMenu.run());

            content.getChildren().addAll(title, continueBtn, menuBtn);
            view.getChildren().add(content);
        }

        public void show(StackPane parent) {
            Platform.runLater(() -> {
                if (!parent.getChildren().contains(view)) {
                    parent.getChildren().add(view);
                }
            });
        }

        public StackPane getView() {
            return view;
        }
    }
}