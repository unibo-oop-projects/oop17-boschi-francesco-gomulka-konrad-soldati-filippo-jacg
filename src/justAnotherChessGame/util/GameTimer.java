package justAnotherChessGame.util;

public class GameTimer {
	private static long begin, end, total = 0;
	 
    public static void start(){
        begin = System.currentTimeMillis();
    }
 
    public static void stop(){    	
        end = System.currentTimeMillis();
    	total += end-begin;
    }
 
    public static long getTimer() {
        return total;
    }
 
    public static double getSeconds() {
        return total / 1000.0;
    }
 
    public static double getMinutes() {
        return total / 60000.0;
    }
 
    public static double getHours() {
        return total / 3600000.0;
    }
}
