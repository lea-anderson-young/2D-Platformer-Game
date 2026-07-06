import java.awt.Graphics;
import java.awt.Color;

public class Background{
	// Variables
	private Color palePurple, lightPurple, midPurple, darkPurple, deepPurple;
	
	// Constructor
	public Background(){
		palePurple = new Color(74, 78, 105);
		lightPurple = new Color(64,67,94);
		midPurple = new Color(54,56,82);
		darkPurple = new Color(44,45,71);
		deepPurple = new Color(34,34,59);
		
	}
	
	// Draw
	public void draw(Graphics g){
		// Wall
		g.setColor(midPurple);
		g.fillRect(0,0,800,600);
		
		// Bricks
		g.setColor(palePurple);
		g.fillRoundRect(100,200,55,30,10,10);
		g.fillRoundRect(130,240,33,18,6,6);
		
		g.fillRoundRect(400,160,55,30,10,10);
		g.fillRoundRect(390,130,33,18,6,6);

		g.fillRoundRect(500,360,55,30,10,10);
		g.fillRoundRect(495,400,33,18,6,6);

		g.drawRoundRect(600,250,55,30,10,10);
		g.drawRoundRect(580,290,33,18,6,6);
		
		g.setColor(lightPurple);
		g.fillRoundRect(650,500,55,30,10,10);
		g.fillRoundRect(700,470,33,18,6,6);

		g.fillRoundRect(100,500,55,30,10,10);
		g.fillRoundRect(70,470,33,18,6,6);

		g.drawRoundRect(350,250,55,30,10,10);
		g.drawRoundRect(380,300,33,18,6,6);

		g.setColor(darkPurple);
		g.fillRoundRect(405,500,55,30,10,10);
		g.fillRoundRect(410,540,33,18,6,6);

		g.fillRoundRect(680,80,55,30,10,10);
		g.fillRoundRect(710,50,33,18,6,6);

		g.fillRoundRect(250,200,55,30,10,10);

		g.drawRoundRect(30,60,55,30,10,10);

		g.drawRoundRect(685,300,33,18,6,6);

		g.setColor(deepPurple);
		g.fillRoundRect(200,390,55,30,10,10);
		g.fillRoundRect(235,440,33,18,6,6);

		g.fillRoundRect(150,100,55,30,10,10);
		g.fillRoundRect(200,70,33,18,6,6);

		g.fillRoundRect(500,110,55,30,10,10);
		g.fillRoundRect(560,85,33,18,6,6);

		g.fillRoundRect(430,330,33,18,6,6);

		g.drawRoundRect(100,350,55,30,10,10);
		g.drawRoundRect(55,320,33,18,6,6);

		g.drawRoundRect(540,480,55,30,10,10);
		g.drawRoundRect(510,530,33,18,6,6);
	}
}