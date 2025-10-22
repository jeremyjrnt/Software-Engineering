import java.util.Date;


public interface TaskIterable extends Iterable<Task> {

   /** The setScanningDueDate function
    * @param newDate the maximum date of the Task we want,
    * null if this condition is not required*/
   void setScanningDueDate(Date newDate);
}


