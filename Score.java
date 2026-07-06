import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;

public class Score{
	// Variables
	private Font font;
    private int x, y, size, swissScore, brieScore;
	
	// Constructor
	public Score(int x, int y, int size){
        this.x = x;
        this.y = y;
        this.size = size;

		font = new Font("Broadway", Font.BOLD, size);
	}
	
	// Draw
	public void draw(Graphics g, int swissScore, int brieScore){
        this.swissScore = swissScore;
		this.brieScore = brieScore;

		g.setFont(font);			
        g.setColor(Color.white);

        g.drawString("SWISS: " + swissScore + "     BRIE: " + brieScore, x, y);
	}
	
	public void reset(){
		swissScore = 0;
		brieScore = 0;
	}
}