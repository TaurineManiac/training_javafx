package com.example.training_javafx;

import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DifferentPane extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        //теперь про pane
        //есть вообще 70+ пэйнов, но вот основные: Pane, StackPane, HBox, VBox, FlowPane, GridPane, BorderPane

        //====================================================================================================
        //1.StackPane - перемещает объекты в центр автоматически, происходит наложение
        //2.HBox - ставит в порядке добавление, по горизонтали(Horizon)
        //3.VBox - ставит в порядке добавления, по вертикали(Vertical)
        //4.FlowPane - объединение HBox, VBox, но можно самому выбирать какую ориентацию нам выбрать
        //5.GridPane - ставит на узлы(тип для него это как шахматная доска), при добавлении можно указывать что и куда, происходит наложение
        //6. BorderPane - можно выбрать куда ставить(верх/низ/право/лево/центр), совмещает другие пэйны


        Circle circle = new Circle(50);
        Text text = new Text("Hello World");
        Rectangle rectangle = new Rectangle(50, 50);
        circle.setFill(Paint.valueOf("red"));
        rectangle.setFill(Paint.valueOf("blue"));



//=1================================================================================================
//        StackPane pane = new StackPane();
//        pane.getChildren().add(circle);
//        pane.getChildren().add(text);
//        pane.getChildren().add(rectangle);
//=2================================================================================================
//        HBox pane = new HBox();
//        pane.getChildren().add(circle);
//        pane.getChildren().add(text);
//        pane.getChildren().add(rectangle);
//=3================================================================================================
//        VBox pane = new VBox();
//        pane.getChildren().add(circle);
//        pane.getChildren().add(text);
//        pane.getChildren().add(rectangle);
//=4================================================================================================
//        FlowPane pane = new FlowPane(circle, text, rectangle);//можно кст добавлять сразу как передаваемый параметр
//        pane.setOrientation(Orientation.HORIZONTAL);
//=5================================================================================================
//        GridPane gridPane = new GridPane();
//        gridPane.add(rectangle, 0, 0);//фанфакт тут сначала y, потом х
//        gridPane.add(circle, 0, 1);
//        gridPane.add(text, 1 , 0);
//=6================================================================================================
        //крч сначала попробовал грибпэйн,но тут он не работает,предпологаю потому что он уже размещён по сетке,мб остальные будут рабоать
        HBox Hpane = new HBox();
      Hpane.getChildren().add(circle);
      Hpane.getChildren().add(text);
      Hpane.getChildren().add(rectangle);//крч это всё хуйня,это он нихуя не размещает,ваще не понимаю нахуй он тогда нужен если я 2 из 2х сука
        //патылсяч разметисть и не  вышло

        StackPane Spane = new StackPane();
        Spane.getChildren().add(circle);
        Spane.getChildren().add(rectangle);//хато этот хуй рабоает
        Spane.getChildren().add(text);

        BorderPane pane = new BorderPane();
        pane.setCenter(Spane);

        Scene scene = new Scene(pane,1000,1000);
        stage.setScene(scene);
        stage.setTitle("Different Pane");//можно догадаться, даёт название заголовку
        stage.show();

        //текст для проверки слияния

    }
}
