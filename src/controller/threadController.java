/* 14 carros, 14 threads 7 equipes, 2 carros pra cada equipe só 5 carros na
 * pista por vez (semaforo) dos 5 carros, não pode repetir carros da mesma
 * equipe no mesmo momento na pista exibir o tempo que os carros levaram em cada
 * volta armazenar o menor tempo de cada carro ordenar esse menor tempo de cada
 * carro do menor para o maior e exibir no fim
 */
package controller;

import java.util.concurrent.Semaphore;

public class threadController extends Thread {
	private Semaphore semapista;
	private Semaphore sema1;;

	private int id;
	private static int[][] equipes = new int[7][2];
	private static int[] treino = new int[5];
	public static int[][] tempo;

	public threadController(Semaphore semaphorepista, int id, int[][] tempo) {
		this.semapista = semaphorepista;
		this.id = id;
		this.tempo = tempo;
	}

	public void run() {
		equipesf();
	}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	private void equipesf() {
		int equipe;
		for (equipe = 0; equipe < 7; equipe++) {
			if (equipes[equipe][0] == 0) {
				equipes[equipe][0] = (id + 1);
				break;

			} else if (equipes[equipe][1] == 0) {
				equipes[equipe][1] = (id + 1);
				break;
			}
		}
		equipe += 1;
		System.out.println((id + 1) + " time " + equipe);

		boolean correr = false;
		while (correr == false) {
			correr = true;
			for (int i : treino) {
				if (i == equipe) {
					correr = false;
					break;
				}
			}
		}
		try {
			semapista.acquire();
			formarConmpeditores(equipe);

		} catch (Exception e) {
			System.err.println(e.getMessage());
		} finally {
			semapista.release();
		}

	}
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	private void formarConmpeditores(int equipe) {
		int contador;

		for (contador = 0; contador < 5; contador++) {
			if (treino[contador] == 0) {
				treino[contador] = equipe;
				break;
			}

		}
		volta();
		System.err.println("menor tempo carro " + (id + 1) + "--> " + tempo[id][0]+ "s.");

		treino[contador] = 0;

	}

///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	private void volta() {// TODO Auto-generated method stub
		int volta = 1;
		int Tempos;

		while (volta < 4) {
			try {
				Tempos = (int) (Math.random() * 5000) + 1;
				sleep(Tempos);

				if (tempo[id][0] == 0) {
					tempo[id][0] = Tempos;
					tempo[id][1] = (id + 1);
				} else if (Tempos < tempo[id][0]) {
					tempo[id][0] = Tempos;
					tempo[id][1] = (id + 1);
				}
				System.out.println("Carro-" + (id + 1) + " --> volta: " + volta + "em--> " + Tempos + "s.");
			} catch (Exception e) {

			}
			volta++;
		}
	}
}