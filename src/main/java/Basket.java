import zero.Actor;
import zero.Color;

public class Basket extends Actor {
    private final double speed = 260;

    public Basket(double x, double y) {
        super(x, y);
        setSize(90, 30);
    }

    public void steer(int direction, double seconds, double canvasWidth) {
        move(direction * speed * seconds, 0);
        double half = width() / 2;
        setPosition(Math.max(half, Math.min(x(), canvasWidth - half)), y());
    }

    @Override public void draw() {
        fill(Color.rgb(176, 120, 60));
        rect(-width() / 2, -height() / 2, width(), height());
    }
}