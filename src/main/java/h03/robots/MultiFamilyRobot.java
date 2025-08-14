package h03.robots;

import fopbot.Robot;
import fopbot.RobotFamily;
import fopbot.World;

import java.awt.*;

public class MultiFamilyRobot extends Robot{
    /**
     * Creates a new {@link MultiFamilyRobot},extending the {@link Robot} class with the given parameters.
     *
     * @param x   the x coordinate of the {@link MultiFamilyRobot}
     * @param y   the y coordinate of the {@link MultiFamilyRobot}
     * @param families  the first robot family in the array to store different robot families {@link RobotFamily}
     */
    private RobotFamily [] families;
    private int currentIndex;
    public MultiFamilyRobot(int x, int y, RobotFamily[] families){
        super(x,y, families[0]);
        /**
         * Check if the provided array of families is not null and has at least one element
         * and then initialize the 'families' variable with the provided array.
         */
        if (families != null || families.length >0) {
            this.families = families;
        }
        this.currentIndex=0;
    }

    /**
     * This method switch robot family to the next robot family in the array,
     * then if "currentIndex" is at the last index of the families array, we set ourselves to the first index,
     * then the method "setRobotFamily()"sets the current robot family using the updated currentIndex.
     */
    public void exchange(){
        currentIndex= (this.currentIndex +1) % families.length;
        setRobotFamily(families[currentIndex]);
    }

    /**
     * This method move the robot including the exchange of robot family.
     */
    public void move(){
        super.move();
        exchange();
    }

    /**
     * this method move the robot and optionally exchange the robot family.
     *
     * @param exchange  check if the "exchange" true is, then perform the exchange of the robot family
     */
    public void move(boolean exchange){
        super.move();
        if (exchange){
            exchange();
        }
    }
}
