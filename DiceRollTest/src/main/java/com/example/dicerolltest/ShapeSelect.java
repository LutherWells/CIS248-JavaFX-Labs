package com.example.dicerolltest;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.MouseButton;

public class ShapeSelect extends Application{

    public static void main(String[] args){
        launch();
    }

    private Canvas canvas;
    private int xb = 10;
    private int yb = 10;
    private int xr = 40;
    private int yr = 40;
    private int dragging = 0;
    //0 - nothing is dragged, 1 - blue is dragged, 2 - red is dragged
    private int mx = 0;
    private int my = 0;
    int startx = 0;
    int starty = 0;

    public void start(Stage stage){
        canvas = new Canvas(200, 200);
        draw();
        canvas.setOnMousePressed(e -> mouseDragStart(e));
        canvas.setOnMouseReleased(e -> mouseDragEnd(e));

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Click Me!");
        stage.show();
    }

    private void draw(){
        GraphicsContext g = canvas.getGraphicsContext2D();
        g.setFill(Color.WHITE);
        g.fillRect(0,0, canvas.getWidth(), canvas.getHeight());
        g.setFill(Color.BLUE);
        g.fillRect(xb, yb, 20, 20);
        g.setFill(Color.RED);
        g.fillRect(xr, yr, 20, 20);

    }

    private void mouseDragStart(MouseEvent evt){
        if ((evt.getX() >= xb && evt.getX() <= xb + 20) && (evt.getY() >= yb && evt.getY() <= yb + 20)){
            dragging = 1;
            mx = (int) evt.getX();
            my = (int) evt.getY();
            startx = xb;
            starty = yb;
            System.out.println("Clicking blue!");
        }
        if ((evt.getX() >= xr && evt.getX() <= xr + 20) && (evt.getY() >= yr && evt.getY() <= yr + 20)){
            dragging = 2;
            mx = (int) evt.getX();
            my = (int) evt.getY();
            startx = xr;
            starty = yr;
            System.out.println("Clicking red!");
        }
        else {dragging = 0;}

        while (dragging == 1){
            xb = startx + ((int) evt.getX() - mx);
            yb = starty + ((int) evt.getY() - my);
            System.out.println("Dragging blue");
            draw();
        }
        while (dragging == 2){
            xr = startx + ((int) evt.getX() - mx);
            yr = starty + ((int) evt.getY() - my);
            System.out.println("Dragging red");
            draw();
        }
    }
    private void mouseDragEnd(MouseEvent evt){
        dragging = 0;
        System.out.println("Drag Ended!");
        System.out.println("xb: " + xb);
        System.out.println("yb: " + yb);
    }







}
