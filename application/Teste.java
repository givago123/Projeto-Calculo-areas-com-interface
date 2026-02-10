package application;

import java.util.Locale;
import java.util.Scanner;

import entities.AreaCalculavel;
import entities.Circulo;
import entities.Quadrado;
import entities.Retangulo;

public class Teste {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		AreaCalculavel[] areaCalculavel = new AreaCalculavel[3];
		
		areaCalculavel[0] = new Quadrado();
		areaCalculavel[1] = new Retangulo();
		areaCalculavel[2] = new Circulo();
		
		for (AreaCalculavel area : areaCalculavel) {
			System.out.println(area);
		}
		
		
		

		
		sc.close();
	}

}
