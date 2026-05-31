package Button;

import Building.Lift;

public class FloorButton implements FloorActionButton{

	Lift ft;
	@Override
	public void press(int floor) {
		ft.addRequest(floor);
		
	}
}
