package com.example.training_javafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;



public class CommonButton extends Application {
    private Circle circle;
    @Override
    public void start(Stage stage) throws Exception {
        circle = new Circle(50);
        circle.setFill(Color.PINK);
        StackPane stackPane1 = new StackPane();
        stackPane1.getChildren().add(circle);

        Button button = new Button("Click Me");
        StackPane stackPane2 = new StackPane();
        stackPane2.getChildren().add(button);
        button.setOnAction(new ButtonListener());//устанавливает обработчик событий (event handler)
        // для кнопки button, который будет вызываться при ее нажатии.

        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(stackPane1);
        borderPane.setTop(stackPane2);

        Scene scene = new Scene(borderPane, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Click Me");
        stage.show();



    }

    class ButtonListener implements EventHandler<ActionEvent> {
        @Override
        public void handle(ActionEvent actionEvent) {
            if(circle.getRadius() == 0) {
                circle.setRadius(50);
            }
            else{
                circle.setRadius(circle.getRadius() - 10);
            }
        }
    }
}
