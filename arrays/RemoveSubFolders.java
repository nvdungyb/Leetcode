package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// https://leetcode.com/problems/remove-sub-folders-from-the-filesystem/description/?envType=problem-list-v2&envId=depth-first-search
// Todo: thử sử dụng Trie 
public class RemoveSubFolders {
	public List<String> removeSubfolders(String[] folder) {
		Arrays.sort(folder);

		List<String> result = new ArrayList<>();
		int idx = 0;
		int n = folder.length;
		while (idx < n) {
			result.add(folder[idx]);
			int i = idx + 1;
			while (i < n && folder[i].startsWith(folder[idx] + "/")) {
				i++;
			}
			idx = i;
		}

		return result;
	}
}
