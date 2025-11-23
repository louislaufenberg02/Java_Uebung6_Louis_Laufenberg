package p2;

public class P2_main {
	public static void main(String[] args) {
		int[] a = {2,2,2,4};
		
		System.out.println(pairwiseDifferent(a));
	}
	
	public static boolean pairwiseDifferent(int[] someNumbers) {
		boolean pairwiseDifferent = true;
		
		outerloop: for (int i = 0 ; i < someNumbers.length ; i++) {
						for (int j = 0 ; j < someNumbers.length ; j++ ) {
							if (someNumbers[i] == someNumbers[j] && i != j) {
								pairwiseDifferent = false;
								break outerloop;
							}
						}
					}
		return pairwiseDifferent;
	}
}
