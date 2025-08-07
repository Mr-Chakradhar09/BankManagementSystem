package classmade;

import java.util.Random;

public class Savings extends Account
{
//	private String accHoldename;
//	private int accBalance;
//	private long AccNum;
	
public Savings() {}
	
	public Savings(String accHoldename, int accBalance)
	{
		super(accHoldename,accBalance);
	}
	Random r=new Random();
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
			System.out.println("amount "+amount+" is deposited");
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
		return getAccBalance()*2;
	}
	public void dispalySavingAccount()
	{
		System.out.println("account number"+getAccNo());
		System.out.println("account holder name"+getAccHoderName());
		System.out.println("account balance"+getAccBalance());
		System.out.println("intrest "+calIntrest());
		System.out.println("--------------------------------------------");
	}
	public Savings getAccountDetails()
	{
		return new  Savings();
	}
	
}
