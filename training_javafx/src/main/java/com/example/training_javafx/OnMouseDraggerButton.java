package com.example.training_javafx;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OnMouseDraggerButton extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Pane pane = new Pane();
        Text text = new Text("Hello World");
        pane.getChildren().add(text);
        text.setX(200);
        text.setY(200);
        text.setFill(Color.BLACK);
        text.setOnMouseDragged(new EventHandler<MouseEvent>() {//крч тупо анонимный класс,создал новый объекьт и тут же написал
            // что он джелает


            @Override
            public void handle(MouseEvent mouseEvent) {
                text.setX(mouseEvent.getX());
                text.setY(mouseEvent.getY());
            }
        });

        //коммит фор девелоп
        Scene scene = new Scene(pane,400,400);
        stage.setScene(scene);
        stage.setTitle("On Mouse Dragger Button");
        stage.show();
    }
}
