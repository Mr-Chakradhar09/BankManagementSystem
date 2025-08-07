package classmade;

public class InsuficiantFundException extends RuntimeException 
{
	@Override
	
	public String toString() {
		// TODO Auto-generated method stub
		return getClass()+": insaficiant found in account";
	}
}
