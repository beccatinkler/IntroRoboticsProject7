import lejos.nxt.Button;
import lejos.nxt.LCD;
import lejos.nxt.SensorPort;
import lejos.robotics.subsumption.Arbitrator;
import lejos.robotics.subsumption.Behavior;

public class BumperCar 
{

	/**
	 * Intro to behavior programming
	 */
	public static void main(String[] args) 
	{
		// Display program name
		LCD.drawString("Follow Line", 0, 0);
		LCD.drawString("Color Sensor", 0, 1);
													
		// Wait for button press to start and clear screen
		Button.waitForPress();
		LCD.clear();
		
		// Behaviors
		while (!Button.ESCAPE.isPressed()) {
		Behavior b1 = new DriveForward();
		Behavior b2 = new BatteryLow(6.5f);
		Behavior b3 = new HitWall(SensorPort.S1, SensorPort.S4);
		Behavior b4 = new StopProj();
		Behavior [] bArray = {b1, b2, b3, b4};
		Arbitrator arby = new Arbitrator(bArray);
		arby.start();
		}
	}

}
