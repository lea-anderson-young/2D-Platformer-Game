import java.awt.Graphics;
import java.awt.Color;

public class Slime{
	// Variables
	int x, y, width;
	Color colorGreen;
	private int[] heights;
	
	// Constructor
	public Slime(int x, int y, int width){
		this.x = x;
		this.y = y - 3;
		this.width = width;
		
		heights = new int[(width/10)+1];
		randHeights();
		
		colorGreen = new Color(158, 240, 26);
	}
	
	// Draw
	public void draw(Graphics g){
		if(width != 0){
			g.setColor(colorGreen);
			
			g.fillRoundRect(x,y,width,10,5,5);
			
			for(int i = 0; i <= (width/10); i++){
				g.fillRect(x + (i*10), y+5, 5, (heights[i] / 2) + 5);
				g.fillOval(x + (i*10), y+10, 5, heights[i]);
			}
		}
	}
	
	private void randHeights(){
		for(int i = 0; i <= (width/10); i++){
			heights[i] = (int)(Math.round(Math.random()*(20 - 3)) + 3);
		}
	}
	
	public void reset(int x, int y, int width){
		this.x = x;
		this.y = y - 3;
		this.width = width;
		
		heights = new int[(width/10)+1];
		randHeights();
	}
	
	// Getters
	public int getX(){
		return x;
	}
	
	public int getY(){
		return y;
	}
	
	public int getW(){
		return width;
	}
}