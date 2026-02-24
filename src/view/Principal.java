package view;

import controller.IntCounterController;
public class Principal {

	public static void main (String[] args) {
		int[] vet = new int[1000];
		int[] vet1 = new int[10000];
		int[] vet2 = new int[100000];
		
		for (int i = 0; i < vet.length; i++) {
			vet[i] = 0;
		}
		
		for (int i = 0; i < vet1.length; i++) {
			vet1[i] = 0;
		}
		
		for (int i = 0; i < vet2.length; i++) {
			vet2[i] = 0;
		}
		
		IntCounterController intCounterController = new IntCounterController();
		
		intCounterController.intVetCounter(vet);
		intCounterController.intVet1Counter(vet1);
		intCounterController.intVet2Counter(vet2);
	}
}
