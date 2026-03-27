package managers;

import java.awt.Rectangle;

import main.Ball;
import main.GameWindow;
import main.MainWindow;

public class CollisionManager {

	
	public static Rectangle RECTANGLE_NORTH, RECTANGLE_SOUTH;
	
	public volatile static boolean addScore = true; 
	
	 public CollisionManager() {
		RECTANGLE_NORTH = new Rectangle();
		RECTANGLE_NORTH.width = MainWindow.size.width;
		RECTANGLE_NORTH.height = 10;
		RECTANGLE_NORTH.x = 0;
		RECTANGLE_NORTH.y = - 10;
			 
		RECTANGLE_SOUTH = new Rectangle();
		RECTANGLE_SOUTH.width = MainWindow.size.width;
		RECTANGLE_SOUTH.height = 10;
		RECTANGLE_SOUTH.x = 0;
		RECTANGLE_SOUTH.y = MainWindow.size.height;
	 }
	 
	 public void check() {	   	 	   	 	   	 
	   	 // CHECK NORTH PLAYER 1
	   	GameWindow.paddle1.y -= GameWindow.paddleSpeed;
	   	 if(GameWindow.paddle1.intersects(RECTANGLE_NORTH)) {
	   		KeyManager.up1 = false;
	   	 } else {
	   		KeyManager.up1 = true;
	   	 }
	   	GameWindow.paddle1.y += GameWindow.paddleSpeed;
	   	 
	   	// CHECK SOUTH PLAYER 1
	   	GameWindow.paddle1.y += GameWindow.paddleSpeed;
	   	 if(GameWindow.paddle1.intersects(RECTANGLE_SOUTH)) {
	   		KeyManager.down1 = false;
	   	 } else {
	   		KeyManager.down1 = true;
	   	 }
	   	GameWindow.paddle1.y -= GameWindow.paddleSpeed;
	   	 
	   	// CHECK NORTH PLAYER 2
	   	GameWindow.paddle2.y -= GameWindow.paddleSpeed;
	   	 if(GameWindow.paddle2.intersects(RECTANGLE_NORTH)) {
	   		KeyManager.up2 = false;
	   	 } else {
	   		KeyManager.up2 = true;
	   	 }
	   	GameWindow.paddle2.y += GameWindow.paddleSpeed;
	   	 
	   	// CHECK SOUTH PLAYER 2
	   	GameWindow.paddle2.y += GameWindow.paddleSpeed;
	   	 if(GameWindow.paddle2.intersects(RECTANGLE_SOUTH)) {
	   		KeyManager.down2 = false;
	   	 } else {
	   		KeyManager.down2 = true;
	   	 }
	   	GameWindow.paddle2.y -= GameWindow.paddleSpeed;
	 }
	 
	 public void checkBallCollision() {		
		 
		 double yDestination = Ball.yBall + Ball.ballYSpeed;
		 
		 if(yDestination > MainWindow.size.height - Ball.BALL_SIZE) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);
		 }		 
		 
		 yDestination = Ball.yBall + Ball.ballYSpeed;
		 
		 if(yDestination < 0) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);	
		 }
		 
		 Ball.ballRect.x += Ball.ballXSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle1)) {			 
			 Ball.ballXSpeed = Ball.ballXSpeed * (-1);
			 Ball.ballXSpeed++;
			 Ball.ballRect.x = GameWindow.paddle1.x + 1;
		 }
		 
		 Ball.ballRect.x += Ball.ballXSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle2)) {
			 Ball.ballXSpeed = Ball.ballXSpeed * (-1);
			 Ball.ballXSpeed--;			 
			 Ball.ballRect.x = GameWindow.paddle2.x - Ball.BALL_SIZE - 1;
		 }
		 
		 Ball.ballRect.y += Ball.ballYSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle1)) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);
		 }
		 
		 Ball.ballRect.y += Ball.ballYSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle1)) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);
		 }
		 
		 Ball.ballRect.y += Ball.ballYSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle2)) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);
		 }
		 
		 Ball.ballRect.y += Ball.ballYSpeed;
		 if(Ball.ballRect.intersects(GameWindow.paddle2)) {
			 Ball.ballYSpeed = Ball.ballYSpeed * (-1);
		 }
	 }
	 
	 public void checkOutBounds() {
		 if(addScore) {
		 if(Ball.xBall < -30) {
			 GameWindow.secondPlayerScore++;
			 addScore = false;
			 GameWindow.restart = true;
		 } else if(Ball.xBall > MainWindow.size.width + 5){
			 GameWindow.firstPlayerScore++;
			 addScore = false;
			 GameWindow.restart = true;
		 }
	 }
	 }
}
