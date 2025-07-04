package pratice.binary_search;

public class FindFirstInSortedArrays {
	public static void main(String[] args) {
		int[] a = new int[] { 5, 7, 7, 8, 8, 10 };

		int firstIndex = findFirst(a, 7);
		int lastIndex = findLast(a, 7);

		System.out.println("First index of 7: " + firstIndex);
		System.out.println("Last index of 7: " + lastIndex);
	}

	public static int findFirst(int[] a, int num) {
		int l = 0;
		int r = a.length - 1;

		int index = -1;
		while (l <= r) {
			int mid = (l + r) / 2;
			if (a[mid] == num) {
				index = mid;
				r = mid - 1;
			} else if (a[mid] < num) {
				l = mid + 1;
			} else {
				r = mid - 1;
			}
		}
		return index;
	}

	public static int findLast(int[] a, int num) {
		int l = 0;
		int r = a.length - 1;

		int index = -1;
		while (l <= r) {
			int mid = (l + r) / 2;
			if (a[mid] == num) {
				index = mid;
				l = mid + 1;
			} else if (a[mid] < num) {
				l = mid + 1;
			} else {
				r = mid - 1;
			}
		}
		return index;
	}
}
