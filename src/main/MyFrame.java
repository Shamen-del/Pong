package main;

import javax.swing.JFrame;

public class MyFrame extends JFrame{

	private static final long serialVersionUID = 1L;

	GameWindow gw;

	public MyFrame(String name) {
		this.setTitle(name);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);	
		gw = new GameWindow();
		this.add(gw);			
		this.pack();
		this.setLocationRelativeTo(null);	
		this.setVisible(true);
		
		gw.start();
	}
}
