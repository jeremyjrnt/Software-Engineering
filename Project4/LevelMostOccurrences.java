import java.util.ArrayDeque;
public class LevelMostOccurrences {

    /** getLevelWithMostOccurrences is looking for the binary tree level with
     * the most times a number had been repeated. The number is received as
     * a parameter in the function.
     * @param node The node in which we start searching
     * @param number The number we are looking for to check how many times
     * he had been repeated at any level
     * @return at which level of the binary tree this number had been repeated the most
     * */
    public static int getLevelWithMostOccurrences(BinNode<Integer> node, int number) {

        BinNode<Integer> nodeTree;

        // We decided to use a Queue data structure in order to stock the nodes
        // and the data they hold
        ArrayDeque<BinNode<Integer>> firstNodeQueue = new ArrayDeque<>();
        ArrayDeque<BinNode<Integer>> secondNodeQueue = new ArrayDeque<>();

        // Our current level in the searching process
        int currentLevel = 0;

        // The level in which the number is currently repeated the most
        int maximumLevel = -1;

        // The maximum repetition counter
        int maximum = 0;

        int counter;

        secondNodeQueue.add(node);

        for (; !secondNodeQueue.isEmpty(); currentLevel++){

            ArrayDeque<BinNode<Integer>> temporary = firstNodeQueue;
            firstNodeQueue = secondNodeQueue;
            secondNodeQueue = temporary;

            for(counter=0; !firstNodeQueue.isEmpty(); counter++){
                nodeTree = firstNodeQueue.pop();

                // Check if the current node has a node on its left
                if (!(nodeTree.getLeft() == null))
                    secondNodeQueue.add(nodeTree.getLeft());

                // Check if the current node has a node on its right
                if (!(nodeTree.getRight() == null))
                    secondNodeQueue.add(nodeTree.getRight());

                // Check if the current node data has the same value
                // of the number we received as a parameter
                if (!(nodeTree.getData() == number))
                    counter--;
            }

            if (maximum < counter) {
                maximumLevel = currentLevel;
                maximum = counter;
            }
        }

        return maximumLevel;
    }
}