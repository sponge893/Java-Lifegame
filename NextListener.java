package lifegame;
import java.awt.event.*;

public class NextListener implements ActionListener{
	private BoardModel model;
	
	public NextListener(BoardModel model){
		this.model = model;
	}
	
	public void actionPerformed(ActionEvent e) {
		model.next();
    }

}