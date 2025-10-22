public class Action {
    public final Tile tile;
    public final Direction direction;

    /** Returns the direction of the current action */
    public Direction getDirection() {
        return this.direction;
    }


    /** Constructor of Action, which receives a tile and a direction */
    public Action(Tile tile, Direction direction) {
        this.tile = tile;
        this.direction = direction;
    }

    @Override
    public String toString() {
        String value = Integer.toString(tile.value);
        String direction = this.direction.toString();
        return "Move" + " " + value + " " + direction;
    }
}