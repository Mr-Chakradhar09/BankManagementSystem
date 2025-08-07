package classmade;

public class InvalidAmountException extends RuntimeException 
{
	@Override
	
	public String toString() {
		// TODO Auto-generated method stub
		return getClass()+": invalid amount to deposit";
	}
}
