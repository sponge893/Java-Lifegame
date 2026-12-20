package lifegame;
import java.lang.Thread;


public class Auto implements Runnable{
	private BoardModel autoBoard;
	
	public Auto(BoardModel board) {
		autoBoard = board;
	}
	
	public void run() {
		try {		
			while(true) {
				autoBoard.next();
				Thread.sleep(500);
			}
		}catch (InterruptedException e){
			return;
		}
    }
	
}