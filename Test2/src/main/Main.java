package main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    private static final int TILE_SIZE = 48;
    private static final int GRID_COLUMNS = 12;
    private static final int GRID_ROWS = 8;

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setPrefSize(GRID_COLUMNS * TILE_SIZE, GRID_ROWS * TILE_SIZE);

        // สร้าง Grid
        for (int row = 0; row < GRID_ROWS; row++) {
            for (int col = 0; col < GRID_COLUMNS; col++) {
                Rectangle tile = new Rectangle(TILE_SIZE, TILE_SIZE);
                tile.setTranslateX(col * TILE_SIZE);
                tile.setTranslateY(row * TILE_SIZE);
                tile.setFill(Color.LIGHTGRAY);
                tile.setStroke(Color.BLACK);
                root.getChildren().add(tile);
            }
        }

        // เส้นทางการเดิน
        List<SpriteDirection> path = new ArrayList<>();
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.DOWN);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.UP);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.DOWN);
        path.add(SpriteDirection.RIGHT);
        path.add(SpriteDirection.DOWN);
        path.add(SpriteDirection.DOWN);
        path.add(SpriteDirection.LEFT);

        // สร้างศัตรู
        Sprite enemy = new Sprite(0, TILE_SIZE * 2);  // เริ่มที่แถว 2
        root.getChildren().add(enemy.getSpriteView());

        // เริ่มเดินตามเส้นทาง
        enemy.startAnimation();
        enemy.movePath(path);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Tower Defense Grid Movement");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
