import zero.Color;
import zero.GameApp;
import zero.Key;

public class Main extends GameApp {
    private Basket basket;
    private Food food;

    @Override public void settings() {
        size(640, 400);
    }

    @Override public void setup() {
        basket = new Basket(320, 365);
        food = new Food(320, -20);
    }

    @Override public void update(double seconds) {
        int direction = 0;
        if (keyDown(Key.LEFT)) direction--;
        if (keyDown(Key.RIGHT)) direction++;
        basket.steer(direction, seconds, width());

        food.update(seconds);
        if (food.y() > height() + 20) {
            food.setPosition(30 + Math.random() * (width() - 60), -20);
        }
    }

    @Override public void draw() {
        background(Color.rgb(240, 248, 255));
        food.draw(this);
        basket.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
