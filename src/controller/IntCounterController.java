package controller;

public class IntCounterController {

	public IntCounterController() {}
	
	public void intVetCounter(int[] vet) {
		double tempoInicial = System.nanoTime();
		for (int i = 0; i < vet.length; i++) {
			
		}
		double tempoFinal = System.nanoTime();
		double tempoTotal = tempoFinal - tempoInicial;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		
		System.out.println("O tempo total para percorrer um vetor de 1000 posições é: " + tempoTotal + " segundos");
	}
	
	public void intVet1Counter(int[] vet1) {
		double tempoInicial = System.nanoTime();
		for (int i = 0; i < vet1.length; i++) {
			
		}
		double tempoFinal = System.nanoTime();
		double tempoTotal = tempoFinal - tempoInicial;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		
		System.out.println("O tempo total para percorrer um vetor de 10000 posições é: " + tempoTotal + " segundos");
	}
	
	public void intVet2Counter(int[] vet2) {
		double tempoInicial = System.nanoTime();
		for (int i = 0; i < vet2.length; i++) {
			
		}
		double tempoFinal = System.nanoTime();
		double tempoTotal = tempoFinal - tempoInicial;
		tempoTotal = tempoTotal / Math.pow(10, 9);
		
		System.out.println("O tempo total para percorrer um vetor de 100000 posições é: " + tempoTotal + " segundos");
	}
}
