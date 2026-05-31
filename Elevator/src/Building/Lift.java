package Building;

import java.util.PriorityQueue;

public class Lift {
	int currentFloor;
	PriorityQueue<Integer> addUpRequest;
	PriorityQueue<Integer> addDownRequest;
	Boolean flag;
	public Lift(int currentFloor,PriorityQueue<Integer> addUpRequest,PriorityQueue<Integer> addDownRequest,Boolean flag) {
		this.currentFloor=currentFloor;
		this.addUpRequest=addUpRequest;
		this.flag=flag;
		this.addDownRequest=addDownRequest;
	}
	public void addRequest(int floor)
	{
		if(flag && floor>currentFloor && !addUpRequest.contains(floor))
		addUpRequest.add(floor);
		else if(floor<currentFloor && !addUpRequest.contains(floor))
		addDownRequest.add(floor);
	}
	public void move() {
		if(flag)
		{
			while(!addUpRequest.isEmpty())
			{
				System.out.print("Floor is arrived: "+addUpRequest.poll());
			}
		}
		else
		{
			while(!addUpRequest.isEmpty())
			{
				System.out.print("Floor is arrived: "+addUpRequest.poll());
			}
		}
	}
}
