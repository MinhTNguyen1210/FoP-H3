package h03;

import fopbot.Direction;
import fopbot.Robot;
import fopbot.World;
import h03.robots.MultiFamilyRobot;

public class RobotSynchronizer {
    /**
     * Creates a new {@link RobotSynchronizer}
     */
    private final Robot[] robots;
    private int x = -1;
    private int y = -1;
    private Direction direction = null;

    /**
     * Constructor for RobotSynchronizer
     * @param robots  an array of Robot objects
     */
    public RobotSynchronizer(Robot [] robots){
        this.robots = robots;
    }

    /**
     * This method sets the x coordinate if x is within the bounds of the world
     *
     * @param x  the x coordinate to be set
     */
    public void setX(int x) {
        if (x>=0 && x< World.getWidth()){
            this.x = x;
        }
    }

    /**
     * This method sets the y coordinate if y is within the bounds of the world
     *
     * @param y  the y coordinate to be set
     */
    public void setY(int y) {
        if (y>=0 && y< World.getHeight()){
            this.y = y;
        }
    }

    /**
     * This method sets the direction if it is not null
     *
     * @param direction the direction to be set
     */
    public void setDirection(Direction direction){
        if (direction != null) {
            this.direction = direction;
        }
    }

    /**
     * This method synchronizes the positions and directions of the robots.
     *
     * @param robots  an array of Robot objects to be synchronized.
     * @param x       the x coordinate to move robots to.
     * @param y       the y coordinate to move robots to.
     * @param direction  the direction to orient the robots.
     */
    public void sync(Robot[] robots, int x, int y, Direction direction) {
        if ( x>=0 && x<World.getWidth() && y>=0 && y<World.getHeight() && direction != null){
            /**
             * check if x,y and direction are valid
             * then move the robot to the specified position
             */
            for (Robot robot:robots){
                    moveTo(robot,x,y);
                while (direction != robot.getDirection()) {
                    robot.turnLeft();
                }
            }
        }
    }

    /**
     * I create this method to move the given robot to the specified coordinates (newX, newY).
     *
     * @param robot  the Robot to be moved
     * @param newX   the x coordinate to move the robot to
     * @param newY   the y coordinate to move the robot to
     */
    public void moveTo(Robot robot,int newX, int newY){
        /**
         * "currentX", "currentY" - get the current coordinates of the robot.
         */
        int currentX = robot.getX();
        int currentY = robot.getY();
        /**
         *the robot must orient the place where the robot should go(newX, newY),
         * then move the robot horizontally to the newX coordinate and vertically to the newY coordinate
         */
        while (currentX < newX){
            /**
             * Turn the robot to right if not already facing right and move the robot one step to the right.
             */
            while (!robot.isFacingRight()){
                robot.turnLeft();
            }
            robot.move();
            currentX++;
        }
        while (currentX > newX){
            while (!robot.isFacingLeft()){
                /**
                 * Turn the robot to left if not already facing left and move the robot one step to the left.
                 */
                robot.turnLeft();
            }
            robot.move();
            currentX--;
        }
        while (currentY < newY){
            while (!robot.isFacingUp()){
                /**
                 * Turn the robot if not already facing up and move the robot one step up
                 */
                robot.turnLeft();
            }
            robot.move();
            currentY++;
        }
        while (currentY > newY){
            while (!robot.isFacingDown()){
                /**
                 * Turn the robot if not already facing down and move the robot one step down
                 */
                robot.turnLeft();
            }
            robot.move();
            currentY--;
        }
    }
}
