package abstraction;

public class Mini implements Cab{
	
	@Override
	public void book() {
		System.out.println(getUserLocation());
		System.out.println(destinationLocation());
		System.out.println(getTotalDistance(getUserLocation(), getUserLocation()));
		System.out.println(totalFare(10.8));
		System.out.println("Mini booked");
	}
	
	public String getUserLocation() {
		return "Location";
	}
	
	public String destinationLocation() {
		return "Location";
	}
	
	public double getTotalDistance(String pickup,String Drop) {
		return 10.8;
	}
	
	public double totalFare(double distance) {
		return distance*24;
	}
}
