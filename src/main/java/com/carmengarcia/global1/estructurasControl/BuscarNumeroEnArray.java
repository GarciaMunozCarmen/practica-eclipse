package com.carmengarcia.global1.estructurasControl;

import java.util.Scanner;

public class BuscarNumeroEnArray {
	public static int buscador(int[] a, int n) {
		for (int i = 0; i < a.length; i++) {
			if(a[i] == n) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int [] array = {1, 4, 2, 6, 4, 8};
		System.out.print("Introduce un número para buscar en el array: ");
		int numero = sc.nextInt();
		int indice = buscador(array, numero);
		if(indice == -1) {
			System.out.println("No se ha encontrado el número");
		}else {
			System.out.printf("El número %d se encuentra en la posición %d", numero, indice);
		}
		sc.close();
	}

}
