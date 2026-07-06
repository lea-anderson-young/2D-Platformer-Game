import java.awt.Graphics;
import java.awt.Color;

public class Mouse{
	// Variables
	private int x, y;
	private int velocity = 0;
	private Color colorBrown;
	private Color colorTan;
	private boolean faceRight = true;
	
	// Constructor
	public Mouse(int x, int y){
		this.x = x;
		this.y = y;
		colorBrown = new Color(176,137,104);
		colorTan = new Color(221,184,146);
	}
	
	// ------- Draw -------
	public void draw(Graphics g){
		if(faceRight){
			// Body
			g.setColor(colorTan);
			g.fillArc(x,y,100,100,0,180);
			
			//Eyes
			g.setColor(colorBrown);
			g.fillOval((int)(x+75),(int)(y+35),5,5);
			g.fillOval((int)(x+90),(int)(y+35),5,5);
			
			//Tail
			g.drawArc((int)(x-35),(int)(y-20),(int)(70),(int)(70),180,90);
			g.drawArc((int)(x-35),(int)(y-5),(int)(35),(int)(35),270,270);
			
			g.drawArc((int)(x-36),(int)(y-20),(int)(70),(int)(70),180,90);
			g.drawArc((int)(x-36),(int)(y-5),(int)(35),(int)(35),270,270);
			
			// Ears
			g.drawArc((int)(x+50),(int)(y+10),(int)(25),(int)(25),0,270);
			g.drawArc((int)(x+51),(int)(y+10),(int)(25),(int)(25),0,270);
			
			g.setColor(colorTan);
			g.fillOval((int)(x+80),(int)(y+10),(int)(25),(int)(25));
		} else {
			// Body
			g.setColor(colorTan);
			g.fillArc(x,y,100,100,0,180);
			
			//Eyes
			g.setColor(colorBrown);
			g.fillOval((int)(x+5),(int)(y+35),5,5);
			g.fillOval((int)(x+20),(int)(y+35),5,5);
			
			//Tail
			g.drawArc((int)(x+65),(int)(y-20),70,70,270,90);
			g.drawArc((int)(x+100),(int)(y-5),35,35,0,270);
			
			g.drawArc((int)(x+66),(int)(y-20),70,70,270,90);
			g.drawArc((int)(x+101),(int)(y-5),35,35,0,270);
			
			// Ears
			g.drawArc((int)(x+25),(int)(y+10),25,25,270,270);
			g.drawArc((int)(x+24),(int)(y+10),25,25,270,270);
			
			g.setColor(colorTan);
			g.fillOval(x-5,(int)(y+10),25,25);
		}
		
	}

	public void reset(int x, int y){
		this.x = x;
		this.y = y;
	}

	public void setY(int y){
		this.y = y - 49;
	}

	// ------- Physics -------
	public void gravity(){
		y += velocity;
		if(velocity<20){
			velocity += 1;
		}
	}

	// ------- Key movement -------
	public void moveLeft() {
		if(x>0){
			x -= 5;
		}
	}

	public void moveRight() {
		if(x<700){
			x += 5;
		}
	}

	public void moveXAmount(double xAmount, boolean moveRight){
		if(moveRight){
			x += (int) xAmount;
		} else{
			x -= (int) xAmount;
		}
	}

	public void jump() {
		velocity = -15;
	}

	// ------- Getters -------
	public int getX() {						
		return x;							
	}

	public int getY() {
		return y;
	}
	
	public int getVelocity(){
		return velocity;
	}
	
	public void resetVelocity(){
		velocity = 0;
	}

	public void faceRight(){
		faceRight = true;
	}

	public void faceLeft(){
		faceRight = false;
	}
}