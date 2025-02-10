package stack;

import java.util.Stack;

/**
 * 
 * This class arranges the stack in Sorted order by using recursion
 * 
 * 
 * @author priyeshb
 *
 */

public class SortedStack {

	Stack<Integer> sort = new Stack<Integer>();
	int temp;

	public static void main(String args[]) {

		SortedStack st = new SortedStack();

		st.add();
		st.print();

	}

	private void print() {

		System.out.println(sort);
		// TODO Auto-generated method stub

	}

	private void sortpop(Stack<Integer> sort2) {

		if (sort2.size() == 0)
			return;
		int temp = sort2.pop();
		sortpop(sort2);
		sortAscending(temp, sort2);

	}

	private void sortAscending(int temp, Stack<Integer> sort2) {

		if (sort2.isEmpty() || sort2.peek() < temp) {
			sort2.push(temp);
		} else {
			int jemp = sort2.pop();
			sortAscending(temp, sort2);
			sort2.push(jemp);
		}

		// TODO Auto-generated method stub

	}

	private void add() {

		sort.add(12);
		sort.add(-12);
		sort.add(7);
		sort.add(-24);
		sort.add(24);
		sort.add(30);
		sort.add(-30);

		sortpop(sort);

	}

}
