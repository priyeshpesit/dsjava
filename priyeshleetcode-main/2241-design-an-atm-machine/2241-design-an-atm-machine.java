class ATM {
  long m[];
  int b[];
  
  public ATM() {
    m = new long[]{0,0,0,0,0};                                     //cash
    b = new int[]{20,50,100,200,500};                              //nominals
  }
    
  public void deposit(int[] banknotesCount) {                      //add new cash
    for(int i = 0; i != 5; i++) m[i] += banknotesCount[i];
  }
    
  public int[] withdraw(int amount) {
    int a[] = new int[5];                                          //for answer
    
    for(int i = 4; i >= 0; --i){                                   //will icrease amount from 500 to 20
      a[i] = (int)Math.min((long)amount / b[i], m[i]);             //and put into answer result for each nominal
      amount -= a[i] * b[i];                                       //and decrease amount
    }
    
    if(amount > 0) return new int[]{-1};                           //if we can't to fill amount
    
    for(int i = 0; i != 5; i++) m[i] -= a[i];                      //if can - recalculate cash
      
    return a;
  }
}

/**
 * Your ATM object will be instantiated and called as such:
 * ATM obj = new ATM();
 * obj.deposit(banknotesCount);
 * int[] param_2 = obj.withdraw(amount);
 */