class BoundedBlockingQueue {
    
    private int capacity;
    private Queue<Integer> queue;
    
    public BoundedBlockingQueue(int capacity) {
        this.capacity = capacity;
        queue = new LinkedList();
    }
    
    public void enqueue(int element) throws InterruptedException {
        synchronized(queue){
            while(queue.size()==capacity)  {
                queue.wait();
            }
            queue.notifyAll();
            queue.offer(element);
        }
        
    }
    
    public int dequeue() throws InterruptedException {
        int val;
        synchronized(queue){
            while(queue.size()==0)  {
                queue.wait();
            }
            queue.notifyAll();
            val = queue.poll();
        }
        return val;
    }
    
    public int size() {
        return queue.size();    // doesn't need thread-safe here cuz it is called only once at the end
    }
}


// class BoundedBlockingQueue {
    
//     private int capacity;
//     private Queue<Integer> queue;
    
//     public BoundedBlockingQueue(int capacity) {
//         this.capacity = capacity;
//         queue = new ConcurrentLinkedQueue();
//     }
    
//     public void enqueue(int element) throws InterruptedException {
//         while(queue.size()==capacity){}
//         queue.offer(element);
//     }
    
//     public int dequeue() throws InterruptedException {
//         while(queue.size()==0){}
//         return queue.poll();
//     }
    
//     public int size() {
//         return queue.size();
//     }
// }