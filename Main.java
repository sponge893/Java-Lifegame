package lifegame;

import javax.swing.SwingUtilities;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main implements Runnable,BoardListener{
	private JButton undoButton;
    private JButton nextButton;
    private JButton newButton;
    private JButton autoButton;
    
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Main());
	}
	
	public void run() {
		BoardModel model = new BoardModel(15, 15);
	
		JFrame frame = new JFrame("Lifegame");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		JPanel base = new JPanel();
		frame.setContentPane(base);
		base.setPreferredSize(new Dimension(400, 300)); 
		frame.setMinimumSize(new Dimension(300, 200)); 
		
		JLabel label = new JLabel("A label");
		frame.add(label);
		
		base.setLayout(new BorderLayout()); 
		BoardView view = new BoardView(model);
		base.add(view, BorderLayout.CENTER); 
		
		frame.pack(); 
		frame.setVisible(true); 
		
		//Chapter 8
		model.addListener(view);
		model.addListener(this);
		
		nextButton = new JButton("Next");
		undoButton = new JButton("Undo");
		newButton = new JButton("New Game");
		autoButton = new JButton("Auto");
		UndoListener undoL = new UndoListener(model);
		NextListener nextL = new NextListener(model);
		NewListener newL = new NewListener();
		AutoListener autoL = new AutoListener(model);
		
		nextButton.addActionListener(nextL);
		undoButton.addActionListener(undoL);
		newButton.addActionListener(newL);
		undoButton.setEnabled(false);
		autoButton.addActionListener(autoL);
		
		
		JPanel buttonPanel = new JPanel(); 
		base.add(buttonPanel, BorderLayout.SOUTH); 
		buttonPanel.setLayout(new FlowLayout()); 
		buttonPanel.add(nextButton);
		buttonPanel.add(undoButton);
		buttonPanel.add(newButton);
		buttonPanel.add(autoButton);
		
		frame.addWindowListener(new WindowAdapter() {
		    @Override
		    public void windowClosing(WindowEvent e) {
		        autoL.stop();
		    }
		});
	}
	
	public void updated(BoardModel model) {
		if(model.isUndoable()) undoButton.setEnabled(true);
		else undoButton.setEnabled(false);
	}
}
