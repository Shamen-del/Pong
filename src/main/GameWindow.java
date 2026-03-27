package main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferStrategy;

import managers.CollisionManager;
import managers.KeyManager;

public class GameWindow extends Canvas implements Runnable{

	private static final long serialVersionUID = 1L;
	
	Thread thread;
	KeyManager keyManager;
	CollisionManager collisionManager;
	Ball ball;
	Font textFont = new Font("Ink Free", Font.BOLD, 25);
	
	public static final int paddleSpeed = 6; // default = 4
	
	public static Rectangle paddle1, paddle2;	
	
	int fps = 0;
	public static int firstPlayerScore = 0, secondPlayerScore = 0;  
	
	public static volatile boolean running = false;
	public static volatile boolean restart = false;
	public static int countDownRestart = 40; 

	public GameWindow() {				
		setPaddles();
		
		keyManager = new KeyManager();
		collisionManager = new CollisionManager();
		ball = new Ball();
		ball.createBall();
		
		this.setPreferredSize(MainWindow.size);
		this.setBackground(Color.black);		
		this.addKeyListener(keyManager);
		this.setFocusable(true);		
		
		thread = new Thread(this);
	}
	
	public void start() {
		running = true;
		thread.start();
	}
	
	public void setPaddles() {
		paddle1 = new Rectangle();
		paddle1.x = 0;
		paddle1.y = 0;
		paddle1.width = 20;
		paddle1.height = 100;
		
		paddle2 = new Rectangle();
		paddle2.x = MainWindow.size.width - 20;
		paddle2.y = MainWindow.size.height - 100;
		paddle2.width = 20;
		paddle2.height = 100;		
	}
	
	@Override
	public void run() {
		double nsPerUpdate = 1000000000/60; // 16666666,66666667 nanoseconds/update
		double nextUpdate = System.nanoTime() + nsPerUpdate;
		double delta = 0;
		double lastTime = System.nanoTime();		
		
		
		while(running) {			
			
			update();		
			fps++;
			delta += System.nanoTime() - lastTime;			
			if(delta >= 1000000000) {
				//System.out.println("FPS:" + fps);
				delta = System.nanoTime() - lastTime;
				fps = 0;
			}
			lastTime = System.nanoTime();
			
			try{
				double remainingTime = nextUpdate - System.nanoTime();
				remainingTime = remainingTime/1000000;
				
				if(remainingTime < 0) {
					remainingTime = 0;
				}
				
				nextUpdate += nsPerUpdate;
				
				Thread.sleep((long) remainingTime);
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void setDefaultAndLaunch() {
		Ball.xBall = MainWindow.size.width/2 - Ball.BALL_SIZE/2;
		Ball.yBall = MainWindow.size.height/2 - Ball.BALL_SIZE/2;
		Ball.ballRect.x = Ball.xBall;
		Ball.ballRect.y = Ball.yBall;
		Ball.ballRect.x = Ball.xBall;
		Ball.ballRect.y = Ball.yBall;
		CollisionManager.addScore = true;
		GameWindow.countDownRestart = 25;
		ball.setBallDirection();
	}
	
	public void update() {
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = bs.getDrawGraphics();
		
	    keyManager.update();
	    collisionManager.check();
	    collisionManager.checkBallCollision();
	    ball.update();	 
	    collisionManager.checkOutBounds();
	    
	    if(restart) {
	    	countDownRestart--;
	    	if(countDownRestart <= 0) {
	    		restart = false;
	    		setDefaultAndLaunch();	    		
	    	}
	    }
		
		draw(g, bs);
	}
	
	public void draw(Graphics g, BufferStrategy bs) {	
		Graphics2D g2d = (Graphics2D) g;
		g2d.setColor(Color.black);
		g2d.fillRect(0,0,MainWindow.size.width,MainWindow.size.height);
		
		g2d.setColor(Color.white);
		g2d.drawLine(MainWindow.size.width/2, 0, MainWindow.size.width/2, MainWindow.size.height);
		
		g2d.setColor(Color.white);
		g2d.fillRect(GameWindow.paddle1.x, GameWindow.paddle1.y, GameWindow.paddle1.width, GameWindow.paddle1.height);
		g2d.fillRect(GameWindow.paddle2.x, GameWindow.paddle2.y, GameWindow.paddle2.width, GameWindow.paddle2.height);	
		
		ball.draw(g2d);		
		g2d.drawRect(MainWindow.size.width/2 - 150, 30, 120, 30);
		g2d.drawRect(MainWindow.size.width/2 + 30, 30, 120, 30);
		g2d.setFont(textFont);
		g2d.drawString("    " + String.valueOf(firstPlayerScore), MainWindow.size.width/2 - 150, 50);
		g2d.drawString("    " + String.valueOf(secondPlayerScore), MainWindow.size.width/2 + 30, 50);
		
		g2d.dispose();
		bs.show();
	}
}
