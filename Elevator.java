public class Elevator {
	private int Floor = 1;
	private int Travelled = 0;
	private int topFloor = 0;
	 
	 public Elevator(int topFloor){
		this.topFloor = topFloor;
}
	public int getCurrentFloor() {
		return Floor;
	} 
	public int getFloorsTravelled() {
		return this.Travelled;
	}
	public boolean goTo( int floor) {
		if ( floor >= 1 && floor != Floor && floor <= topFloor) {
			this.Floor = floor;
			this.Travelled += Math.abs(floor - this.Floor);
		return true;
	} return false;
}
	public String toString() {
		return "Floor " + this.Floor + " of " + topFloor;
		
}	 
} 
