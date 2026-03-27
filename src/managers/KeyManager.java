package managers;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import main.GameWindow;

public class KeyManager implements KeyListener{
	
	public volatile static boolean goUp1 = false, goDown1 = false;
	public volatile static boolean goUp2 = false, goDown2 = false;
	
	public volatile static boolean up1 = false, down1 = false;
	public volatile static boolean up2 = false, down2 = false;

	@Override
	public void keyTyped(KeyEvent e) {
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == 87) {
			goUp1 = true;			
		}
		if(e.getKeyCode() == 83) {
			goDown1 = true;
		}
		
		if(e.getKeyCode() == 38) {
			goUp2 = true;
		}
		if(e.getKeyCode() == 40) {
			goDown2 = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {		
		if(e.getKeyCode() == 87) {
			goUp1 = false;
		}
		if(e.getKeyCode() == 83) {
			goDown1 = false;
		}
		
		if(e.getKeyCode() == 38) {
			goUp2 = false;
		}
		if(e.getKeyCode() == 40) {
			goDown2 = false;
		}
	}
	
	public void update() {
		if(goUp1 && up1) {
			GameWindow.paddle1.y -= GameWindow.paddleSpeed;
		}
		if(goDown1 && down1) {
			GameWindow.paddle1.y += GameWindow.paddleSpeed;
		}
		
		if(goUp2 && up2) {
			GameWindow.paddle2.y -= GameWindow.paddleSpeed;
		}
		if(goDown2 && down2) {
			GameWindow.paddle2.y += GameWindow.paddleSpeed;
		}
	}

}
