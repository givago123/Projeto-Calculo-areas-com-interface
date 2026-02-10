package entities;

public class Retangulo implements AreaCalculavel{
	
	public static final double base = 10.0;
	public static final double altura = 8.0;
	
	@Override
	public double calculaArea() {
		return base * altura;
	}

	@Override
	public String toString() {
		return "Retangulo: " + String.format("%.2f", calculaArea()) + "cm";
	}

}
