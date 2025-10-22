public class Tile {

    public int value;

    /** Constructs a Tile receiving his value  */
    public Tile(int value) {
        this.value = value;
    }

    /** Copies the current tile and returns a new one  */
    public Tile copyTile(){
        return new Tile(this.value);
    }

    /** Sets the value of the current tile  */
    public void setValue(int value){
        this.value = value;
    }

    /** Returns the value of the current tile  */
    public int getValue(){
        return this.value;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Tile)) {
            return false;
        }
        Tile tile = (Tile) other;
        return value == tile.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}