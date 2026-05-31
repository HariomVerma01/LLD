package Building;

import Button.DownButton;
import Button.UpButton;

public class Floor {
	private UpButton ub;
	private DownButton db;
	private int floor=5;
	public Floor(int floor) {
		this.floor=floor;
	}
		void Upbutton()
		{
			ub.press();
		}
		void downbutton()
		{
			db.press();
		}
}
