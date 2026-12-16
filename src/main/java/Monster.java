import zero.Actor;
import javafx.scene.image.Image;

public class Monster extends Actor {
    private final double speed = 390;

    public Monster(Image image, double x, double y) {
        super(image, x, y);
        setSize(150, 96);
    }

    public void steer(int direction, double seconds, double canvasWidth) {
        move(direction * speed * seconds, 0);
        double half = width() / 2;
        setPosition(Math.max(half, Math.min(x(), canvasWidth - half)), y());
    }
}

