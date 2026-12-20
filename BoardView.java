package lifegame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.*;

public class BoardView extends JPanel implements BoardListener, MouseListener, MouseMotionListener{
	private static final int IS_DRAGGED = -2;
	private static final int IS_OUTSIDE = -1;
   
    private BoardModel drawnModel;
    private int rows,cols;
    private int pressed_x,pressed_y,dragged_x,dragged_y;
    
    public BoardView(BoardModel model) {
    	drawnModel = model;
    	this.addMouseListener(this);
    	this.addMouseMotionListener(this);
    	rows = drawnModel.getRows();
    	cols = drawnModel.getCols();
    	pressed_x = IS_OUTSIDE;
    	pressed_y = IS_OUTSIDE;
    	dragged_x = IS_OUTSIDE;
    	dragged_y = IS_OUTSIDE;
    }
    
    @Override
    public void paint(Graphics g) {
    	super.paint(g);
    	
    	int squareLen = squareLen();
        int squareWidth = squareWidth();
        int squareHeight = squareHeight();
    	for(int i = 0;i <= cols;i++) {
    		g.drawLine(squareWidth + squareLen * i, squareHeight, squareWidth + squareLen * i,squareHeight + squareLen * rows);
    	}
    	for(int i = 0;i <= rows;i++) {
    		g.drawLine(squareWidth,squareHeight + squareLen * i,squareWidth + squareLen * cols,squareHeight + squareLen * i);
    	}
    	for(int i = 0;i < rows;i++) {
    		for(int j = 0;j < cols;j++) {
    			if(drawnModel.isAlive(j,i)) {
    				g.fillRect(squareWidth + j * squareLen,squareHeight + i * squareLen, squareLen, squareLen);
    			}
    		}
    	}
    	
    	
    	
    }
    
    //Chapter 8
    public void updated(BoardModel model) {
    	repaint();
    }
    
    
    //Chapter 9
    public void mouseClicked(MouseEvent e) {
    }
    public void mouseEntered(MouseEvent e) {
    }
    public void mouseExited(MouseEvent e) {
    }
    public void mousePressed(MouseEvent e) {
    	int x = xPos(e.getX()),y = yPos(e.getY());
    	boolean[][] vcells = new boolean[rows][cols];
    	drawnModel.copy(vcells);
    	if(x != IS_OUTSIDE && y != IS_OUTSIDE) {
    		drawnModel.push(vcells);
    		pressed_x = x;
        	pressed_y = y;
        	drawnModel.changeCellState(x, y);
    	}
    }
    public void mouseReleased(MouseEvent e) {
    	pressed_x = IS_OUTSIDE;
    	pressed_y = IS_OUTSIDE;
    }
    public void mouseDragged(MouseEvent e) {
    	int x = xPos(e.getX()),y = yPos(e.getY());
    	if(x != IS_OUTSIDE && y != IS_OUTSIDE && (pressed_x != x || pressed_y != y) && (dragged_x != x || dragged_y != y) && ((pressed_x != IS_OUTSIDE || pressed_y != IS_OUTSIDE))) {
        	drawnModel.changeCellState(x, y);
        	dragged_x = x;
        	dragged_y = y;
        	pressed_x = IS_DRAGGED;
        	pressed_y = IS_DRAGGED;
    	}
    }
    public void mouseMoved(MouseEvent e) {
    }
    
    
    private int xPos(int getX) {
    	int squareLen = squareLen();
    	int x = IS_OUTSIDE;
    	for(int i = 0;i < cols;i++) {
    		if(squareWidth() + squareLen * i < getX && squareWidth() + squareLen * (i + 1) > getX) {
    			x = i;
    			break;
    		}
    	}
    	return x;
    }
    
    private int yPos(int getY) {
    	int squareLen = squareLen();
    	int y = IS_OUTSIDE;
    	for(int i = 0;i < rows;i++) {
    		if(squareHeight() + squareLen * i < getY && squareHeight() + squareLen * (i + 1) > getY) {
    			y = i;
    			break;
    		}
    	}
    	return y;
    }
    
    
    
    private int squareLen() {
    	int tate = (this.getHeight() - 50) / rows;
    	int yoko = (this.getWidth() - 50) / cols;
    	int width = getWidth();
    	int height = getHeight();
   
    	if(tate * cols > width) return yoko;
    	else if(yoko * rows > height) return tate;
    	else return (tate > yoko) ? tate : yoko;
    }

	private int squareWidth() {
    	return (getWidth() - squareLen() * cols) / 2;
	}
	
	private int squareHeight() {
		return (getHeight() - squareLen() * rows) / 2;
    }

    
    
}
