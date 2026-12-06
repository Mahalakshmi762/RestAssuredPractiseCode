package factoryPattern;

public class CarFactory {
	
	public Car getCar(String CarType) {
		
		if(CarType == null) {
			return null;
		}
		if(CarType.equalsIgnoreCase("SUV")) {
			return new SUV();
		}
		else if (CarType.equalsIgnoreCase("Sedan")) {
			return new Sedan();
		}
		else if (CarType.equalsIgnoreCase("Mini")) {
			return new Mini();
		}
		
		return null;
		
		
	}

}
