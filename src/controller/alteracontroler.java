package controller;
import br.edu.fateczl.pilhaint.Pilha;

public class alteracontroler {
	public alteracontroler() {
		super();
	}

	public void alteraPilha(int[] vetor) {
		Pilha pilha = new Pilha();
		int tamanhoVet = vetor.length;

		for (int i = 0; i < tamanhoVet; i++) {
			if (vetor[i] >= 0) {
				pilha.push(vetor[i]);
			} else {
				int soma = 0;
				try {
					soma += pilha.pop();
					soma += pilha.pop();
				} catch (Exception e) {
					System.err.println(e.getMessage());
				}
				pilha.push(soma);
			}
		}

		System.out.println("O tamanho da pilha é: " + pilha.size());
	}
}
