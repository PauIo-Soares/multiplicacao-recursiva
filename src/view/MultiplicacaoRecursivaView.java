package view;

import controller.MultiplicacaoRecursivaController;

public class MultiplicacaoRecursivaView {

	public static void main(String[] args) {
		int multiplicando = 4;
		int multiplicador = -2;
		MultiplicacaoRecursivaController multiplicacaoRecursiva = new MultiplicacaoRecursivaController();
		System.out.println(multiplicacaoRecursiva.multiplicar(multiplicando, multiplicador));
	}
}