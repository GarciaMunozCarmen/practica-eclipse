package com.carmengarcia.global1.estructurasControl;

import java.util.Scanner;

public class NotaMedia {
	static Scanner sc = new Scanner(System.in);
	public static double media() {
		double nota;
		double suma = 0;
		int cantidad = 0;
		do {
			System.out.print("Introduce una nota: ");
			nota = sc.nextDouble();
			sc.nextLine();
			if(nota < 0 || nota > 10) {
				if(nota == -1) {
					System.out.println("Fin");
					break;
				}
				System.out.println("Nota inválida");
			}else{
				suma += nota;
				cantidad ++;
			}
		} while (nota != -1);
		double media;
		if(cantidad == 0) {
			media = 0;
		}else {
			media = suma / cantidad;
		}
		return media;
	}

	public static void main(String[] args) {
		double media = media();
		if(media == 0) {
			System.out.println("No hay datos");
		}else {
			System.out.printf("Tu nota media es %.2f", media);
		}
	}

}
