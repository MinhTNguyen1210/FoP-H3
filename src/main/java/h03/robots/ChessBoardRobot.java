package h03.robots;

import fopbot.RobotFamily;
import h03.RobotSynchronizer;

public class ChessBoardRobot extends MultiFamilyRobot {
    /**
     *Creates a new {@link ChessBoardRobot},extending the {@link MultiFamilyRobot} class with the given parameters.
     *
     * @param x   the x coordinate of the {@link ChessBoardRobot}
     * @param y   the y coordinate of the {@link ChessBoardRobot}
     * @param initialEven   the initial robot family for even-sum coordinates
     * @param initialOdd    the initial robot family for odd-sum coordinates
     */
    public ChessBoardRobot(int x, int y, RobotFamily initialEven, RobotFamily initialOdd) {
        super(x, y, new RobotFamily[]{
            /**
             * The selection of initialEven or initialOdd is based on whether the sum of x and y is even or odd,
             * then the robot can change color to either black or white reflecting a chessboard-like pattern.
             * If (x + y) % 2 == 0, then the first element is initialEven and the second element is initialOdd,
             * then it swaps, and the first element becomes initialOdd and the second element becomes initialEven.
             *
            */
            ((x + y) % 2 == 0) ? initialEven : initialOdd,
            ((x + y) % 2 == 0) ? initialOdd : initialEven
        });
    }

    /**
     * this method creates a ChessBoardRobot with the specified coordinates and default initial robot families.
     *
     * @param x  the x coordinate of the{@link ChessBoardRobot}
     * @param y  the y coordinate of the {@link ChessBoardRobot}
     */
    public ChessBoardRobot(int x, int y) {
        this(x, y, RobotFamily.SQUARE_BLACK, RobotFamily.SQUARE_WHITE);
    }
}

