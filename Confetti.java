import java.awt.Graphics;
import java.awt.Color;

public class Confetti{
	// Variables
	Color colorRed, colorOrange, colorYellow, colorGreen, colorBlue, colorPurple;
	double width = 7;
	boolean visible = false;
	int x, y;
	
	// Constructor
	public Confetti(){
		colorRed = new Color(255, 0, 110);
		colorOrange = new Color(251, 86, 7);
		colorYellow = new Color(255, 190, 11);
		colorGreen = new Color(6, 214, 160);
		colorBlue = new Color(58, 134, 255);
		colorPurple = new Color(131, 56, 236);
	}
	
	// Draw
	public void draw(Graphics g){
		if(visible){
			g.setColor(colorRed);
			g.fillOval(x,y+10,(int)width,(int)width);
			g.fillOval(x+45,y,(int)width,(int)width);

			g.setColor(colorOrange);
			g.fillOval(x+14,y-20,(int)width,(int)width);
			g.fillOval(x+25,y+1,(int)width,(int)width);

			g.setColor(colorYellow);
			g.fillOval(x+96,y+7,(int)width,(int)width);
			g.fillOval(x+28,y+16,(int)width,(int)width);

			g.setColor(colorGreen);
			g.fillOval(x+88,y-23,(int)width,(int)width);
			g.fillOval(x+40,y-14,(int)width,(int)width);

			g.setColor(colorBlue);
			g.fillOval(x-25,y-12,(int)width,(int)width);
			g.fillOval(x+78,y-18,(int)width,(int)width);

			g.setColor(colorPurple);
			g.fillOval(x-35,y,(int)width,(int)width);
			g.fillOval(x+44,y-28,(int)width,(int)width);
		}
	}
	
	public void change(){
		width -= 0.06;
		y += 2;
		
		if(width == 0){
			visible = false;
		}
	}
	
	public void setVisible(int x, int y){
		visible = true;
		width = 7;

		this.y = y;
		this.x = x;
	}

	public boolean isVisible(){
		return visible;
	}
}