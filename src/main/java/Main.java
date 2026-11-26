import zero.GameApp;
import zero.Color;
import zero.Key;

public class Main extends GameApp {
    private Player player;
    private double playerYSpeed = 0;
    private double playerXSpeed = 0;
    private final double finalSpeed = 1.5;
    private Toast[] toast;

    @Override public void settings() {
        padding(20);
        size(640, 480);
    }

    public void setup() {
        player = new Player(80, 280);
        toast = new Toast[] {
            new Toast(128, 215),
            new Toast(328, 315),
            new Toast(214, 124),
            new Toast(514, 115),
            new Toast(412, 158)
        };
    }

    @Override public void update(double seconds){
        double horizontal = 0;
        double vertical = 0;
        if (player.onFloor(height())){
            playerYSpeed = 0;
        }
        if (keyDown(Key.LEFT)) playerXSpeed = -1 * finalSpeed;
        if (keyDown(Key.RIGHT)) playerXSpeed = finalSpeed;
        if (keyDown(Key.UP) && (playerYSpeed > -1.5)){
            playerYSpeed -= 0.5;
        }
        player.setFlying(keyDown(Key.UP));
        playerYSpeed += 0.1;
        vertical += playerYSpeed;
        if (player.onFloor(height())){
            playerXSpeed = playerXSpeed * 0.9;
        } else {
            playerXSpeed = playerXSpeed * 0.995;
        }
        horizontal += playerXSpeed;
        player.update(horizontal, vertical, seconds, width(), height());
    }

    @Override public void draw() {
        background(Color.rgb(15, 7, 85));
        fill(Color.rgb(47, 79, 79));
        for (Toast each : toast){
            each.draw(this);
        }
        player.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
