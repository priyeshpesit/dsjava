class PhoneDirectory {
    boolean[] directory;
    PriorityQueue<Integer> pq;
    public PhoneDirectory(int maxNumbers) {
        directory = new boolean[maxNumbers];
        pq = new PriorityQueue<>();
        for (int i = 0; i < maxNumbers; ++i) {
            pq.offer(i);
        }
    }
    
    public int get() {
        if (pq.isEmpty()) {
            return -1;
        }
        
        int number = pq.poll();
        directory[number] = true;
        
        return number;
    }
    
    public boolean check(int number) {
        return !directory[number];
    }
    
    public void release(int number) {
        if (directory[number]) {
            directory[number] = false;
            pq.offer(number);            
        }
    }
}

/**
 * Your PhoneDirectory object will be instantiated and called as such:
 * PhoneDirectory obj = new PhoneDirectory(maxNumbers);
 * int param_1 = obj.get();
 * boolean param_2 = obj.check(number);
 * obj.release(number);
 */