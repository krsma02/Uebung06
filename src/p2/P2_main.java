package p2;

public class P2_main {
	public static boolean pairwiseDifferent(int[] someNumbers) {
		boolean temp = false;
		for(int i = 0; i < (someNumbers.length - 1); i++) {
			for(int j = i + 1; j < someNumbers.length; j++) {
				if(someNumbers[i] == someNumbers[j]) {
					return false;
					}
				}
			}
		return true;
		}
	public static void main(String[] args) {
		int[] a = {1,2,5,6};
		int[] b = {7,3,4,3};
		System.out.println(pairwiseDifferent(a));
		System.out.println(pairwiseDifferent(b));
	}

}
