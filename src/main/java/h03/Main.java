package h03;

import fopbot.Direction;
import fopbot.Robot;
import fopbot.RobotFamily;
import fopbot.World;
import h03.robots.ChessBoardRobot;
import h03.robots.MultiFamilyRobot;
import h03.robots.RGBRobot;

/**
 * Main entry point in executing the program.
 */
public class Main {
    /**
     * Main entry point in executing the program.
     *
     * @param args program arguments, currently ignored
     */
    public static void main(String[] args) {
        World.setVisible(true);
        runExercise();
    }

    /**
     * Runs a sample exercise involving various types of robots and their movement synchronization.
     * "Multi-Family Robot" - use any position and any array of robot families with at least three different robot families
     * then move this robot at least once more than the number of robot families it has.
     *
     * 2 "RGB Robots", each using an arbitrary position and different values for inverted
     * then move these two robots at least four times each.
     *
     * 4 "Chess Board Robots" - fill a rectangular area and there are at least two free spaces above the top Chess Board Robots.
     * Use the two parameter constructor. Move these robots at least twice each.
     *
     * "Robot Synchronizer", using any previously created robots.
     * Set any position and direction for the Robot Synchronizer. Then call the sync method.
     */
    public static void runExercise(){
        RobotFamily [] robotFamilies = {RobotFamily.SQUARE_PURPLE, RobotFamily.SQUARE_BLACK, RobotFamily.SQUARE_ORANGE};
        MultiFamilyRobot multiFamilyRobot = new MultiFamilyRobot(1,0,robotFamilies);
            for (int i=0; i<5; i++){
                multiFamilyRobot.move();
            }

        RGBRobot rgbRobot1 = new RGBRobot(2,2,true);
        RGBRobot rgbRobot2 = new RGBRobot(3,2,false);
        for (int i=0; i<5; i++){
            rgbRobot1.move();
            rgbRobot2.move();
        }
        ChessBoardRobot chessBoardRobot1 = new ChessBoardRobot(4,2,RobotFamily.SQUARE_BLACK,RobotFamily.SQUARE_WHITE);
        ChessBoardRobot chessBoardRobot2 = new ChessBoardRobot(5,2,RobotFamily.SQUARE_BLACK,RobotFamily.SQUARE_WHITE);
        ChessBoardRobot chessBoardRobot3 = new ChessBoardRobot(6,2,RobotFamily.SQUARE_BLACK,RobotFamily.SQUARE_WHITE);
        ChessBoardRobot chessBoardRobot4 = new ChessBoardRobot(7,2,RobotFamily.SQUARE_BLACK,RobotFamily.SQUARE_WHITE);

        for (int i=0; i<5; i++){
            chessBoardRobot1.move();
            chessBoardRobot2.move();
            chessBoardRobot3.move();
            chessBoardRobot4.move();
        }
        Robot[] robots = {multiFamilyRobot, rgbRobot1, rgbRobot2, chessBoardRobot1, chessBoardRobot2, chessBoardRobot3, chessBoardRobot4};
        RobotSynchronizer synchronizer = new RobotSynchronizer(robots);

        synchronizer.setX(3);
        synchronizer.setY(1);
        synchronizer.setDirection(Direction.RIGHT);
        synchronizer.sync(robots,3,1,Direction.RIGHT);


    }
}
