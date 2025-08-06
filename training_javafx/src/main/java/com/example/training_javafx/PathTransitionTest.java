package com.example.training_javafx;

import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.util.Duration;

public class PathTransitionTest extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Image image = new Image(getClass().getResourceAsStream("/ventil.png"));//оно сработало только когда записал в ресурсес
        ImageView imageView = new ImageView(image);
        pane.getChildren().add(imageView);
        Line line = new Line(0,200,400,200);

        RotateTransition rotateTransition = new RotateTransition(Duration.millis(50), imageView); // Длительность 5 секунд
        //но крч рофл в том что я могу использовать время только из java ютил
        rotateTransition.setByAngle(360); // Полный оборот (360 градусов)
        rotateTransition.setCycleCount(RotateTransition.INDEFINITE); // Бесконечное повторение
        rotateTransition.setAutoReverse(false); // Не возвращать назад
        rotateTransition.play(); // Запускаем анимацию


        Scene scene = new Scene(pane, 800, 800);
        stage.setScene(scene);
        stage.setTitle("PathTransition");
        stage.show();




    }
}
