package com.basic.DSA.Inheritance;

class ResturentClosedException extends Exception
{
	public ResturentClosedException(String msg)
	{
		super(msg);
	}
}
class ItemNotAvailableException extends Exception
{
	public ItemNotAvailableException(String msg)
	{
		super(msg);
	}
}
class MinimumOrderException extends Exception
{
	public MinimumOrderException(String msg)
	{
		super(msg);
	}
}
class AddressInvalidException extends Exception
{
	public AddressInvalidException(String msg)
	{
		super(msg);
	}
}
class PaymentInvalidException extends Exception
{
	public PaymentInvalidException(String msg)
	{
		super(msg);
	}
}
class  FoodApp
{
	boolean resturentOpen=true;
	boolean itemavailable=true;
	public void checkResturent() throws ResturentClosedException
	{
		if(!resturentOpen)
		{
			throw new ResturentClosedException("resturent is closed");
		}
	}
public void checkItem() throws ItemNotAvailableException
{
	if(!itemavailable)
	{
		throw new ItemNotAvailableException("item not available");
	}
}
public void minimumOrderCheck(double amount) throws MinimumOrderException
{
	if(amount<200)
	{
		throw new MinimumOrderException("order should be above 200");
	}
}
public void checkAddress(String address) throws AddressInvalidException
{
	if(address == null || address.length()<=10)
	{
		throw new AddressInvalidException("address is invalid check it");
	}
}
public void checkPayment(double amount) throws PaymentInvalidException
{
	if(amount>5000)
	{
		throw new PaymentInvalidException("payment is invalid");
	}
}
public void placeOrder(double amount,String address) throws AddressInvalidException,MinimumOrderException,ItemNotAvailableException,PaymentInvalidException,ResturentClosedException
{
checkResturent();
checkItem();
minimumOrderCheck(amount);
checkAddress(address);
checkPayment(amount);
System.out.println("order is successfully generated....");
}
}
public class Inheritance3 
{
	public static void main(String[] args)
	{
		FoodApp food=new FoodApp();
		try 
		{
			food.placeOrder(500,"LbNagar,near check post");
		}
		catch(ResturentClosedException e)
		{
			System.out.println("resturent exception: "+e.getMessage());
		}
		catch(ItemNotAvailableException e)
		{
			System.out.println("item exception: "+e.getMessage());
		}
		catch(MinimumOrderException e)
		{
			System.out.println("min order exception: "+e.getMessage());
		}
		catch(AddressInvalidException e)
		{
			System.out.println("address exception: "+e.getMessage());
		}
		catch(PaymentInvalidException e)
		{
			System.out.println("payment exception: "+e.getMessage());
		}
		System.out.println("completed the order....");
	}
}

