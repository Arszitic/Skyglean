import zero.Actor;
import zero.GameApp;
import zero.Key;


public class Main extends GameApp {
    private Basket basket;
    private Food food;
    private Actor background;

    @Override public void settings() {
        size(960, 600);
    }

    @Override public void setup() {
        var backgroundImage = loadImage("/Background.png");
        background = new Actor(backgroundImage, width() / 2.0, height() / 2.0);
        background.setSize(width(), height());

        var basketImage = loadImage("/Basket.png");
        basket = new Basket(basketImage, width() / 2.0, height() - 55);

        food = new Food(60 + Math.random() * (width() - 90), -30);
}

    @Override public void update(double seconds) {
        int direction = 0;
        if (keyDown(Key.LEFT)) direction--;
        if (keyDown(Key.RIGHT)) direction++;
        basket.steer(direction, seconds, width());

        food.update(seconds);
        if (food.y() > height() + 40) {
            food.setPosition(45 + Math.random() * (width() - 90), -30);
        }
    }

    @Override public void draw() {
    background.draw(this);
    food.draw(this);
    basket.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
