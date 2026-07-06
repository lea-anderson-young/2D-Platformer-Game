import javax.swing.JPanel;
import java.awt.Graphics; 
import java.awt.Dimension;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class MyPanel extends JPanel implements KeyListener{
	// Create variables
	Background background1;
	Mouse mouse;
	Platform platform1, platform2, platform3, platform4, platform5, platform6, platform7;
	Platform mPlatform1, mPlatform2; // Moving platform
	Cheese swiss, brie;
	Confetti confetti;
	Doorway doorway;
	Score score;
	Tutorial restart;
	Slime slime;

	int keyCode = 0;

	boolean upArrowPressed = false;
	boolean leftArrowPressed = false;
	boolean rightArrowPressed = false;

	int mouseX, mouseY, mouseV;
	int mouseW = 100;
	int mouseH = 50;
	
	int platform1X, platform1Y, platform1W, platform1H;
	int platform2X, platform2Y, platform2W, platform2H;
	int platform3X, platform3Y, platform3W, platform3H;
	int platform4X, platform4Y, platform4W, platform4H;
	int platform5X, platform5Y, platform5W, platform5H;
	int platform6X, platform6Y, platform6W, platform6H;
	int platform7X, platform7Y, platform7W, platform7H;

	int mPlatform1X, mPlatform1Y, mPlatform1W, mPlatform1H;
	int mPlatform2X, mPlatform2Y, mPlatform2W, mPlatform2H;

	double mPlatform1S, mPlatform2S;
	boolean mPlatform1MoveRight, mPlatform2MoveRight;
	
	int swissX, swissY, brieX, brieY;
	int swissW = 50;
	int swissH = 50;
	int brieW = 70;
	int	brieH = 47;

	int doorwayX, doorwayY;
	int doorwayW = 50;
	int doorwayH = 50;
	
	int slimeX, slimeY, slimeW;
	int slimeH = 10;

	boolean onGround = true;
	boolean changeScene = false;
	boolean gameOver = false;

	int scene = 0;

	int swissScore = 0;
	int brieScore = 0;

	public MyPanel(){
		background1 = new Background();
		
		platform1 = new Platform(0, 500, 800, 100);
		platform2 = new Platform(0, 400, 300, 50);
		platform3 = new Platform(500, 300, 300, 50);
		platform4 = new Platform(50,200,330,50);
		platform5 = new Platform(0,0,0,50);
		platform6 = new Platform(0,0,0,50);
		platform7 = new Platform(0,0,0,50);

		mPlatform1 = new Platform(0,0,0,50,0,0,0);
		mPlatform2 = new Platform(0,0,0,50,0,0,0);

		mouse = new Mouse(100, 450);

		swiss = new Cheese(100,150,0);
		brie = new Cheese(700,268,1);

		doorway = new Doorway(50,150);

		confetti = new Confetti();

		score = new Score(10,35,35);

		restart = new Tutorial(610,430,15,"Enter here to restart.");
		
		slime = new Slime(400,500,125);

		setFocusable(true);
        addKeyListener(this);
		
		platform1X = platform1.getX();
		platform1Y = platform1.getY();
		platform1W = platform1.getW();
		platform1H = platform1.getH();
		
		platform2X = platform2.getX();
		platform2Y = platform2.getY();
		platform2W = platform2.getW();
		platform2H = platform2.getH();
		
		platform3X = platform3.getX();
		platform3Y = platform3.getY();
		platform3W = platform3.getW();
		platform3H = platform3.getH();
		
		platform4X = platform4.getX();
		platform4Y = platform4.getY();
		platform4W = platform4.getW();
		platform4H = platform4.getH();

		platform5X = platform5.getX();
		platform5Y = platform5.getY();
		platform5W = platform5.getW();
		platform5H = platform5.getH();

		platform6X = platform6.getX();
		platform6Y = platform6.getY();
		platform6W = platform6.getW();
		platform6H = platform6.getH();

		platform7X = platform7.getX();
		platform7Y = platform7.getY();
		platform7W = platform7.getW();
		platform7H = platform7.getH();

		mPlatform1X = mPlatform1.getX();
		mPlatform1Y = mPlatform1.getY();
		mPlatform1W = mPlatform1.getW();
		mPlatform1H = mPlatform1.getH();

		mPlatform2X = mPlatform2.getX();
		mPlatform2Y = mPlatform2.getY();
		mPlatform2W = mPlatform2.getW();
		mPlatform2H = mPlatform2.getH();

		mPlatform1S = mPlatform1.getSpeed();
		mPlatform2S = mPlatform2.getSpeed();

		mPlatform1MoveRight = mPlatform1.isMovingRight();
		mPlatform2MoveRight = mPlatform2.isMovingRight();
		
		swissX = swiss.getX();
		swissY = swiss.getY();
		
		brieX = brie.getX();
		brieY = brie.getY();

		doorwayX = doorway.getX();
		doorwayY = doorway.getY();
		
		slimeX = slime.getX();
		slimeY = slime.getY();
		slimeW = slime.getW();
	}
	
	public Dimension getPreferredSize(){
		return new Dimension(800,600);
	}
	
	// Set dimensions to 800 x 600 pixels
	public void paintComponent(Graphics g){
		super.paintComponent(g); // Redraws JPanel

		background1.draw(g);
		
		platform1.draw(g);
		platform2.draw(g);
		platform3.draw(g);
		platform4.draw(g);
		platform5.draw(g);
		platform6.draw(g);
		platform7.draw(g);

		mPlatform1.draw(g);
		mPlatform2.draw(g);
		
		swiss.draw(g);
		brie.draw(g);
		
		mouse.draw(g);

		confetti.draw(g);

		doorway.draw(g);

		score.draw(g, swissScore, brieScore);
		
		slime.draw(g);

		if(restart.isVisible()){
			restart.draw(g);
		}
	}

	public void keyPressed(KeyEvent e) {	// Whenever a key is pressed down
		if (e.getKeyCode()==38){			// Up arrow
		    upArrowPressed=true;
		}
		if (e.getKeyCode()==37){			// Left arrow
		    leftArrowPressed=true;
			mouse.faceLeft();
		}
		if (e.getKeyCode()==39){			// Right arrow
		    rightArrowPressed=true;
			mouse.faceRight();
		}	
        
        repaint();							// After the new location of the character has been changed, we call "repaint()" to refresh the screen.
    }

    public void keyReleased(KeyEvent e) {	// When a key stops being pressed
		if (e.getKeyCode()==38){
		    upArrowPressed=false;
		}
		if (e.getKeyCode()==37){
		    leftArrowPressed=false;
		}
		if (e.getKeyCode()==39){
		    rightArrowPressed=false;
		}
	}
	
    public void keyTyped(KeyEvent e) {} // When the key is sent from the keyboard to the system input. This only works for characters that can be shown on the screen, so buttons like "F5" or "Shift" can't be detected here.
	
	public void change(){
		while(true){
			// ------- Sleep -------
			try {
				Thread.sleep(10); // in milliseconds
			}
			catch(InterruptedException ex){
				Thread.currentThread().interrupt();
			}
			
			// ------- Change -------

			// ------- Detect collisions -------
			mouseX = mouse.getX();
			mouseY = mouse.getY();
			mouseV = mouse.getVelocity();

			// PLATFORM COLLISIONS

			// Detects if mouse hits platform1
 			if((platform1X - mouseW < mouseX) && (mouseX < platform1X + platform1W) &&
			   (platform1Y - mouseH < mouseY) && (mouseY < platform1Y + platform1H)	) 
			{	
				onGround = true;
				mouse.setY(platform1Y);
			} 
			
			// Detects if mouse hits platform2
 			else if((platform2X - mouseW < mouseX) && (mouseX < platform2X + platform2W) &&
					(platform2Y - mouseH < mouseY) && (mouseY < platform2Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform2Y);
			} 
			
			// Detects if mouse hits platform3
 			else if((platform3X - mouseW < mouseX) && (mouseX < platform3X + platform3W) &&
					(platform3Y - mouseH < mouseY) && (mouseY < platform3Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform3Y);
			}
			
			// Detects if mouse hits platform4
 			else if((platform4X - mouseW < mouseX) && (mouseX < platform4X + platform4W) &&
					(platform4Y - mouseH < mouseY) && (mouseY < platform4Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform4Y);
			} 

			// Detects if mouse hits platform5
 			else if((platform5X - mouseW < mouseX) && (mouseX < platform5X + platform5W) &&
					(platform5Y - mouseH < mouseY) && (mouseY < platform5Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform5Y);
			} 

			// Detects if mouse hits platform6
 			else if((platform6X - mouseW < mouseX) && (mouseX < platform6X + platform6W) &&
					(platform6Y - mouseH < mouseY) && (mouseY < platform6Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform6Y);
			} 

			// Detects if mouse hits platform7
 			else if((platform7X - mouseW < mouseX) && (mouseX < platform7X + platform7W) &&
					(platform7Y - mouseH < mouseY) && (mouseY < platform7Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(platform7Y);
			} 

			// Detects if mouse hits mplatform1 (moving platform 1)
 			else if((mPlatform1X - mouseW < mouseX) && (mouseX < mPlatform1X + mPlatform1W) &&
					(mPlatform1Y - mouseH < mouseY) && (mouseY < mPlatform1Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(mPlatform1Y);

				mouse.moveXAmount(mPlatform1S, mPlatform1MoveRight);
			} 

			// Detects if mouse hits mplatform2 (moving platform 2)
 			else if((mPlatform2X - mouseW < mouseX) && (mouseX < mPlatform2X + mPlatform2W) &&
					(mPlatform2Y - mouseH < mouseY) && (mouseY < mPlatform2Y + 10) // only stops if mouse overlaps with first 10 pixels of platform
					&& (mouseV >= 0)) // only stops mouse if it hits the ground while falling
			{	
				onGround = true;
				mouse.setY(mPlatform2Y);

				mouse.moveXAmount(mPlatform2S, mPlatform2MoveRight);
			} 
			
			else {
				onGround = false;
			}
			
			// If mouse is on ground, set velocity to 0
			if(onGround == true){
				mouse.resetVelocity();
			}

			// CHEESE COLLSIONS
			
			// Detects if mouse hits swiss
 			if(((swissX + 50) - mouseW < mouseX) && (mouseX < swissX + swissW) &&
			   (swissY - mouseH < mouseY) && (mouseY < swissY + swissH)	
			   && (swiss.isCollected() == false)) 
			{
				swiss.collect();
				swissScore += 1;
				
				confetti.setVisible(mouseX, mouseY);
			} 
			
			if(((brieX + 50) - mouseW < mouseX) && (mouseX < brieX + brieW) &&
			   (brieY - mouseH < mouseY) && (mouseY < brieY + brieH)	
			   && (brie.isCollected() == false)) 
			{
				brie.collect();
				brieScore += 1;
				
				confetti.setVisible(mouseX, mouseY);
			} 

			// DOORWAY COLLISION

			if((doorwayX - mouseW < mouseX) && (mouseX < doorwayX + doorwayW) &&
			   (doorwayY - mouseH < mouseY) && (mouseY < doorwayY + doorwayH))
			{
				changeScene = true;
				scene += 1;
			}
			
			// SLIME COLLISION
			
			if((slimeX - mouseW < mouseX) && (mouseX < slimeX + slimeW) &&
			   (slimeY - mouseH < mouseY) && (mouseY < slimeY + slimeH))
			{
				gameOver = true;
			}

			if(changeScene){
				mouse.reset(100,450);

				if(scene == 1){
					swiss.reset(575,250);
					brie.reset(115,68);

					doorway.reset(725,50);

					platform2.reset(300,400,200);
					platform3.reset(0,300,150);
					platform4.reset(350,200,100);
					platform5.reset(650,100,150);
					platform6.reset(600,300,100);
					platform7.reset(100,100,100);
					
					slime.reset(505,500,95);
				} 
				
				else if(scene == 2){
					swiss.reset(675,50);
					brie.reset(15,188);

					doorway.reset(225,50);

					platform2.reset(0,400,100);
					platform3.reset(250,300,100);
					platform4.reset(500,200,100);
					platform5.reset(700,100,100);
					platform6.reset(150,100,200);
					platform7.reset(0,220,100);
					
					slime.reset(355,500,155);
				}

				else if(scene == 3){
					doorway.reset(725,50);

					swiss.reset(-25,150);
					brie.reset(715,268);

					platform2.reset(0,400,150);
					platform3.reset(700,300,100);
					platform4.reset(500,200,75);
					platform5.reset(0,200,100);
					platform6.reset(700,100,100);
					platform7.reset(0,0,0);

					mPlatform1.reset(200,400,100,2, 200, 600);
					mPlatform2.reset(200,200,75,1, 200, 400);
					
					slime.reset(550,500,155);
				}

				// Reset screen
				else if(scene == 4){
					doorway.reset(700,450);

					swiss.reset(800,600);
					brie.reset(800,600);

					platform2.reset(0,0,0);
					platform3.reset(0,0,0);
					platform4.reset(0,0,0);
					platform5.reset(0,0,0);
					platform6.reset(0,0,0);
					platform7.reset(0,0,0);

					mPlatform1.reset(0,0,0,0,0,0);
					mPlatform2.reset(0,0,0,0,0,0);
					
					slime.reset(0,0,0);

					restart.setVisible();
				}

				// Restart game
				else if(scene == 5){
					doorway.reset(50,150);

					swiss.reset(100,150);
					brie.reset(700,268);
					
					platform2.reset(0,400,300);
					platform3.reset(500,300,300);
					platform4.reset(50,200,330);
					platform5.reset(0,0,0);
					platform6.reset(0,0,0);
					platform7.reset(0,0,0);
					
					slime.reset(400,500,125);

					restart.setInvisible();

					swissScore = 0;
					brieScore = 0;

					scene = 0;
				}

				platform1X = platform1.getX();
				platform1Y = platform1.getY();
				platform1W = platform1.getW();
				platform1H = platform1.getH();
				
				platform2X = platform2.getX();
				platform2Y = platform2.getY();
				platform2W = platform2.getW();
				platform2H = platform2.getH();
				
				platform3X = platform3.getX();
				platform3Y = platform3.getY();
				platform3W = platform3.getW();
				platform3H = platform3.getH();
				
				platform4X = platform4.getX();
				platform4Y = platform4.getY();
				platform4W = platform4.getW();
				platform4H = platform4.getH();

				platform5X = platform5.getX();
				platform5Y = platform5.getY();
				platform5W = platform5.getW();
				platform5H = platform5.getH();

				platform6X = platform6.getX();
				platform6Y = platform6.getY();
				platform6W = platform6.getW();
				platform6H = platform6.getH();

				platform7X = platform7.getX();
				platform7Y = platform7.getY();
				platform7W = platform7.getW();
				platform7H = platform7.getH();

				mPlatform1X = mPlatform1.getX();
				mPlatform1Y = mPlatform1.getY();
				mPlatform1W = mPlatform1.getW();
				mPlatform1H = mPlatform1.getH();

				mPlatform2X = mPlatform2.getX();
				mPlatform2Y = mPlatform2.getY();
				mPlatform2W = mPlatform2.getW();
				mPlatform2H = mPlatform2.getH();

				mPlatform1S = mPlatform1.getSpeed();
				mPlatform2S = mPlatform2.getSpeed();

				swissX = swiss.getX();
				swissY = swiss.getY();

				brieX = brie.getX();
				brieY = brie.getY();

				doorwayX = doorway.getX();
				doorwayY = doorway.getY();
				
				slimeX = slime.getX();
				slimeY = slime.getY();
				slimeW = slime.getW();

				changeScene = false;
			}
			
			if(gameOver){
				mouse.reset(100,450);
				
				gameOver = false;
			}

			// Moving platform 1
			mPlatform1.change();

			mPlatform1X = mPlatform1.getX();
			mPlatform1Y = mPlatform1.getY();

			mPlatform1MoveRight = mPlatform1.isMovingRight();

			// Moving platform 2
			mPlatform2.change();

			mPlatform2X = mPlatform2.getX();
			mPlatform2Y = mPlatform2.getY();

			mPlatform2MoveRight = mPlatform2.isMovingRight();

			// Confetti
			if(confetti.isVisible()){
				confetti.change();
			}

			// ------- Key pressed -------
			if ((upArrowPressed == true) && (onGround == true)){ // If up arrow pressed, jump
				mouse.jump();
			}		
			if (leftArrowPressed == true){			// If left arrow pressed, move left
				mouse.moveLeft();
			}
			if (rightArrowPressed == true){			// If right arrow pressed, move right
				mouse.moveRight();
			}
			
			// ------- Physics -------
			mouse.gravity();
			
			// ------- Redraw -------
			repaint();
		}
	}
}