package pratice.dfs;

import java.util.Iterator;
import java.util.List;
import java.util.Stack;

// https://leetcode.com/problems/flatten-nested-list-iterator/description/?envType=problem-list-v2&envId=depth-first-search
public class FlattenNestedListIterator {
	public class NestedIterator implements Iterator<Integer> {
		private Iterator<NestedInteger> iterator;
		Stack<NestedInteger> stack;

		public NestedIterator(List<NestedInteger> nestedList) {
			this.iterator = nestedList.iterator();
			this.stack = new Stack<NestedInteger>();
		}

		@Override
		public Integer next() {
			// if(!hasNext()){
			// throw new NoSuchElementException();
			// }

			return stack.pop().getInteger();
		}

		@Override
		public boolean hasNext() {
			while (iterator.hasNext() && stack.isEmpty()) {
				NestedInteger nestedInteger = iterator.next();
				dfs(nestedInteger, stack);
			}

			if (!stack.isEmpty())
				return true;

			return false;
		}

		private void dfs(NestedInteger nestedInteger, Stack<NestedInteger> stack) {
			if (nestedInteger.isInteger())
				stack.add(nestedInteger);
			else {
				List<NestedInteger> list = nestedInteger.getList();
				for (int i = list.size() - 1; i >= 0; i--) {
					dfs(list.get(i), stack);
				}
			}
		}
	}
	
	// Todo: implement this class
	private class NestedInteger{
		boolean isInteger() {
			return true;
		}
		
		Integer getInteger() {
			return 0;
		}
		
		List<NestedInteger> getList(){
			return List.of();
		}
	}
}
