package classmade;

import java.io.Serializable;
import java.util.Random;

public abstract class Account implements Serializable
{
	private long accNo;
	private String accHoderName;
	private int accBalance;
	Random r=new Random();
	public Account() {}
	
	public Account (String accHoderName,int accBalance )
	{
		this.accNo=r.nextLong(123456789123l);
		this.accHoderName=accHoderName;
		this.accBalance=accBalance;
		
	}

	public String getAccHoderName() {
		return accHoderName;
	}

	public void setAccHoderName(String accHoderName) {
		this.accHoderName = accHoderName;
	}

	public int getAccBalance() {
		return accBalance;
	}

	public void setAccBalance(int accBalance) {
		this.accBalance = accBalance;
	}

	public long getAccNo() {
		return accNo;
	}
	
	public abstract void deposit(int amount);
	public abstract void withdraw(int amount);
	public abstract int showBal();
	public abstract int calIntrest();
	public void dispalyAccount()
	{
		System.out.println("account number"+getAccNo());
		System.out.println("account holder name"+getAccHoderName());
		System.out.println("account balance"+getAccBalance());
		System.out.println("intrest "+calIntrest());
		System.out.println("--------------------------------------------");
	}
	
	
}
