package justanotherchessgame.util;

/**
 * Class used to represent the pair of coordinates of a piece or cell of the chessboard.
 */
public class Point {
    public int x;
    public int y;

    /**
     * Class constructor used to create a new point given its coordinates.
     * @param x is the first coordinate of the point.
     * @param y is the second coordinate of the poiunt.
     */
    public Point(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Second class constructor used to create a point copy of a given point.
     * @param point is the point to copy.
     */
    public Point(final Point point) {
        x = point.getX();
        y = point.getY();
    }

    /**
     * Getter of the class used to get the first coordinate of the point.
     * @return the first coordinate of the point.
     */
    public final int getX() {
        return x; 
    }

    /**
     * Setter of the class used to set the first coordinate of the point.
     * @param x is the coordinate that will be set.
     */
    public final void setX(final int x) {
        this.x = x; 
    }

    /**
     * Getter of the class used to get the first coordinate of the point.
     * @return the second coordinate of the point.
     */
    public final int getY() {
        return y; 
    }

    /**
     * Setter of the class used to set the second coordinate of the point.
     * @param y is the coordinate that will be set.
     */
    public final void setY(final int y) {
        this.y = y; 
    }

    /**
     * Function used to know if a point is on board or not.
     * @return true if the point is on board, false otherwise.
     */
    public final boolean onBoard() {
        return (x < 8 && x >= 0 && y < 8 && y >= 0);
    }

    /**
     * Function used to sum two points.
     * @param a is the first point to sum.
     * @param b is the second point to sum.
     * @return the sum of the points.
     */
    public static Point sum(final Point a, final Point b) {
        return new Point(a.getX() + b.getX(), a.getY() + b.getY());
    }

    /**
     * Function used to subtract two points.
     * @param a is the first point to subtract.
     * @param b is the second point to subtract.
     * @return the difference of the points.
     */
    public static Point subtract(final Point a, final Point b) {
        return new Point(a.getX() - b.getX(), a.getY() - b.getY());
    }

    /**
     * Function used to multiply two points.
     * @param a is the first point to multiply.
     * @param k is the second value of the multiplication.
     * @return the multiplication of the points.
     */
    public static Point mul(final Point a, final int k) {
        return new Point(a.getX() * k, a.getY() * k);
    }

    @Override
    public final boolean equals(final Object obj) {
        return (obj instanceof Point && this.x == ((Point) obj).x && this.y == ((Point) obj).y);
    }

    @Override
    public final int hashCode() {
        return 0;

    }

    @Override
    public final String toString() {
        return "(" + x + ", " + y + ")";
    }
}
