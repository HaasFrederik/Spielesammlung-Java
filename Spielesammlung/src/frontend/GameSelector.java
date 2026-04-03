package frontend;

import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;

@SuppressWarnings("serial")
public class GameSelector extends JFrame {

	public GameSelector() {
		super();
		setUndecorated(true);
		setResizable(false);
		setExtendedState(MAXIMIZED_BOTH);
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		JLayeredPane contentPane = new JLayeredPane();
		setContentPane(contentPane);
		
		try {
			Image backgroundImage = ImageIO.read(new File("src/images/frankeh-background-1591230_1920.jpg"));
			JLabel backgroundLabel = new JLabel(new ImageIcon(backgroundImage));
			contentPane.add(backgroundLabel, JLayeredPane.DEFAULT_LAYER);
			backgroundLabel.setBounds(0, 0, 1920, 1080);
			
			
		} catch (IOException e) {
			System.out.println("backgroundImage not found at /Spielesammlung/src/images/frankeh-background-1591230_1920.jpg");
			e.printStackTrace();
		}
		
		
	}
	
	
	
}
