package pratice.dfs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// https://leetcode.com/problems/employee-importance/?envType=problem-list-v2&envId=depth-first-search
public class EmployeeImportance {
	public int getImportance(List<Employee> employees, int id) {
		Map<Integer, Employee> map = new HashMap<>();

		for (Employee emp : employees) {
			map.put(emp.id, emp);
		}

		return dfs(map, map.get(id));
	}

	public int dfs(Map<Integer, Employee> map, Employee emp) {
		if (emp == null)
			return 0;

		int importance = emp.importance;
		for (int empId : emp.subordinates) {
			importance += dfs(map, map.get(empId));
		}

		return importance;
	}

	class Employee {
		public int id;
		public int importance;
		public List<Integer> subordinates;
	};
}
