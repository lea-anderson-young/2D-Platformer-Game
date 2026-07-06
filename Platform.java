// idea - make platforms move, make them thinner than 100 (50)

import java.awt.Graphics;
import java.awt.Color;

public class Platform{
	// Variables
	private int x, y, width, height, startX, endX;
	private Color platformColor;
	private boolean moveRight = true;
	private double speed;
	
	// Constructor
	public Platform(int x, int y, int width, int height){
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		platformColor = new Color(34,34,59);
	}

	public Platform(int x, int y, int width, int height, double speed, int startX, int endX){
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.speed = speed;
		this.startX = startX;
		this.endX = endX;

		platformColor = new Color(34,34,59);
	}
	
	// Draw
	public void draw(Graphics g){
		g.setColor(platformColor);
		g.fillRect(x,y,width,height);
	}

	public void reset(int x, int y, int width){
		this.x = x;
		this.y = y;
		this.width = width;
	}

	public void reset(int x, int y, int width, double speed, int startX, int endX){
		this.x = x;
		this.y = y;
		this.width = width;
		this.speed = speed;
		this.startX = startX;
		this.endX = endX;
	}

	public void change(){
		if(x == startX){
			moveRight = true;
		} else if(x==(endX-width)){
			moveRight = false;
		}

		if(moveRight){
			x += speed;
		} else{
			x -= speed;
		}

	}
	
	// ------- Getters -------
	public int getX() {						
		return x;							
	}

	public int getY() {
		return y;
	}
	
	public int getW(){
		return width;
	}

	public double getSpeed(){
		return speed;
	}
	
	public int getH(){
		return height;
	}

	public boolean isMovingRight(){
		return moveRight;
	}
}