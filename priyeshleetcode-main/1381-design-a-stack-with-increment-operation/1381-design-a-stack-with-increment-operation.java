class CustomStack {

  private final int size;
  private final int[] stack;
  private int pointer;

  public CustomStack(int maxSize) {
    size = maxSize;
    stack = new int[size];
  }

  public void push(int x) {
    if (pointer <= size - 1) {
      stack[pointer++] = x;
    }
  }

  public int pop() {
    if (pointer == 0) return -1;
    var result = stack[Math.max(pointer - 1, 0)];
    stack[Math.max(pointer - 1, 0)] = 0;
    pointer = Math.max(pointer - 1, 0);
    return result;
  }

  public void increment(int k, int val) {
    var range = Math.min(k, size);
    for (int x = 0; x < range; x++) {
      stack[x] = stack[x] + val;
    }
  }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */