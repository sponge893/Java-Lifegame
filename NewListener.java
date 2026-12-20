package lifegame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;

public class NewListener implements ActionListener{
	public void actionPerformed(ActionEvent e) {
		SwingUtilities.invokeLater(new Main());
    }
}
