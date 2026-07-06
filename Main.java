import javax.swing.JFrame;

public class Main{
	public static void main(String[] args){
		JFrame frame = new JFrame("Project"); 
		MyPanel canvas = new MyPanel(); 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		frame.add(canvas); 
		frame.pack(); 
		frame.setVisible(true); 
		canvas.change();
	}
}
