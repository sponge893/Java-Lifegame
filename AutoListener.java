package lifegame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.Thread;

public class AutoListener implements ActionListener{
	private BoardModel model;
	private Thread autoThread;
	
	public AutoListener(BoardModel model){
		this.model = model;
	}
	
	public void actionPerformed(ActionEvent e) {
		if (autoThread == null || !autoThread.isAlive()) {
	        autoThread = new Thread(new Auto(model));
	        autoThread.start();
	    }else {
	        autoThread.interrupt();
	    }
    }
	
	public void stop() {
		if(autoThread != null) {
			autoThread.interrupt();
		}
	}
}
