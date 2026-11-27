import zero.GameApp;
import zero.Color;
import zero.Key;
import zero.ui.Label;
import zero.ui.Row;

public class Main extends GameApp {
    private Player player;
    private double playerYSpeed = 0;
    private double playerXSpeed = 0;
    private final double finalSpeed = 1.5;
    private Toast[] toast;
    private Moon moon;
    private int points;
    private Label scoreLabel;
    private Label message;
    private boolean won = false;
    
    @Override public void settings() {
        padding(20);
        size(640, 480);
    }

    public void setup() {
        scoreLabel = new Label("");
        message = new Label("");
        player = new Player(80, 280);
        moon = new Moon(180, 40);
        toast = new Toast[] {
            new Toast(128, 315),
            new Toast(328, 415),
            new Toast(214, 224),
            new Toast(514, 215),
            new Toast(412, 258)
        };
        scoreLabel.setText("Score: 0");
        message.setText("Collect all " + toast.length + " toasts, then give it to the moon.");
        controls(new Row(22, scoreLabel, message));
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
         for (Toast each : toast) {
            if (!each.isCollected() && each.touches(player)) {
                each.collect();
                points++;
                scoreLabel.setText("Toasts: " + points);
            }
            if (points == toast.length) {
                message.setText("Give the toasts to the moon!!!");
                if (moon.touches(player)){
                    won = true;
                }
            }
        }
    }

    @Override public void draw() {
        background(Color.rgb(15, 7, 85));
        fill(Color.rgb(47, 79, 79));
        for (Toast each : toast){
            each.draw(this);
        }
        moon.draw(this);
        player.draw(this);
        textSize(20);
        if (won){
            text("You Won!", 20, 30);
        } else {
            text("Use Arrow Keys to Move", 20, 30);
        }
    }

    public static void main(String[] args) { launch(args); }
}
