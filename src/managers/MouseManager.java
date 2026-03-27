package managers;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import main.MainWindow;

public class MouseManager implements MouseListener{

	@Override
	public void mouseClicked(MouseEvent e) {
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if(e.getSource() == MainWindow.label) {
			MainWindow.launchGameFrame();
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		if(e.getSource() == MainWindow.label) {
			MainWindow.label.setForeground(Color.white);
		}
	}

	@Override
	public void mouseExited(MouseEvent e) {
		if(e.getSource() == MainWindow.label) {
			MainWindow.label.setForeground(Color.gray);
		}
	}

}
