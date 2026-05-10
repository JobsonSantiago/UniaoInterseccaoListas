package controller;

import fatec.sp.gov.br.*;

public class IUController {

	Lista<Integer> listaI = new Lista<>();
	Lista<Integer> listaU = new Lista<>();

	public void uniao(Lista<Integer> listaA, Lista<Integer> listaB) {
		try {
			// adiciona lista A
			for (int i = 0; i < listaA.size(); i++) {
				listaU.addLast(listaA.get(i));
			}
			// adiciona lista B
			for (int i = 0; i < listaB.size(); i++) {
				listaU.addLast(listaB.get(i));
			}
			// remove repetidos
			for (int i = 0; i < listaU.size(); i++) {
				for (int j = i + 1; j < listaU.size(); j++) {
					if (listaU.get(i) == listaU.get(j)) {
						listaU.remove(j);
						j--;
					}
				}
			}
			// exibe
			System.out.print("União : ");
			for (int i = 0; i < listaU.size(); i++) {
				System.out.print(listaU.get(i) + " ");
			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

	}

	public void interseccao(Lista<Integer> listaA, Lista<Integer> listaB) {
		try {
			// adiciona lista A
			for (int i = 0; i < listaA.size(); i++) {
				listaI.addLast(listaA.get(i));
			}

			// adiciona lista B
			for (int i = 0; i < listaB.size(); i++) {
				listaI.addLast(listaB.get(i));
			}

			// compara 
			for (int i = 0; i < listaI.size(); i++) {
				int contador = 0;

				for (int j = 0; j < listaI.size(); j++) {

					if (listaI.get(i) == listaI.get(j)) {
						contador++;
					}
				}
				// se apareceu apenas 1 vez, remove
				if (contador < 2) {
					listaI.remove(i);
					i--;
				}
			}

			// remove repetidos da interseção
			for (int i = 0; i < listaI.size(); i++) {
				for (int j = i + 1; j < listaI.size(); j++) {
					if (listaI.get(i) == listaI.get(j)) {
						listaI.remove(j);
						j--;
					}
				}
			}
			// exibe
			System.out.println(" ");
			System.out.print("Intersecção : ");
			for (int i = 0; i < listaI.size(); i++) {
				System.out.print(listaI.get(i) + " ");
			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
		}

	}

}
