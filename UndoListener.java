package lifegame;
import java.awt.event.*;

public class UndoListener implements ActionListener{
	private BoardModel model;
	
	public UndoListener(BoardModel model){
		this.model = model;
	}
	
	public void actionPerformed(ActionEvent e) {
		model.undo();
    }

}