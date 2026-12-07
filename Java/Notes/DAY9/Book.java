package com.cdac;

public class Book 
{

	int bookid;
	String bname;
	float price;
	public Book(int bookid, String bname, float price) 
	{
		
		this.bookid = bookid;
		this.bname = bname;
		this.price = price;
	}
	
	void displayBook()
	{
		System.out.println(bookid+bname+price);
	}
	
}
