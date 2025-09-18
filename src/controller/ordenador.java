package controller;

public class ordenador {
	public ordenador() {
		super();
	}
	
	public void merge(int[][] menorTempo, int inicio, int fim) {
		int meio;
		if (inicio < fim) {
			meio = (inicio + fim) / 2;
			merge(menorTempo, inicio, meio);
			merge(menorTempo, meio + 1, fim);
			
			intercala(menorTempo, inicio, fim, meio);
		}
	}

	private void intercala(int[][] menorTempo, int inicio, int fim, int meio) {
		int posLivre = inicio, inicioT1 = inicio, inicioT2 = meio + 1;
		int[][] aux = new int[14][2];
		
		while (inicioT1 <= meio && inicioT2 <= fim) {
			if (menorTempo[inicioT1][0] <= menorTempo[inicioT2][0]) {
				aux[posLivre++] = menorTempo[inicioT1++];
			}
			else {
				aux[posLivre++] = menorTempo[inicioT2++];
			}
				
		}
		
		for (int i = inicioT1; i <= meio; i++)
			aux[posLivre++] = menorTempo[i];
		for (int i = inicioT2; i <= fim; i++)
			aux[posLivre++] = menorTempo[i];
		for (int i = inicio; i <= fim; i++)
			menorTempo[i] = aux[i];
	}
}