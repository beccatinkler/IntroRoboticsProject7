import lejos.nxt.Button;
import lejos.robotics.subsumption.Behavior;

public class StopProj implements Behavior
{
	// If enter is pressed, take control
	public boolean takeControl() 
	{
        return Button.ENTER.isPressed();
    }

    public void action() 
    {
    	// Stop program
        System.exit(0);
    }

    public void suppress() 
    {
        // nothing needed
    }
}
