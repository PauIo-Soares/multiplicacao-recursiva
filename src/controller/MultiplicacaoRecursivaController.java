package controller;

public class MultiplicacaoRecursivaController {

	public MultiplicacaoRecursivaController() {
		super();
	}

	public int multiplicar(int multiplicando, int multiplicador) {
		if (multiplicador < 0) {
			return -multiplicar(multiplicando, -multiplicador);
		}
		if (multiplicador == 0) {
			return 0;
		} else {
			return multiplicando + multiplicar(multiplicando, --multiplicador);
		}
	}
}