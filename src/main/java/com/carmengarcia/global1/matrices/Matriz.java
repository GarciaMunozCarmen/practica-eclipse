package com.carmengarcia.global1.matrices;

public class Matriz {
	public static double[] mediasFila(int[][] matriz) {
		double[] medias = new double[matriz.length];
		for (int i = 0; i < matriz.length; i++) {
			double suma = 0;
			for (int j = 0; j < matriz[i].length; j++) {
				suma += matriz[i][j];
			}
			medias[i] = suma / matriz[i].length;
		}
		return medias;
	}
	public static double mayorMedia(double[] medias) {
		double mayorMedia = medias[0];
		for (int i = 0; i < medias.length; i++) {
			if (mayorMedia < medias[i]) {
				mayorMedia = medias[i];
			}
		}
		
		return mayorMedia;
	}
	public static int indiceFilaMayorMedia(double[] medias, double mayorMedia){
		for (int i = 0; i < medias.length; i++) {
			if(medias[i] == mayorMedia) {
				return i;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[][] notas = new int[][] { { 3, 4, 5 }, { 3, 6, 5 }, { 7, 8, 5 }, { 7, 7, 5 } };
		double[] arrayMedias = mediasFila(notas);
		double mejorMedia = mayorMedia(arrayMedias);
		int indiceFila = indiceFilaMayorMedia(arrayMedias, mejorMedia);
		System.out.printf("La fila con la mayor media tiene el índice %d y su media es %.2f", indiceFila, mejorMedia);
	}

}
