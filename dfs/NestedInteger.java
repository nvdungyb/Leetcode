package dfs;

import java.util.ArrayList;
import java.util.List;

// https://leetcode.com/problems/mini-parser/?envType=problem-list-v2&envId=depth-first-search
public class NestedInteger {
	private Integer val;
	private List<NestedInteger> nestedList = new ArrayList<>();

	public NestedInteger() {
		super();
	}

	public void setInteger(int val) {
		this.val = val;
	}

	public NestedInteger(int val) {
		this.val = val;
	}

	public void add(NestedInteger nestedInt) {
		nestedList.add(nestedInt);
	}

	public static NestedInteger deserialize(String s) {
		NestedInteger nested = new NestedInteger();
		if (s.startsWith("[")) {
			String computeStr = preProcess(s.substring(1, s.length() - 1));
			String[] splits = computeStr.split(" ");
			for (String str : splits) {
				if (!str.isEmpty()) // incase of computeStr is empty.
					nested.add(deserialize(str));
			}
		} else {
			if (!s.isEmpty())
				nested.setInteger(Integer.parseInt(s));
		}

		return nested;
	}

	public static String preProcess(String s) {
		StringBuilder sb = new StringBuilder();
		int cntBracket = 0;
		for (char ch : s.toCharArray()) {
			if (ch == '[')
				cntBracket++;
			else if (ch == ']')
				cntBracket--;

			if (ch == ',' && cntBracket == 0) {
				sb.append(" ");
			} else {
				sb.append(ch);
			}
		}
		return sb.toString();
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		if (val != null)
			sb.append(String.valueOf(val));
		else
			sb.append(String.valueOf(nestedList));
		return sb.toString();
	}

	// "[123,456,[788,799,833],[[]],10,[]]"
	public static void main(String[] args) {
		String s = "[123,456,[788,799,833],[[]],10,[]]";
		System.out.println(deserialize(s));
	}
}
