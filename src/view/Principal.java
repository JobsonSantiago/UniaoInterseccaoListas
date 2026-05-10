package view;
import controller.IUController;
import fatec.sp.gov.br.*;

public class Principal {

	public static void main(String[] args) {
		Lista<Integer> listaA = new Lista<>();
		Lista<Integer> listaB = new Lista<>();
		
		try {
			listaA.addFirst(3);
			listaA.addLast(5);
			listaA.addLast(8);
			listaA.addLast(12);
			listaA.addLast(9);
			listaA.addLast(7);
			listaA.addLast(16);
			
			listaB.addFirst(9);
			listaB.addLast(6);
			listaB.addLast(2);
			listaB.addLast(3);
			listaB.addLast(7);
				
		}catch(Exception e ) {
			System.err.println(e.getMessage());
		}
		
		IUController iuc = new IUController();
		
		iuc.uniao(listaA, listaB);
		iuc.interseccao(listaA, listaB);
	}

}
