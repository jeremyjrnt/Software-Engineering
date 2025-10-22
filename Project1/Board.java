import java.util.Arrays;

public class Board {
    public Tile[][] tiles;
    public int numRow;
    public int numCol;
    public int rowOfZero;
    public int colOfZero;


    /** Returns the amount of rows in the current board */
    public int getNumRow() {
        return this.numRow;
    }

    /** Returns the amount of columns in the current board */
    public int getNumCol() {
        return this.numCol;
    }

    /** Returns the row number of the empty Tile in the current board */
    public int getRowOfZero() {
        return this.rowOfZero;
    }

    /** Returns the column number of the empty Tile in the current board */
    public int getColOfZero() {
        return this.colOfZero;
    }

    /** Sets the amount of rows in the current board */
    public void setNumRow(int numRow) {
        this.numRow = numRow;
    }

    /** Sets the amount of columns in the current board */
    public void setNumCol(int numCol) {
        this.numCol = numCol;
    }

    /** Sets the row number of the empty Tile in the current board */
    public void setRowOfZero(int rowOfZero) {
        this.rowOfZero = rowOfZero;
    }

    /** Sets the column number of the empty Tile in the current board */
    public void setColOfZero(int colOfZero) {
        this.colOfZero = colOfZero;
    }

    /** Translates the string into a Tile Matrix */
    public Tile[][] stringToTileBoard(String boardString) {
        String[] arrayOfRows = boardString.split("\\|");

        int numRow = arrayOfRows.length;
        int numCol = arrayOfRows[0].split(" ").length;


        setNumRow(numRow);
        setNumCol(numCol);

        Tile[][] tiles = new Tile[numRow][numCol];

        for (int i = 0; i < numRow; i++) {
            String[] tempArray = arrayOfRows[i].split(" ");
            for (int j = 0; j < numCol; j++) {
                if(Integer.parseInt(tempArray[j])==0) {
                    setRowOfZero(i);
                    setColOfZero(j);

                }
                tiles[i][j] = new Tile(Integer.parseInt(tempArray[j]));
            }
        }
        return tiles;
    }

    /** Constructs the Board, receiving the String defining the values of the Tiles */
    public Board(String boardString) {
        this.tiles = stringToTileBoard(boardString);
    }

    /** Constructs a Board, receiving the amount of rows and columns */
    public Board(int numRow, int numCol) {
        this.numRow = numRow;
        this.numCol = numCol;
        Tile[][] newtiles = new Tile[numRow][numCol];
        this.tiles = newtiles;
    }


    /** Copies the current board and returns a new one */
    public Board copyBoard(){
        Board newBoard = new Board(this.numRow,this.numCol);

        newBoard.setRowOfZero(this.rowOfZero);
        newBoard.setColOfZero(this.colOfZero);

        for (int i = 0; i<numRow;i++){
            for (int j = 0;j<numCol;j++){
                newBoard.tiles[i][j] = this.tiles[i][j].copyTile();
            }
        }
        return newBoard;
    }

    /** Creates the winning board of the defined size */
    public Board winningBoard(int numRow, int numCol) {

        Board winningBoard = new Board(numRow, numCol);

        Tile[][] winningBoardTiles = new Tile[numRow][numCol];

        for(int i=0; i<numRow; i++) {
            for(int j=0; j<numCol; j++) {

                if(i==numRow-1 && j==numCol-1) {
                    winningBoardTiles[i][j] = new Tile(0);
                }

                else winningBoardTiles[i][j] = new Tile((i*numCol) + (j+1));
            }
        }
        winningBoard.tiles = winningBoardTiles;
        return winningBoard;
    }

    /** Operates the Tile movement into the location of the empty Tile */
    public void moveTileToEmpty(int row, int col) {
        tiles[rowOfZero][colOfZero].setValue(tiles[row][col].getValue());
        tiles[row][col].setValue(0);
        setRowOfZero(row);
        setColOfZero(col);
    }


    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Board)) {
            return false;
        }
        Board board = (Board) other;
        return Arrays.deepEquals(tiles, board.tiles);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(tiles);
    }
}
