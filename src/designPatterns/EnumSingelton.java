package designPatterns;

public enum EnumSingelton {

	 INSTANCE;
	 
	 public void doStuff(){
		 
		 System.out.println(" hello");
	 }
	 
	 public  EnumSingelton getInstance(){
		 
		 return INSTANCE;
	 }
	 
	 public static void main(String[] args) {
		
		 INSTANCE.doStuff();
		 
	}
	
	     
}
