public class AccurateClock extends Clock{
    private int seconds;


    /** Constructor of AccurateClock.
     *
     * @param hour The hour we want to set
     * @param minute The minute we want to set
     * @param seconds The seconds we want to set
     * */
    public AccurateClock(int hour, int minute, int seconds){
        super(hour,minute);
        setSeconds(seconds);
    }

    /** The "setSeconds" function checks if the given seconds
     * are in the boundaries.
     *
     * @param seconds number of the seconds of the given time
     * */
    public void setSeconds(int seconds) {
        if (seconds >= MIN_BOUNDARIE && seconds <= MAX_SECONDS_MINUTES_BOUNDARIE)
            this.seconds = seconds;
        else
            this.seconds = 0;
    }

    /** The "isAccurate" function.
     *
     * @return a boolean value : true if it is an "Accurate Clock"
     * or false if it's not.
     * */
    public boolean isAccurate() {
        return true;
    }

    /** The "equals" function.
     *
     * @param other The object we want to compare with
     * @return a boolean value : true if they are equals
     * or false if they aren't.
     * */
    @Override
    public boolean equals(Object other) {
        if (other==null)
            return false;
        if (!(other instanceof AccurateClock))
            return false;

        AccurateClock otherClock = (AccurateClock) other;
        return this.hours == otherClock.hours
                && this.minutes == otherClock.minutes
                && this.seconds == otherClock.seconds
                && this.isAccurate() == otherClock.isAccurate();
    }

    /** The "hashCode" function computes the total number of seconds of the given time.
     *
     * @return The integer hashcode value of the given hour.
     * */
    @Override
    public int hashCode() {
        return hours * SECONDS_IN_HOUR + minutes * SECONDS_IN_MINUTE + seconds;
    }

    /** The "toString" function
     *
     * @return number of seconds in string format.
     * */
    @Override
    public String toString(){
        if(seconds < 9)
            return super.toString() + ":" + "0" + this.seconds;
        else
            return super.toString() + ":" + this.seconds;
    }
}
