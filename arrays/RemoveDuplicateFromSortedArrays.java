package pratice.arrays;

// https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/description/?envType=problem-list-v2&envId=array
public class RemoveDuplicateFromSortedArrays {
	public static int removeDuplicates(int[] nums) {
		int idx = 1;
		int removed = 0;
		while (idx < nums.length - removed) {
			if (nums[idx] == nums[idx - 1]) {
				int endIdx = idx + 1;
				while (endIdx < nums.length - removed && nums[idx] == nums[endIdx])
					endIdx++;

				if (endIdx > idx + 1) {
					for (int i = idx + 1; i <= nums.length - endIdx + idx; i++)
						nums[i] = nums[i + endIdx - idx - 1];
				}

				removed += (endIdx - 1 - idx);
			}

			idx++;
		}

		return nums.length - removed;
	}

	public static void main(String[] args) {
		int[] arr = new int[] { 0, 1, 2, 2, 2, 2, 2, 3, 4, 4, 4 };
		System.out.println(removeDuplicates(arr));
	}
}
