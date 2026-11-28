package arrays;

// https://leetcode.com/problems/gas-station/description/?envType=study-plan-v2&envId=top-interview-150
public class GasStation {
	public int canCompleteCircuit(int[] gas, int[] cost) {
		int size = gas.length;
		int[] substract = new int[size];
		int sum = 0;
		for (int i = 0; i < size; i++) {
			substract[i] = gas[i] - cost[i];
			sum += substract[i];
		}

		if (sum < 0)
			return -1;

		int res = -1;
		int total = 0;
		for (int i = 0; i < size; i++) {
			total += substract[i];
			if (total < 0) {
				res = -1;
				total = 0;
			} else {
				if (res == -1)
					res = i;
			}
		}
		return res;
	}

	public int canCompleteCircuit_better(int[] gas, int[] cost) {
		int total = 0, curr = 0, start = 0;
		for (int i = 0; i < gas.length; i++) {
			int diff = gas[i] - cost[i];
			total += diff;
			curr += diff;
			if (curr < 0) { // không thể bắt đầu từ trước đó
				curr = 0;
				start = i + 1; // thử bắt đầu lại từ trạm kế tiếp
			}
		}
		return total < 0 ? -1 : start;
	}
}
