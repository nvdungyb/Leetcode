package union_find;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/accounts-merge/description/?envType=problem-list-v2&envId=breadth-first-search
public class AccountsMerge {
	public List<List<String>> accountsMerge(List<List<String>> accounts) {
		List<String> usernames = new ArrayList<>();
		Map<String, Integer> emailUserIdx = new HashMap<>();
		Map<Integer, List<String>> userIdxEmailList = new HashMap<>();

		// This problem need to use Disjoin-set. Need to implements path compressed.
		int[] parent = new int[accounts.size()];
		init(parent);

		for (int i = 0; i < accounts.size(); i++) {
			List<String> account = accounts.get(i);
			String username = account.get(0);
			for (int j = 1; j < account.size(); j++) {
				int idx = emailUserIdx.getOrDefault(account.get(j), i);
				if (idx != i)
					union(parent, i, idx);
			}

			int userIdx = findParent(parent, i);
			for (int j = 1; j < account.size(); j++) {
				emailUserIdx.put(account.get(j), userIdx);
			}

			usernames.add(username);
		}

		for (String email : emailUserIdx.keySet()) {
			int parentIdx = findParent(parent, emailUserIdx.get(email));
			userIdxEmailList.computeIfAbsent(parentIdx, ls -> new ArrayList<>()).add(email);
		}

		List<List<String>> result = new ArrayList<>();
		for (int i = 0; i < usernames.size(); i++) {
			if (i == findParent(parent, i)) {
				String username = usernames.get(i);
				List<String> emails = userIdxEmailList.get(i);
				emails.sort((a, b) -> a.compareTo(b));
				List<String> res = new ArrayList<>();
				res.add(username);
				res.addAll(emails);
				result.add(res);
			}
		}
		return result;
	}

	public void init(int[] parent) {
		for (int i = 0; i < parent.length; i++) {
			parent[i] = i;
		}
	}

	public int findParent(int[] parent, int u) {
		if (u != parent[u]) {
			parent[u] = findParent(parent, parent[u]);
		}
		return parent[u];
	}

	public void union(int[] parent, int u, int v) {
		int pu = findParent(parent, u);
		int pv = findParent(parent, v);

		if (pu != pv) {
			parent[pv] = pu;
		}
	}
}
