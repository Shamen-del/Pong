package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Ball {
	
	public static final int BALL_SPEED = 5;	
	
	public volatile static String heading = null;
	
	public volatile static double ballXSpeed, ballYSpeed;
	public static final int BALL_SIZE = 25;
	public volatile static int xBall = MainWindow.size.width/2 - BALL_SIZE/2;
	public volatile static int yBall = MainWindow.size.height/2 - BALL_SIZE/2;
	public volatile static Rectangle ballRect;
	
	public static int yMultiplication = 1, xMultiplication = 1;
	
	Random randomAngle = new Random();
	
	public void createBall() {
		setBallDirection();
		
		ballRect = new Rectangle();
		ballRect.x = xBall;
		ballRect.y = yBall;
		ballRect.width = BALL_SIZE;
		ballRect.height = BALL_SIZE;
	}	
	
	public void setBallDirection() {
		double angle = randomAngle.nextDouble(361);
		
		//double angle = 223.2686493141707;
		
		if(angle < 100 && angle > 83) {
			angle = 70;
		}
		if(angle < 280 && angle > 260) {
			angle = 290;
		}
		if(angle < 20) {
			angle = 22;
		}
		if(angle > 350) {
			angle = 349;
		}
		if(angle < 200 && angle > 160) {
			angle = 168;
		}
		
		ballXSpeed = Math.cos(angle) * BALL_SPEED;
		ballYSpeed = Math.sin(angle) * BALL_SPEED;
		
		if(ballXSpeed < 0) {
			ballXSpeed--;
		} else {
			ballXSpeed++;
		}
		
		if(ballYSpeed < 0) {
			ballYSpeed--;
		} else {
			ballYSpeed++;
		}
	}
	
	public void update() {		
		xBall += ballXSpeed;
		yBall += ballYSpeed;
		ballRect.x = xBall;
		ballRect.y = yBall;
	}
	
	public void draw(Graphics g) {
		g.setColor(Color.white);
		g.fillOval(xBall, yBall, BALL_SIZE, BALL_SIZE);
	}
}
