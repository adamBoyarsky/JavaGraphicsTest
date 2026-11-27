package javafxdemo;
/**
 *
 * @author adamboyarsky
 */

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class JavaGraphicsTest extends Application {
    String currentBrush = "circle";
    int brushSize = 10;

    @Override 
    public void start(Stage stage){
        Canvas canvas = new Canvas(1000, 800);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.web("#000000"));

        List<Button> listOfBrushes = new ArrayList<>();
        createBrushes(listOfBrushes);
        List<Button> listOfColors = new ArrayList<>();
        createColorButtons(listOfColors, gc);
        List<Button> listOfSizes = new ArrayList<>();
        createSizeButtons(listOfSizes, gc);

        Button clearCanvas = new Button();
        clearCanvas.setText("Clear");

        HBox topRow = new HBox(clearCanvas);
        topRow.getChildren().addAll(listOfBrushes);
        topRow.getChildren().addAll(listOfSizes);
        HBox bottomRow = new HBox();
        bottomRow.getChildren().addAll(listOfColors);

        VBox vbox = new VBox(topRow, bottomRow);
        vbox.setStyle("-fx-background-color: #aaaaaa");
    
        canvas.setOnMouseClicked(event -> {
            Draw(gc, event);
        });

        canvas.setOnMouseDragged(event -> {
            Draw(gc, event);
        });

        clearCanvas.setOnAction(event -> {
            gc.clearRect(0, 0, 1000, 800);
        });

        BorderPane root = new BorderPane();
        root.setTop(vbox);
        root.setCenter(canvas);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    public void setBackgroundOfBrush(Button currentBrush, List<Button> listOfBrushes){
        for (Button brush : listOfBrushes){
                brush.setStyle("-fx-background-color: #eaeaea");
            }
            currentBrush.setStyle("-fx-background-color: #8bc3f0");
    }

    public void createBrushes(List<Button> listOfBrushes){
        Button circleBrush = new Button();
        circleBrush.setText("Circle");
        circleBrush.setOnMouseClicked(event -> {
            currentBrush = "circle";
            setBackgroundOfBrush(circleBrush, listOfBrushes);
        });
        listOfBrushes.add(circleBrush);

        Button squareBrush = new Button();
        squareBrush.setText("square");
        squareBrush.setOnMouseClicked(event -> {
            currentBrush = "square";
            setBackgroundOfBrush(squareBrush, listOfBrushes);

        });
        listOfBrushes.add(squareBrush);
    }

    public void createColorButtons(List<Button> listOfColorButtons, GraphicsContext gc){
        listOfColorButtons.add(newColorButton(gc, "#d93030"));
        listOfColorButtons.add(newColorButton(gc, "#133abb"));
        listOfColorButtons.add(newColorButton(gc, "#0f601c"));
        listOfColorButtons.add(newColorButton(gc, "#f5c447"));
        listOfColorButtons.add(newColorButton(gc, "#ffffff"));
        listOfColorButtons.add(newColorButton(gc, "#000000"));


    }

    public void createSizeButtons(List<Button> listOfSizes, GraphicsContext gc){
        listOfSizes.add(newSizeButton(10));
        listOfSizes.add(newSizeButton(20));
        listOfSizes.add(newSizeButton(50));
        listOfSizes.add(newSizeButton(100));
    }

    public Button newSizeButton(int size){
        Button sizeButton = new Button();
        sizeButton.setText(String.valueOf(size));
        sizeButton.setOnAction(event -> {
            brushSize = size;
        });

        return sizeButton;
    }

    public Button newColorButton(GraphicsContext gc, String colorHex){
        Button newColor = new Button();
        newColor.setText("                  ");
        newColor.setStyle("-fx-background-color: " + colorHex);
        newColor.setOnAction(event -> {
            SetCurrentColor(gc, colorHex);
        });

        return newColor;
    }

    public void Draw(GraphicsContext gc, MouseEvent event){
        double x = event.getX();
        double y = event.getY();

        if (currentBrush.equals("circle")){
            gc.fillOval(x - brushSize/2, y - brushSize/2, brushSize, brushSize);
        }
        else if (currentBrush.equals("square")){
            gc.fillRect(x - brushSize/2, y - brushSize/2, brushSize, brushSize);
        }
    }

    public void SetCurrentColor(GraphicsContext gc, String colorHex){
        gc.setFill(Color.web(colorHex));
    }
}