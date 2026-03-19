import lejos.nxt.*;
import lejos.robotics.subsumption.*;

public class HitWall implements Behavior 
{
	private TouchSensor touch;
	private UltrasonicSensor sonar;
	private boolean suppressed = false;
	
	public HitWall(SensorPort touchPort, SensorPort sonarPort)
	{
		sonar = new UltrasonicSensor( sonarPort );
		touch = new TouchSensor(touchPort);
	}
	
	public boolean takeControl() 
	{
		return touch.isPressed() || sonar.getDistance() < 25;
	}
	
	public void suppress() 
	{
		suppressed = true;
	}
	
	public void action() 
	{
		suppressed = false;
		Motor.A.rotate(-180, true);
		Motor.C.rotate(-360, true);
		while( Motor.C.isMoving() && !suppressed )
			Thread.yield();
		Motor.A.stop();
		Motor.C.stop();
	}
}
