import java.awt.Graphics;
import java.awt.Color;

public class Cheese{
	// Variables
	private int x,y;
	private int type;
	private Color palerYellow, paleYellow, midYellow, darkYellow, darkerYellow;
	private boolean collected = false;
	
	// Constructor
	public Cheese(int x, int y, int type){
		this.x = x;
		this.y = y;
		this.type = type;
		
		palerYellow = new Color(253, 248, 225);
		paleYellow = new Color(252, 239, 180);
		midYellow = new Color(250, 214, 67);
		darkYellow = new Color(237, 197, 49);
		darkerYellow = new Color(219, 180, 44);
	}
	
	// Draw
	public void draw(Graphics g){
		/*
		0 = Swiss
		1 = Brie
		*/
		
		if(collected){
			
		}
		
		else if(type==0){
			g.setColor(midYellow);
			int[] xValues = {x+50, x+45, x+85, x+93}; 
			int[] yValues = {y+50, y+40, y+14, y+25}; 
			g.fillPolygon(xValues, yValues, 4); 
			
			g.setColor(darkYellow);
			g.fillArc(x,y,100,100,0,30);
			
			g.setColor(darkerYellow);
			g.fillOval(x+60,y+40,6,7);
			g.fillOval(x+90,y+38,8,7);
		} 
		
		else if(type==1){
			g.setColor(paleYellow);
			int[] xValues = {x, x, x+23, x+23}; 
			int[] yValues = {y+15, y+35, y+45, y+15}; 
			g.fillPolygon(xValues, yValues, 4);

			g.fillArc(x,y+17,70,30,355,255);
			g.fillRect(x+68, y+15, 2,15);
			
			g.setColor(midYellow);
			int[] xValues2 = {x+23, x+23, x+35, x+68, x+68, x+35}; 
			int[] yValues2 = {y+15, y+45, y+30, y+32, y+15, y+15}; 
			g.fillPolygon(xValues2, yValues2, 6);
			
			g.setColor(palerYellow);
			g.fillArc(x,y,70,30,350,260);
			
			//g.setColor(paleYellow);
			//g.drawArc(x,y,70,30,350,260);
		}
	}
	
	public int getX(){
		return x;
	}
	
	public int getY(){
		return y;
	}
	
	public void collect(){
		collected = true;
	}
	
	public boolean isCollected(){
		return collected;
	}

	public void reset(int x, int y){
		collected = false;
		
		this.x = x;
		this.y = y;
	}
}