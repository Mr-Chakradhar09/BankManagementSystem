package classmadeCustomer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

import classmade.Current;
import classmade.Savings;

public class Customer implements Serializable
{
	Scanner sc=new Scanner(System.in);
	private String name;
	private int cId;
	
	public Customer() {}
	
	public Customer(String name, int cId) {
		this.name = name;
		this.cId = cId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getcId() {
		return cId;
	}
	
	private ArrayList<Current> ca=new ArrayList<Current>();
	private ArrayList<Savings> sa=new ArrayList<Savings>();
	
//	create account
	public void createAccount()
	{
		System.out.println(getName()+" WELCOME ,, Lets start crteating your account.. ");
		boolean start=true;
		while(start)
		{
			System.out.println(" Select your account type :\n 1.Current account \n 2.savings account \n 3. exit");
			int ch=sc.nextInt();
			switch (ch) 
			{
			case 1:
			{
				System.out.println(" enter the account holder name");
				String name=sc.next();
				System.out.println("enter initial deposit ammount");
				int amount=sc.nextInt();
				Current caa=new Current(name, amount);
				ca.add(caa);
				System.out.println("Hey"+ caa.getAccHoderName()+"your current account is created successfully with the account number "+caa.getAccNo());
			}
			break;
			case 2: 
			{
				System.out.println(" enter the account holder name");
				String name=sc.next();
				System.out.println("enter initial deposit ammount");
				int amount=sc.nextInt();
				Savings saa=new Savings(name, amount);
				sa.add(saa);
				System.out.println("Hey "+ saa.getAccHoderName()+" your saving account is created successfully with the account number "+saa.getAccNo());
			}
			break;
			case 3:
			{
				start=false;
				System.out.println("Thank you");
				
			}
			break;
			
			default:
				System.out.println("");
			}
		}
	}
	// deposit amount 
	public void depositAmount(int cid,long accno,int amount)
	{
		if(this.cId!=cid)
		{
			System.out.println("No Customer Found With This ID.....");
			return;
		}
		
		for(Current caa:ca)
		{
			if(caa.getAccNo()==accno)
			{
				caa.deposit(amount);
				return;
			}
		}
		for(Savings saa:sa)
		{
			if(saa.getAccNo()==accno)
			{
				saa.deposit(amount);
				return;
			}
		}
		System.out.println("No accounts found ...please cheack your account number");
	}
	// withdraw amount 
	public void withdrawAmount(int cid,long accno,int amount)
	{
		if(this.cId!=cid)
		{
			System.out.println("No customer is found this id please check");
		}
		
		for(Current caa:ca)
		{
			if(caa.getAccNo()==accno)
			{
				caa.withdraw(amount);
				return;
			}
		}
		for(Savings saa:sa)
		{
			if(saa.getAccNo()==accno)
			{
				saa.withdraw(amount);
				return;
			}
		}
		System.out.println("no account is found please check");
	}
	
//	show account
	public void showAccountBalances() {
		System.out.println("------------Balances For Customer:--------------");
        System.out.println(getName()+": Your Accounts Balance Are :");
		for (Current cac : ca) {
			System.out.println("Current Account NO:"+cac.getAccNo()+" || Balance: "+cac.getAccBalance());
		}
		
		for (Savings sac : sa) {
			System.out.println("Saving Account No:"+sac.getAccNo()+" || Balance: "+sac.getAccBalance());
		}

		System.out.println("---------------------------------------------");
	}
	public void showCustomerDetails(int cid) {
		boolean isFound=false;
	    // System.out.println("Name of The Customer:"+getName());
	    System.out.println("==============================================");
		System.out.println("Id Of The Customer:" + getcId());
	    if(ca.isEmpty() && sa.isEmpty())
	    {
	    	System.out.println("No Accounts Created Yet...");
	    }
	    else
	    {
	    	System.out.println("-----Current_Account_Details------");
	    	for (Current cac : ca) {
				cac.dispalyCurrentAccount();
				isFound=true;
				break;
			}
            
	    	System.out.println("----Saving_Account_Details------");
			for (Savings sac : sa) {
				sac.dispalySavingAccount();
				isFound=true;
				break;
			}

	    }
	    if(isFound==false)
	    {
	    	System.out.println("No Account Found...");
	    }
	}


	
}
