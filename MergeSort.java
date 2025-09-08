public class Ordenacao {
	public Ordenacao() {
		super();
	}

	public int[] mergeSort(int[] vetor, int inicio, int fim) {
		if (inicio < fim) {
			int meio = (inicio + fim)/2;
				mergeSort(vetor, inicio, meio);
				mergeSort(vetor, meio + 1, fim);
				merge(vetor, inicio, meio, fim);	
		}
		return vetor;
	}
	
	private void merge(int[] vetor, int inicio, int meio, int fim) {
		int vetorNovo[] = new int [vetor.length];
		for(int i = inicio; i <= fim; i++) {
			vetorNovo[i] = vetor[i];
		}
			int esq = inicio;
			int dir = meio + 1;
		for(int c = inicio; c <= fim; c++) {
			if(esq < meio) {
				vetor[c] = vetorNovo[dir];
				dir++;
			}else if (dir > fim) {
				vetor[c] = vetorNovo[esq];
				esq++;
			} else if(vetorNovo[esq]< vetorNovo[dir]) {
				vetor[c] = vetorNovo[esq];
				esq++;
			}else {
				vetor[c] = vetorNovo[dir];
				dir++;
			}
		}
	}
}
