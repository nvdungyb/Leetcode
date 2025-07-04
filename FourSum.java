package pratice;

import java.util.Arrays;
import java.util.Scanner;

public class FourSum {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		int s = sc.nextInt();

		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		if (checkFourSum(arr, s)) {
			System.out.println("YES");
		} else {
			System.out.println("NO");
		}
	}

	private static boolean checkFourSum(int[] arr, int s) {
		// TODO Auto-generated method stub
		Arrays.sort(arr);
		int i = 0;
		int j = 0;

		int n = arr.length;
		int sum = 0;
		while (j < n) {
			sum += arr[j];
			while (sum > s && i <= j) {
				sum -= arr[i];
			}
			
			if (sum == s)
				return true;
			
			if(arr[j] > sum)
				return false;
			
			j++;
		}

		return false;
	}
}
