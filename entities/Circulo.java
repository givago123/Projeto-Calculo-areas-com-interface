package entities;

public class Circulo implements AreaCalculavel{
	
	public static final double raio = 5.0;
	
	public static final double PI = 3.14159;

	@Override
	public double calculaArea() {
		return raio * PI;
	}

	@Override
	public String toString() {
		return "Circulo: " + String.format("%.2f", calculaArea()) + "cm";
	}

}
