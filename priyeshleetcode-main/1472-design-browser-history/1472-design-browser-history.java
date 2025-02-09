class BrowserHistory {

	int currentPosition;
	LinkedList<String> list;

    public BrowserHistory(String homepage) {
		list = new LinkedList<>();
		list.add(homepage);
		currentPosition = 0;
	}

	public void visit(String url) {
		// first clearing forward history
        int mysize = list.size();
        
		for (int i = currentPosition + 1; i < mysize; i++) {
			list.remove(currentPosition + 1); // my initial mistake here - be very careful in this removal stage as LL size changes dynamically after each removal steps so total loop count may get mismatched 
		}
		list.add(url);
		currentPosition = list.size() - 1;
	}

	public String back(int steps) {
        int toReturn = Math.min(currentPosition, steps);
		
        while (toReturn != 0 ) {
			currentPosition--;
            toReturn--;
		}
		return list.get(currentPosition);
	}

	public String forward(int steps) {
		int count = 0;
		while (count != steps && currentPosition < list.size() - 1) {
			count++;
			currentPosition++;
		}
		return list.get(currentPosition);
	}
}