package factoryPattern;

public class CarTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CarFactory factory = new CarFactory();
		
		Car SuvCar= factory.getCar("SUV");
		SuvCar.assemble();
		
		Car SedanCar=factory.getCar("Sedan");
		SedanCar.assemble();
		
		Car MiniCar=factory.getCar("Mini");
		MiniCar.assemble();

	}

}
