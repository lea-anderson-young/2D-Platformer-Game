import java.awt.Graphics;
import java.awt.Color;

public class Doorway{
	// Variables
	private int x, y;
    private Color deepPurple;
	
	// Constructor
	public Doorway(int x, int y){
		this.x = x;
        this.y = y;

		deepPurple = new Color(22, 22, 43);
	}
	
	// Draw
	public void draw(Graphics g){
		g.setColor(deepPurple);
        g.fillArc(x,y,50,100,0,180);
	}

    public void reset(int x, int y){
        this.x = x;
        this.y = y;
    }

    // ------- Getters -------
    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}