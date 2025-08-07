package com.example.training_javafx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.awt.*;

public class VisulizeCircle extends Application {
    @Override
    //Nodes(objects, shapes), pane, scene, stage
    public void start(Stage stage) throws Exception {
        Circle circle = new Circle(60);//это shape а внутри радиус,я могу его задать как тут так и внешне,след шаг
        circle.setRadius(50);//тут
        circle.setCenterX(100);// ну тут располоджение
        circle.setCenterY(100);//если кст мы не напишем его координаты самостоятельно, то он отправиться в верхней левый угол,
        // т.к. там координаты (0,0), можно сказать мы в 4й координатной оси,только координаты идут по модулю

        circle.setFill(Color.BLUE);//ваще тут встроенно можно изменить и как ргб(тут мы меняйем цвет внутренности круга)
        circle.setStroke(Color.RED);//её контур
        circle.setStrokeWidth(20);//ширина контура

        Color color = new Color(0, 1, 0, 0.5);//это цвет по ргб,но почему от 0 до 1?Видимо чтобы мозги трахать
        //тип просто нужно указывать в дробной части какой цвет,ебля крч, последний параметр кст это непрозрачность
        // ,1 не прозрач,0 прозрач

        Circle circle2 = new Circle(50);
        circle2.setCenterX(500);
        circle2.setCenterY(100);
        circle2.setFill(color);
        System.out.println("eprhngieogehroigerg");
        System.out.println("penis");
        Text text = new Text("Circle Blue-Red");//зачему что тут всегда размерность идёт от верхнего левого угла(0,0)
        Text text2 = new Text("Text with CSS");
        Text text3 = new Text("vision");
        Label label = new Label("Label");
        text.setX(20);
        text.setY(20);
        text2.setX(300);
        text2.setY(300);
        text3.setX(475);
        text3.setY(100);
        label.setLayoutX(400);
        label.setLayoutY(400);
//        System.out.println("какашке");
        //можно делать стили так,но можно и подключая css
        text.setFill(Color.PINK);//пусть т.(0,0) это т.О
        //              тут(пометка для вопроса)
        Font font = Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 23);//класс для смена стиля текста
        text.setFont(font);

        //вот так например:
        //и так далее суть в том чтобы в одну строку
        text2.setStyle(" -fx-font-weight: bold; -fx-font-size: 39px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 2, 0.5, 1, 1); "+
                " -fx-background-color: Red;-fx-background-radius: 5px;");

        text3.setStyle(" -fx-font-weight: bold; -fx-font-size: 15px;");
        //заметим что посление два не применились
        //но вот что хочется добавить,тут текст особо не нужен,т.к. чтобы использовать все фуцкнции css нужно подключать уже
        //компоненты которые поддерживают css напрямую,т.е. Label например

        label.setStyle("-fx-font-weight: bold; -fx-font-size: 39px; " +
                "-fx-background-color: red; -fx-background-radius: 5px;");





        //крч чтобы было более понятно Stage-земля,но на ней неудобно стоять,
        // поэтмоу мы создаём сцену,типо более на которое мы всё размещаем
        // а чтобы расставлять объектны как нам нужно,то нам нужен pane, он отвечает за то, как расположены объекты



        //одна большая пасхалка)
//        Circle circle2 = new Circle(60);
//        circle2.setCenterX(100);
//        circle2.setCenterY(100);
//        circle2.setFill(Color.rgb(255,223,196));
//        Circle circle3 = new Circle(60);
//        circle3.setCenterX(200);
//        circle3.setCenterY(100);
//        circle3.setFill(Color.rgb(255,223,196));
//        Circle circle4 = new Circle(60);
//        circle4.setCenterX(150);
//        circle4.setCenterY(125);
//        circle4.setFill(Color.rgb(255,223,196));
//        Circle circle5 = new Circle(60);
//        circle5.setCenterX(150);
//        circle5.setCenterY(425);
//        circle5.setFill(Color.rgb(255,192,203));
//        Rectangle rectangle = new Rectangle(120, 300);
//        rectangle.setX(90);
//        rectangle.setY(125);
//        rectangle.setFill(Color.rgb(255,223,196));

        Pane pane = new Pane();
        pane.getChildren().add(circle);
        pane.getChildren().add(text);
        pane.getChildren().add(text2);
        pane.getChildren().add(text3);
        pane.getChildren().add(label);
        pane.getChildren().add(circle2);
//        pane.getChildren().add(circle2);      это пасхалка
//        pane.getChildren().add(circle3);
//        pane.getChildren().add(circle4);
//        pane.getChildren().add(circle5);
//        pane.getChildren().add(rectangle);

        Scene scene = new Scene(pane,700,700);
        stage.setScene(scene);
        stage.show();
    }
    //подводя итог я поняд что тут может происходить наслоление объектов, что видно на примере пасхалки
    //крч по факту нам даже не нужен мэин,т.к. у нас открывается окошко при запуске программы




}
