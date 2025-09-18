package view;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;

import controller.ordenador;
import controller.threadController;

public class principal {
	public static void main(String[] args) {
		Semaphore semaphorePista = new Semaphore(5);
		CountDownLatch trava5 = new CountDownLatch(5);
		int[][] equipes = new int[7][2];
		for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 2; j++) {
				equipes[i][j] = 0;
			}
		}
		Thread[] carros = new threadController[14];
		int[][] tempo = new int[14][2];
		
		
		for (int i = 0; i < 14; i++) {
			carros[i] = new threadController(semaphorePista, i, tempo);
			carros[i].start();
		}
		
		for (int i = 0; i < 14; i++) {
			try {
				carros[i].join();
			} catch (Exception e) {
				System.err.println(e.getMessage());
			}
		}
		
		ordenador ordem = new ordenador();
		ordem.merge(tempo, 0, 13);
		
		System.out.println("ordem de largada ");
		for (int i = 0; i < 14; i++) {
			System.out.println("Carro: " + tempo[i][1] + "--> " + tempo[i][0] + "s");
		}
		

	}

}
