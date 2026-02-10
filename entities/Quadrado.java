package entities;

public class Quadrado implements AreaCalculavel {
	
	public static final double lado = 6.0;

	@Override
	public double calculaArea() {
		return lado * lado;
	}

	@Override
	public String toString() {
		return "Quadrado: " + String.format("%.2f", calculaArea()) + "cm";
	}

}
