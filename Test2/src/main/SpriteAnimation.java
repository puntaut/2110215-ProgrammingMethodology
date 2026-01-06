package main;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class SpriteAnimation {
    private static final int FRAME_WIDTH = 48;
    private static final int FRAME_HEIGHT = 48;
    private static final int FRAME_COUNT = 6;
    private Timeline timeline;
    private boolean reverse = false; // ใช้สำหรับการเดินขวาแบบย้อนกลับ

    public SpriteAnimation(ImageView spriteView) {
        timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);

        for (int i = 0; i < FRAME_COUNT; i++) {
            final int frameIndex = i;
            KeyFrame keyFrame = new KeyFrame(Duration.seconds(i * 0.1), e -> {
                // สลับเฟรมโดยใช้ reverse ถ้าทิศทางเดินขวา
                int index = reverse ? (FRAME_COUNT - 1 - frameIndex) : frameIndex;
                spriteView.setViewport(new Rectangle2D(index * FRAME_WIDTH, 0, FRAME_WIDTH, FRAME_HEIGHT));
            });
            timeline.getKeyFrames().add(keyFrame);
        }
    }

    public void start() {
        timeline.play();
    }

    public void stop() {
        timeline.stop();
    }

    public void setReverse(boolean reverse) {
        this.reverse = reverse;  // เปลี่ยนการเรนเดอร์เป็นหลังมาหน้า
    }
}
