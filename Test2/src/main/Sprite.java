 package main;

import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import java.util.List;

public class Sprite {
    private static final int FRAME_WIDTH = 48;
    private static final int FRAME_HEIGHT = 48;
    private static final int TILE_SIZE = 48;

    private ImageView spriteView;
    private SpriteDirection currentDirection = SpriteDirection.RIGHT;
    private SpriteAnimation animation;

    private Image upWalk = new Image("/images/U_Walk.png");
    private Image downWalk = new Image("/images/D_Walk.png");
    private Image leftWalk = new Image("/images/S_Walk.png");
    private Image rightWalk = new Image("/images/S_Walk.png");

    public Sprite(double startX, double startY) {
        spriteView = new ImageView(rightWalk);
        spriteView.setViewport(new Rectangle2D(0, 0, FRAME_WIDTH, FRAME_HEIGHT));
        spriteView.setTranslateX(startX);
        spriteView.setTranslateY(startY);

        animation = new SpriteAnimation(spriteView);
    }

    public void startAnimation() {
        animation.start();
    }

    public void movePath(List<SpriteDirection> path) {
        if (path.isEmpty()) return;

        SpriteDirection direction = path.remove(0);
        move(direction, () -> movePath(path));
    }

    private void move(SpriteDirection direction, Runnable onFinish) {
        TranslateTransition moveTransition = new TranslateTransition(Duration.seconds(0.5), spriteView);
        moveTransition.setInterpolator(Interpolator.LINEAR);

        switch (direction) {
            case RIGHT -> {
                spriteView.setImage(rightWalk);
                animation.setReverse(true);  // ให้เดินขวาเรนเดอร์จากหลังมาหน้า
                spriteView.setScaleX(-1);  // กลับด้านเมื่อเดินขวา
                moveTransition.setByX(TILE_SIZE);
            }
            case LEFT -> {
                spriteView.setImage(leftWalk);
                animation.setReverse(false);
                spriteView.setScaleX(1);  // ไม่มีการกลับด้านเมื่อเดินซ้าย
                moveTransition.setByX(-TILE_SIZE);
            }
            case UP -> {
                spriteView.setImage(upWalk);
                animation.setReverse(false);
                spriteView.setScaleX(1);  // ไม่มีการกลับด้านเมื่อเดินขึ้น
                moveTransition.setByY(-TILE_SIZE);
            }
            case DOWN -> {
                spriteView.setImage(downWalk);
                animation.setReverse(false);
                spriteView.setScaleX(1);  // ไม่มีการกลับด้านเมื่อเดินลง
                moveTransition.setByY(TILE_SIZE);
            }
        }

        moveTransition.setOnFinished(e -> onFinish.run());
        moveTransition.play();
    }

    public ImageView getSpriteView() {
        return spriteView;
    }
}
