import zero.Color;
import zero.GameApp;

public class Toast {
    private final double x;
    private final double y;
    private final double size = 24;
    private boolean collected;

    public Toast(double x, double y){
        this.x = x;
        this.y = y;
    }

    public boolean isCollected() { 
        return collected;
    }
    
    public boolean touches(Player player) { 
        return player.touches(x, y, size); 
    }

    public void collect() { 
        collected = true; 
    }

    public void draw(GameApp app) {
        if (collected) return;
        app.fill(Color.rgb(144, 121, 85));
        app.rect(x + 2, y, size - 4, size);
        app.rect(x, y, size, size - 18);
    }
}
