import java.util.concurrent.atomic.AtomicBoolean;
import java.lang.Thread;
public class MyReentrantLock implements Lock, AutoCloseable{

    AtomicBoolean padLock;
    public int lockCloseTimes;
    Thread threadLock;


    /** The only constructor of MyReentrantLock, there we set all the
     * class characteristics.
     * We set padLock to be a boolean that will allow us to know if
     * we are in a locked situation or not.
     * We set lockCloseNum to be the number of times we locked
     * We set threadLock to be the Thread we lock on
     * */
    public MyReentrantLock() {
        this.lockCloseTimes = 0;
        this.padLock = new AtomicBoolean();
        this.threadLock = null;
    }

    /** The acquire function is the function we created in order to lock the thread on our own
     * using the yield method of the Thread class*/
    public void acquire() {
        while (tryAcquire()==false)
            Thread.yield();
    }

    /** The boolean tryAcquire function is the function we call in order to lock.
     * The function returns true if the current process could be locked and if not
     * the function will return false.*/
    public boolean tryAcquire() {
        boolean isLockfree = this.padLock.compareAndSet(false, true);

        if(!isLockfree && this.threadLock !=Thread.currentThread())
            return isLockfree;

        if(!isLockfree && this.threadLock == Thread.currentThread())
            this.lockCloseTimes +=1;

        if(isLockfree) {
            this.threadLock = Thread.currentThread();
            this.lockCloseTimes =1;
        }

        return true;
    }

    public void close()
    {
        if(Thread.currentThread() != this.threadLock)
            throw new IllegalReleaseAttempt();

        this.lockCloseTimes = 0;
        this.threadLock = null;
        this.padLock.set(false);
    }

    /** The release function releases the lock.
     * @throws IllegalReleaseAttempt if we try to release while it is actually not legal
     **/
    public void release() {
        try
        {
            if(Thread.currentThread() != this.threadLock)
                throw new IllegalReleaseAttempt();
            else if(this.lockCloseTimes <= 1)
                this.close();
            else
                this.lockCloseTimes -= 1;
        }
        catch(IllegalReleaseAttempt e) {
            throw new IllegalReleaseAttempt();
        }
    }
}