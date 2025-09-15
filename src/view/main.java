package view;
import controller.alteracontroler;

public class main {

	public static void main(String[] args) {
		alteracontroler n = new alteracontroler();
		int [] vetor = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -5};
		
		n.alteraPilha(vetor);
	}
}
