package org.example.kursova_kg;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private static final int WIDTH = 400;
    private static final int HEIGHT = 450;
    private Canvas canvas;
    private GraphicsContext gc;
    private TextField iterationsField;
    private BarnsleyFern fern;

    @Override
    public void start(Stage primaryStage) {
        fern = new BarnsleyFern();

        canvas = new Canvas(WIDTH, HEIGHT);
        gc = canvas.getGraphicsContext2D();

        iterationsField = new TextField("100000");
        iterationsField.setPrefWidth(100);

        Button drawButton = new Button("Побудувати Папороть");
        drawButton.setOnAction(e -> drawFern());

        HBox controls = new HBox(10, new Label("Ітерацій:"), iterationsField, drawButton);
        controls.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(controls);
        root.setCenter(canvas);

        primaryStage.setTitle("Курсова робота");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();

        drawFern();
    }

    private void drawFern() {
        int iterations;
        try {
            iterations = Integer.parseInt(iterationsField.getText());
        } catch (NumberFormatException e) {
            System.err.println("Некоректна кількість ітерацій. Використовується 100000.");
            iterationsField.setText("100000");
            iterations = 100000;
        }

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, WIDTH, HEIGHT);

        gc.setFill(Color.GREEN.darker());

        fern = new BarnsleyFern();

        for (int i = 0; i < iterations; i++) {
            double[] point = fern.nextPoint();

            double px = (point[0] * 40.0) + 200.0;
            double py = HEIGHT - (point[1] * 45.0);

            if (px >= 0 && px < WIDTH && py >= 0 && py < HEIGHT) {
                gc.fillRect(px, py, 1, 1);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}