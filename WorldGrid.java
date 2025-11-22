import java.util.concurrent.ThreadLocalRandom;
import java.lang.Exception;

class WorldGrid {
    private final int size;
    private int grid[][];
    private int[][] gridBuffer;
    final private int ALIVE = 1;
    final private int DEAD = 0;

    public WorldGrid(int size, double p_value) throws Exception{
        this.size = size;
        this.grid = new int[size][size];
        this.gridBuffer = new int[size][size];
        initializeGrid(p_value);
    }

    public WorldGrid() throws Exception{
        // Default constructor sets the size to 10 where 50% of the cells on average are
        // alive.
        this(10, 0.5);
    }

    public int getCell(int x, int y) throws Exception {
        if (x >= size || x < 0 || y >= size || y < 0) {
            throw new Exception("Index out of bounds");
        }
        return this.grid[x][y];
    }

    public void setCell(int x, int y, int value) throws Exception {
        if (x >= size || x < 0 || y >= size || y < 0) {
            throw new Exception("Index out of bounds");
        }
        if (value != 1 && value != 0) {
            throw new Exception("Cell state can only take value 0 or 1 but encountered " + value);
        }
        this.grid[x][y] = value;
    }

    public int getBufferCell(int x, int y) throws Exception {
        if (x >= size || x < 0 || y >= size || y < 0) {
            throw new Exception("Index out of bounds");
        }
        return this.gridBuffer[x][y];
    }

    public void setBufferCell(int x, int y, int value) throws Exception {
        if (x >= size || x < 0 || y >= size || y < 0) {
            throw new Exception("Index out of bounds");
        }
        if (value != 1 && value != 0) {
            throw new Exception("Cell state can only take value 0 or 1 but encountered " + value);
        }
        this.gridBuffer[x][y] = value;
    }

    private void initializeGrid(double p_value) throws Exception{
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int randomNum = ThreadLocalRandom.current().nextInt(0, 100);
                int cellState = randomNum < ((int) (p_value * 100)) ? ALIVE : DEAD;
                setCell(i, j, (int) cellState);
            }
        }
    }

    public void printWorld() throws Exception{
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(getCell(i, j) + " ");
            }
            System.out.print("\n");
        }
    }

    private void updateBufferGrid() throws Exception{
        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                setBufferCell(i, j, getCell(i, j));
            }
        }
    }

    private int getNeighborCount(int i, int j) throws Exception{
        int neighbors = 0;
        if(i > 0){
            neighbors += getBufferCell(i - 1, j);
            if(j > 0){
                neighbors += getBufferCell(i - 1, j - 1);
                neighbors += getBufferCell(i, j - 1);
            }
            if(j < size - 1){
                neighbors += getBufferCell(i - 1, j + 1);
                neighbors += getBufferCell(i, j + 1);
            }
        }
        if(i < size - 1){
            neighbors += getBufferCell(i + 1, j);
            if(j > 0){
                neighbors += getBufferCell(i + 1, j - 1);
                neighbors += getBufferCell(i, j - 1);
            }
            if(j < size - 1){
                neighbors += getBufferCell(i + 1, j + 1);
                neighbors += getBufferCell(i, j + 1);
            }
        }
        return neighbors;
    }

    public void step() throws Exception{
        updateBufferGrid();

        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                int currentCell = getBufferCell(i, j);
                int neighbors = getNeighborCount(i, j);

                if(currentCell == 1){
                    if(neighbors < 2 || neighbors > 3){
                        // current live cell dies.
                        setCell(i, j, DEAD);
                    }
                }else{
                    if (neighbors == 3){
                        // becomes alive.
                        setCell(i, j, ALIVE);
                    }
                }
            }
        }
    }
}