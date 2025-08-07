package classmade;

public class Current extends Account
{
//	private String accHoldename;
//	private int accBalance;
	public Current() {}
	
	public Current(String accHoldename, int accBalance)
	{
		super(accHoldename,accBalance);
	}
	@Override
	public void deposit(int amount) {
		if(amount>0)
		{
			int accbalnce=getAccBalance();
			accbalnce+=amount;
			setAccBalance(accbalnce);
			System.out.println("amount "+amount+" is deposited");
		}
		else
		{
			throw new InvalidAmountException();
		}
		
	}

	@Override
	public void withdraw(int amount) {
		if(amount<getAccBalance())
		{
			int accbalnce=getAccBalance();
			accbalnce-=amount;
			setAccBalance(accbalnce);
			System.out.println("amount "+amount+" is withdra in your account");
		}
		else
		{
			throw new InsuficiantFundException();
		}
	}

	@Override
	public int showBal() {
		
		return getAccBalance();
	}

	@Override
	public int calIntrest() {
		return getAccBalance()*4;
	}
	public void dispalyCurrentAccount()
	{
		System.out.println("account number"+getAccNo());
		System.out.println("account holder name"+getAccHoderName());
		System.out.println("account balance"+getAccBalance());
		System.out.println("intrest "+calIntrest());
		System.out.println("--------------------------------------------");
	}
	public Current getAccountDetails()
	{
		return new Current() ;
	}
	
}
