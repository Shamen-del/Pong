package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import managers.MouseManager;

public class MainWindow extends JPanel{

	private static final long serialVersionUID = 1L;

	public static JFrame mainFrame;
	MouseManager mouseManager;
	
	public static final Dimension size = new Dimension(700,400);
	
	public static JLabel label;
	
	public MainWindow() {
		mainFrame = new JFrame("Пинг-Понг");
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setResizable(false);
		
		this.setLayout(null);
		this.setPreferredSize(MainWindow.size);
		this.setBackground(Color.black);
		
		label = new JLabel("  Баштоо");		
		label.setForeground(Color.gray);
		label.setFont(new Font("Consolas", Font.BOLD, 30));
		label.setBounds(273,180,170,28);
		this.add(label);
		
		startMM();		
		
		mainFrame.add(this);
		mainFrame.pack();
		mainFrame.setLocationRelativeTo(null);
		mainFrame.setVisible(true);
	}
	
	public static void launchGameFrame() {
		new MyFrame("Ping-Pong");
		mainFrame.dispose();
	}
	
	public void startMM() {
		mouseManager = new MouseManager();
		label.addMouseListener(mouseManager);
	}
}
