public class Node {
    public final Node parent;
    public final Action lastAction;
    public State state;
    public Board winningBoard;
    public int numRow;
    public int numCol;
    public int heuristic;

    /**
     * Constructs a Node, receiving a State, the last action that brought to the current node
     * and the parent node.
     */
    public Node(State state, Action action, Node parent) {
        this.state = state;
        this.lastAction = action;
        this.parent = parent;
        this.numCol = state.board.numCol;
        this.numRow = state.board.numRow;
    }

    /** Returns the State of the current node  */
    public State getState() {
        return this.state;
    }

    /** Returns the last action of the current node  */
    public Action getAction() {
        return this.lastAction;
    }

    /** Returns the parent node of the current node  */
    public Node getParent() {
        return this.parent;
    }

    /** Returns the heuristic value of the current node  */
    public int getHeuristic() {
        return this.heuristic;
    }

    /** Sets the heuristic value of the current node  */
    public void setHeuristic(int heuristic) {
        this.heuristic = heuristic;
    }


    /** Absolute function to compute distance between Tiles  */
    public int abs(int num) {
        if(num<0)
            return (-num);
        else return num;
    }

    /** Create an array of new Nodes the actual Node can go  */
    public Node[] expand() {
        Action[] possibleActions = this.state.actions();
        int numOfPossibleActions = possibleActions.length;
        int newNodesLength = numOfPossibleActions;

        if (!(lastAction == null)) newNodesLength--;

        Node[] newNodes = new Node[newNodesLength];

        int index = 0;
        for (int i = 0; i < numOfPossibleActions; i++) {

            if (!(lastAction == null)) {
                if (this.lastAction.direction.equals(Direction.up) && possibleActions[i].direction.equals(Direction.down))
                    continue;
                if (this.lastAction.direction.equals(Direction.down) && possibleActions[i].direction.equals(Direction.up))
                    continue;
                if (this.lastAction.direction.equals(Direction.right) && possibleActions[i].direction.equals(Direction.left))
                    continue;
                if (this.lastAction.direction.equals(Direction.left) && possibleActions[i].direction.equals(Direction.right))
                    continue;
            }

            newNodes[index] = new Node(this.state.result(possibleActions[i]), possibleActions[i], this);
            newNodes[index].setHeuristic(this.heuristic);
            newNodes[index].heuristic = newNodes[index].heuristicValue();
            index++;
        }
        return newNodes;
    }

    /**
     * We used the Manhattan's distance method to compute the Heuristic value,
     * it computes the distance between the current location of each Tile and
     * the location it should be. It sums up the difference in row and the
     * difference in column for each of them.
     */
    public int heuristicValue() {

        int heuristicValue=0;

        if (this.getAction() == null) {
            for (int i = 0; i < numRow; i++) {
                 for (int j = 0; j < numCol; j++) {
                    if (state.board.tiles[i][j].getValue() == 0) {
                        continue;
                    }
                    int currentValue = state.board.tiles[i][j].getValue() - 1;

                    int differenceInRow = abs(i - (currentValue / numCol));
                    int differenceInCol = abs(j - (currentValue % numCol));

                    heuristicValue += differenceInRow + differenceInCol;
                }
            }
        }

        else {
            int value = lastAction.tile.getValue() - 1;
            int lastRow = state.board.getRowOfZero();
            int lastCol = state.board.getColOfZero();
            int newRow = lastRow;
            int newCol = lastCol;

            if(lastAction.getDirection().equals(Direction.up))
                newRow--;
            if(lastAction.getDirection().equals(Direction.down))
                newRow++;
            if(lastAction.getDirection().equals(Direction.left))
                newCol--;
            if(lastAction.getDirection().equals(Direction.right))
                newCol++;

            int lastDiffInRow = abs(lastRow - (value / this.numCol));
            int lastDiffInCol = abs(lastCol - (value % this.numCol));

            int newDiffInRow = abs(newRow - (value / this.numCol));
            int newDiffInCol = abs(newCol - (value % this.numCol));

            heuristicValue = getHeuristic() - (lastDiffInCol + lastDiffInRow) + (newDiffInCol + newDiffInRow);
        }
        return heuristicValue;
    }
}