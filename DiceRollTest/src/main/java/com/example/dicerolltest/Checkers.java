package com.example.dicerolltest;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.input.MouseEvent;

public class Checkers extends Application {

    public static void main(String[] args){
        launch();
    }

    private Canvas canvas;

    private int selectedRow;
    private int selectedCol;
    private int selectedRow2;
    private int selectedCol2;

    public void start(Stage stage){
        selectedRow = -1;
        selectedRow2 = 0;
        canvas = new Canvas(400,400);
        draw();
        canvas.setOnMousePressed(e -> mousePressed(e));

        Pane root = new Pane(canvas);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Click Me!");
        stage.show();
    }

    private void draw(){
        int row;
        int col;
        int rowdiff;
        int coldiff;
        int x,y;
        GraphicsContext g = canvas.getGraphicsContext2D();
        for (row=0; row<8; row++){
            for (col=0; col<8; col++){
                x = col * 50;
                y = row * 50;
                if ((row % 2) == (col % 2)){
                    g.setFill(Color.RED);
                }
                else{
                    g.setFill(Color.BLACK);
                }
                g.fillRect(x, y, 50, 50);
            }
        }

        if (selectedRow >= 0){
            g.setStroke(Color.CYAN);
            g.setLineWidth(3);
            y = selectedRow * 50;
            x = selectedCol * 50;
            rowdiff = selectedRow2 - selectedRow + 1;
            coldiff = selectedCol2 - selectedCol + 1;
            System.out.println("row: " + selectedRow);
            System.out.println("col: " + selectedCol);
            System.out.println("row2: " + selectedRow2);
            System.out.println("col2: " + selectedCol2);
            System.out.println("rowdiff: " + rowdiff);
            System.out.println("coldiff: " + coldiff);
            System.out.println();
            if (selectedRow2 != 0) {
                g.strokeRect(x + 1.5, y + 1.5, 50 * coldiff - 3, 50 * rowdiff - 3);
            }
            else {
                g.strokeRect(x + 1.5, y + 1.5, -47, -47);
            }
        }
    }

    private void mousePressed(MouseEvent evt){
        if (evt.getButton() == MouseButton.PRIMARY) {
            int col = (int) (evt.getX() / 50);
            int row = (int) (evt.getY() / 50);
            if (selectedRow == row && selectedCol == col) {
                selectedRow = -1;
                selectedRow2 = -1;
            } else {



                selectedRow = row;
                selectedCol = col;
            }
            draw();
        }
        if (evt.getButton() == MouseButton.SECONDARY) {
            int col2 = (int) (evt.getX() / 50);
            int row2 = (int) (evt.getY() / 50);
            if (selectedRow2 == row2 && selectedCol2 == col2) {
                selectedRow = -1;
                selectedRow2 = -1;
            } else {


                if (row2 < selectedRow){

                    selectedRow = row2;
                }
                else {selectedRow2 = row2;}
                if (col2 < selectedCol){

                    selectedCol = col2;
                }
                else {selectedCol2 = col2;}


            }
            draw();
        }
    }

}
