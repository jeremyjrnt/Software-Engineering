public class State {

    public Board board;
    public Board winningBoard;
    public static final int UP = 0;
    public static final int DOWN = 1;
    public static final int RIGHT = 2;
    public static final int LEFT = 3;
    public static final int ALL_ACTIONS = 4;
    public static final int POSSIBLE = 1;
    public static final int IMPOSSIBLE = 0;


    /** Constructs a state receiving his board and his appropriate winning board */
    public State(Board tiles, Board winningBoard) {
        this.board = tiles;
        this.winningBoard = winningBoard;
    }

    /** Constructs a state receiving a board  */
    public State(Board tiles) {
        this.board = tiles;
        this.winningBoard = tiles.winningBoard(tiles.getNumRow(), tiles.getNumCol());
    }

    /** Copy the actual State and returns a new one  */
    public State copyState() {
        return new State(this.board.copyBoard(),this.winningBoard);
    }

    /** Checks if the actual State is the target State  */
    public boolean isGoal() {
        return this.board.equals(this.winningBoard);
    }

    /** Gathers in an array all the possible actions at the actual State  */
    public Action[] actions() {
        int[] possibleDirections = {POSSIBLE,POSSIBLE,POSSIBLE,POSSIBLE};
        int counterOfPossibilities = ALL_ACTIONS;

        int rowOfZero = this.board.getRowOfZero();
        int colOfZero = this.board.getColOfZero();
        int numRow = this.board.getNumRow();
        int numCol = this.board.getNumCol();

        if(rowOfZero==0) {
            possibleDirections[DOWN]=IMPOSSIBLE;
            counterOfPossibilities--;
        }
        if(rowOfZero==numRow-1) {
            possibleDirections[UP]=IMPOSSIBLE;
            counterOfPossibilities--;
        }
        if(colOfZero==0) {
            possibleDirections[RIGHT]=IMPOSSIBLE;
            counterOfPossibilities--;
        }
        if(colOfZero==numCol-1) {
            possibleDirections[LEFT]=IMPOSSIBLE;
            counterOfPossibilities--;
        }

        Action[] possibleActions = new Action[counterOfPossibilities];

        Direction[] totalDirections = {Direction.up, Direction.down, Direction.right, Direction.left};

        Tile[] tiles = new Tile[counterOfPossibilities];
        for (int i=0;i<counterOfPossibilities;i++)
            tiles[i]= new Tile(-1);


        int index = 0;
        if(possibleDirections[UP]==POSSIBLE) {
            board.tiles[rowOfZero+1][colOfZero].copyTile();
            tiles[index] = board.tiles[rowOfZero+1][colOfZero].copyTile();
            possibleActions[index] = new Action(tiles[index], totalDirections[0]);
            index++;
        }
        if(possibleDirections[DOWN]==POSSIBLE) {
            tiles[index] = board.tiles[rowOfZero-1][colOfZero].copyTile();;
            possibleActions[index] = new Action(tiles[index], totalDirections[1]);
            index++;
        }
        if(possibleDirections[RIGHT]==POSSIBLE) {
            tiles[index] = board.tiles[rowOfZero][colOfZero-1].copyTile();;
            possibleActions[index] = new Action(tiles[index], totalDirections[2]);
            index++;
        }
        if(possibleDirections[LEFT]==POSSIBLE) {
            tiles[index] = board.tiles[rowOfZero][colOfZero+1].copyTile();;
            possibleActions[index] = new Action(tiles[index], totalDirections[3]);
        }
        return possibleActions;
    }

    /** Operates the action on the current State and returns the new one  */
    public State result(Action action) {

        State newState = this.copyState();

        if (action==null)
            return newState;

        if(action.getDirection().equals(Direction.up)) {
            newState.board.moveTileToEmpty(board.getRowOfZero()+1, board.getColOfZero());
        }

        if(action.getDirection().equals(Direction.down)) {
            newState.board.moveTileToEmpty(board.getRowOfZero()-1, board.getColOfZero());
        }

        if(action.getDirection().equals(Direction.right)) {
            newState.board.moveTileToEmpty(board.getRowOfZero(), board.getColOfZero()-1);
        }

        if(action.getDirection().equals(Direction.left)) {
            newState.board.moveTileToEmpty(board.getRowOfZero(), board.getColOfZero()+1);
        }

        return newState;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof State)) {
            return false;
        }
        State state = (State) other;
        return board.equals(state.board);
    }

    @Override
    public int hashCode() {
        return board.hashCode();
    }
}