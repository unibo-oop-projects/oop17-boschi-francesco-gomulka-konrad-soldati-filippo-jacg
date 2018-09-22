package justAnotherChessGame.view;

/**
 * Interface used to create and manage a timer.
 */
public interface TimerView {
    
    /**
     * Function used to initialize the timer.
     */
    public void initializeTimer();
    
    /**
     * Function used to start the timer.
     */
    public void startTimer();
    
    /**
     * Function used to stop the timer.
     */
    public void stopTimer();
    
    /**
     * Function used to get the state of the timer: if it is running or not.
     * @return: The timer state: true is running, false is not.
     */
    public boolean getState();
}
