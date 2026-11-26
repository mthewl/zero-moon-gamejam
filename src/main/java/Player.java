import zero.Color;
import zero.GameApp;

public class Player {
    private double x;
    private double y;
    private final double size = 24;
    private final double speed = 180;
    private boolean isFlying = false;

    public Player(double startX, double startY){
        x = startX;
        y = startY;
    }

    public void update(double horizontal, double vertical, 
        double seconds, double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        y += vertical * speed * seconds;
        x = Math.max(0, Math.min(x, canvasWidth - size - 20));
        y = Math.max(0, Math.min(y, canvasHeight - size));
    }

    public boolean onFloor(double canvasHeight){
        return (y >= canvasHeight - size);
    }

    public void setFlying(boolean fly){
        this.isFlying = fly;
    }
    
    public boolean touches(double otherX, double otherY, double otherSize){
        return x + size >= otherX && x <= otherX + otherSize && y + size >= otherY && y <= otherY + otherSize;
    }

    public void draw(GameApp app){
        if (isFlying){
            app.fill(Color.rgb(255, 66, 66));
            app.rect(x + 10, y, size, size + 4);
        }
        app.fill(Color.rgb(113, 255, 111));
        app.rect(x + 10, y, size, size);
        app.rect(x, y + size / 4, size + 20, size/2);
    }
}