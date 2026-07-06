import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;

public class Tutorial{
	// Variables
	private Font font;
    private int x, y, size;
    private String text;
    private boolean isVisible = false;
	
	// Constructor
	public Tutorial(int x, int y, int size, String text){
		this.x = x;
        this.y = y;
        this.size = size;
        this.text = text;

		font = new Font("Broadway", Font.BOLD, size);
	}
	
	// Draw
	public void draw(Graphics g){
		g.setFont(font);			
        g.setColor(Color.white);

        g.drawString(text, x, y);
	}

    public void setVisible(){
        isVisible = true;
    }

    public void setInvisible(){
        isVisible = false;
    }

    public boolean isVisible(){
        return isVisible;
    }
}