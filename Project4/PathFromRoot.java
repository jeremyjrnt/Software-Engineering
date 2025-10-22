/** The PathFromRoot Class is the class that contains the doesPathExist function.*/
public class PathFromRoot {

    /** The doesPathExist function goes through all the possibilities of path
     * in the binary tree until it finds a continuous path that gives us the wanted string.
     * This method uses recursion and returns true if the binary tree contains the string
     * in a continuous way and returns false if not.
     * @param root is the root node of the binary tree we enter to look into it.
     * @param str is the world we want to check if it appears among the binary tree.
     * @return true if the word is found in a continuous way, returns false if the
     * word isn't found.
     * */
    public static boolean doesPathExist(BinNode<Character> root, String str) {
        //The stop condition that is trivial
        if(str.length()==0)
            return true;

        // Check if the node data is the same as the first character of the word.
        // The function does all the possibilities of path and stops the current possibility
        // if we found a character that doesn't match the word.
        if (root.getData().equals(str.charAt(0)))
            return doesPathExist(root.getLeft(), str.substring(1))
                    || doesPathExist(root.getRight(), str.substring(1));

        return false;
    }
}