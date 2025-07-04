package pratice.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Tong_day_con_bang_k {
	public static void main(String[] args) {
		// nhap vao mang a co n phan tu va k
		// tim tat ca cac day con cua a sao cho tong bang k theo alphabet

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int k = sc.nextInt();

		int[] arr = new int[n];
		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

//		Arrays.sort(arr);
		List<Integer> result = new ArrayList<>();
		find(arr, 0, n, k, 0, result);
	}

	private static void find(int[] arr, int i, int n, int k, int sum, List<Integer> result) {
		// TODO Auto-generated method stub
		if (sum <= k) {
			if (sum == k) {
				print(result);
			}

			for (int j = i; j < n; j++) {
				result.add(arr[j]);
				find(arr, j + 1, n, k, sum + arr[j], result);
				result.removeLast();
			}
		}

	}

	private static void print(List<Integer> result) {
		// TODO Auto-generated method stub
		for (int x : result) {
			System.out.print(x + " ");
		}
		System.out.println();
	}
}
