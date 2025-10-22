import java.io.IOError;
import java.lang.reflect.Executable;

public class Clock {
    protected int hours;
    protected int minutes;
    public static final int MIN_BOUNDARIE = 0;
    public static final int MAX_SECONDS_MINUTES_BOUNDARIE = 59;
    public static final int MAX_HOURS_BOUNDARIE = 23;
    public static final int SECONDS_IN_HOUR = 3600;
    public static final int SECONDS_IN_MINUTE = 60;


    /**
     * The "Clock" constructor.
     *
     * @param hours, the hour we want to set.
     * @param minutes, the minute we want to set.
     */
    public Clock(int hours, int minutes) {
        setHours(hours);
        setMinutes(minutes);
    }

    /**
     * The "setHours" and "setMinutes" functions check
     * if the minutes and the hours are in the boundaries.
     *
     * @param hours gets the given hours in format integer.
     */
    public void setHours(int hours) {
        if (hours >= MIN_BOUNDARIE && hours <= MAX_HOURS_BOUNDARIE)
            this.hours = hours;
        else
            this.hours = 0;
    }

    /**
     * The "setHours" and "setMinutes" functions check
     * if the minutes and the hours are in the boundaries.
     *
     * @param minutes gets the given minutes in format integer.
     */
    public void setMinutes(int minutes) {
        if (minutes >= MIN_BOUNDARIE && minutes <= MAX_SECONDS_MINUTES_BOUNDARIE)
            this.minutes = minutes;
        else
            this.minutes = 0;
    }

    /** The "isAccurate" function.
     *
     * @return a boolean value : true if it is an "Accurate Clock"
     * or false if it's not.
     * */
    public boolean isAccurate() {
        return false;
    }

    /**
     * The "equals" function.
     *
     * @param other Object we want to compare.
     * @return boolean if the comparison is true or false.
     */
    @Override
    public boolean equals(Object other) {
        if (other==null)
            return false;
        if (!(other instanceof Clock))
            return false;

        Clock otherClock = (Clock) other;
        return this.hours == otherClock.hours
                && this.minutes == otherClock.minutes
                && this.isAccurate()==otherClock.isAccurate();
    }

    /**
     * The "hashCode" function computes the total number of seconds of the given time.
     *
     * @return The integer hashcode value of the given hour.
     */

    @Override
    public int hashCode() {
        return hours * SECONDS_IN_HOUR + minutes * SECONDS_IN_MINUTE;
    }

    /**
     * @return the given time in string format.
     */
    @Override
    public String toString() {
        if (hours < 10 && minutes < 10) {
            return "0" + hours + ":" + "0" + minutes;
        } else if (hours < 10 && minutes >= 10) {
            return "0" + hours + ":" + minutes;
        } else if (hours >= 10 && minutes < 10) {
            return hours + ":" + "0" + minutes;
        } else {
            return hours + ":" + minutes;
        }
    }
}

