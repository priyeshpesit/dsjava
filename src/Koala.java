interface CanClimb {
	
	int getMaxHeight();
}

interface  HasClaws {
	
	boolean getisSharp();
}


class abc implements CanClimb {

	@Override
	public int getMaxHeight() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
}

public class Koala implements CanClimb , HasClaws{

	@Override
	public boolean getisSharp() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int getMaxHeight() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	public static void main(String args[]){
		
		
		Object obj = new Koala();
		
		abc ax = new abc(); 
		
		
		CanClimb can = (CanClimb)ax;
		
		HasClaws has =(HasClaws) can;
	}
	

}
