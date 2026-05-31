package Building;


import Button.CloseButton;
import Button.FloorButton;
import Button.OpenButton;

public class InsidePanel {
	OpenButton op;
	CloseButton cb;
	FloorButton fb;
	void OpenButton()
	{
		op.press();
	}
	void CloseButton()
	{
		cb.press();
	}
	void PressFloor(int floorNo)
	{
		fb.press(floorNo);
	}
	
	
}
