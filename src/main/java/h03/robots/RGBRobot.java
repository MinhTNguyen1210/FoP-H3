package h03.robots;

import fopbot.Robot;
import fopbot.RobotFamily;
import h03.RobotSynchronizer;

public class RGBRobot extends MultiFamilyRobot {
    /**
     * Creates a new {@link RGBRobot},extending the {@link MultiFamilyRobot} class with the given parameters.
     *
     * @param x   the x coordinate of the {@link RGBRobot}
     * @param y   the y coordinate of the {@link RGBRobot}
     * @param inverted  a boolean indicating whether the RGB order should be inverted.
     */
    public RGBRobot(int x, int y, boolean inverted){
        super(x,y,RGBFamilies(inverted));
    }

    /**
     * This method generates an array of RobotFamily objects
     * representing the RGB order based on the 'inverted' parameter.
     * This method is "private static" because it does not involve any OOP or "RBGRobot" has no object.
     *
     * @param inverted   boolean flag indicating whether the RGB order should be inverted
     *                   if 'false' the RGB will be in some order and if 'true' the RGB will be inverted
     * @return           an array of RobotFamily objects representing the RGB order
     */
    private static RobotFamily[] RGBFamilies (boolean inverted){
        RobotFamily[] rgbFamilies;
        if (!inverted){
            rgbFamilies = new RobotFamily[]{RobotFamily.SQUARE_RED, RobotFamily.SQUARE_GREEN, RobotFamily.SQUARE_BLUE};
        } else {
            rgbFamilies = new RobotFamily[] {RobotFamily.SQUARE_BLUE, RobotFamily.SQUARE_GREEN, RobotFamily.SQUARE_RED};
        }
        return rgbFamilies;
    }

    /**
     * This method tests the RGBRobot by exchanging families three times,
     * effectively rotating through the RGB order.
     */
    public void testRGB(){
        for (int i=0; i<3; i++){
            exchange();
        }
    }
}
