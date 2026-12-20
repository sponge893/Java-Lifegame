package lifegame;
import java.util.ArrayList;

public class BoardModel {
	private static final int MEM_UPPER = 32;
	private int cols;
	private int rows;
	private boolean[][] cells;
	private ArrayList<BoardListener> listeners;
	private ArrayList<boolean[][]> cellMemory;
	
	public BoardModel(int c, int r) {
		cols = c;
		rows = r;
		cells = new boolean[rows][cols];
		cellMemory = new ArrayList<>();
		listeners = new ArrayList<BoardListener>();
	}
	
	public int getCols() {
		return cols;
	}
	
	public int getRows() {
		return rows;
	}
			
	
	public static void main(String[] args) {
		BoardModel model = new BoardModel(12, 12);
	}
	
	public void printForDebug() {
		for(int i = 0;i < rows;i++) {
			for(int j = 0;j < cols;j++) {
				if(cells[i][j] == true) {
					System.out.print('*');
				}else System.out.print('.');
			}
			System.out.println();
		}
		System.out.println();
	}
	
	
	synchronized public void changeCellState(int x, int y) {
		if(cells[y][x] == false) cells[y][x] = true;
		else cells[y][x] = false;
		fireUpdate();
	}
	
	
	//Chapter 5(最初は6の内容)
	synchronized public void next() {
		boolean[][] vcells = new boolean[rows][cols];
		copy(vcells);
		push(vcells);
		for(int i = 0;i < rows;i++) {
			for(int j = 0;j < cols;j++) {
				int aroundLives = numOfLife(vcells,j,i);
				if(vcells[i][j] == true) {
					if(aroundLives != 2 && aroundLives != 3) {
						changeCellState(j,i);
					}
				}else {
					if(aroundLives == 3) changeCellState(j,i);
				}
			}
		}
	}
	
	synchronized private int numOfLife(boolean[][] vcells, int x, int y) {
		int prex = x - 1,prey = y - 1,posx = x + 1,posy = y + 1;
		if(x == 0) prex= 0;
		if(x == cols - 1) posx = cols - 1;
		if(y == 0) prey = 0;
		if(y == rows - 1) posy = rows - 1;
		
		int sum = 0;
		for(int i = prey;i <= posy;i++) {
			for(int j = prex;j <= posx;j++) {
				if(vcells[i][j] == true && (i != y || j != x)) sum++;
			}
		}
		return sum;
	}
	
	
	
	//Chapter 6
	synchronized public void undo() {
		if(!cellMemory.isEmpty()) {
			for(int i = 0;i < rows;i++) {
				for(int j = 0;j < cols;j++) {
					if(cellMemory.get(cellMemory.size() - 1)[i][j] == false) cells[i][j] = false;
					else cells[i][j] = true;
				}
			}
			cellMemory.remove(cellMemory.size() - 1);
			fireUpdate();
		}
	}
	
	public boolean isUndoable() {
		if(cellMemory.isEmpty()) return false;
		else return true;
	}
	
	
	
	//Chapter 4
	public void addListener(BoardListener listener) {
		listeners.add(listener);	
	}
	
	private void fireUpdate() {
		for(BoardListener listener:listeners) {
			listener.updated(this);
		}
	}
	
	
	//Chapter 7
	synchronized public boolean isAlive(int x, int y) {
		return cells[y][x];
    }
	
	public void push(boolean[][] vcells) {
		if(cellMemory.size() == MEM_UPPER) {
			for(int i= 0;i < MEM_UPPER - 1;i++) {
				cellMemory.set(i, cellMemory.get(i+1));
			}
		}
		cellMemory.add(vcells);
	}
	
	public void copy(boolean[][] vcells) {
		for(int i = 0;i < rows;i++) {
			for(int j = 0;j < cols;j++) {
				if(cells[i][j] == false) vcells[i][j] = false;
				else vcells[i][j] = true;
			}
		}
	}

}
