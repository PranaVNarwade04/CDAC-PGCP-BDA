package com.cdac;

public class Book
{
   int bookid;
   String bname;
  String aname;
  float price;
  static int bcount=0;
  static String bsname="sharma";
  
public Book( int bid,String bna,String ana,float p)
{

bookid = bid;
bname = bna;
aname = ana;
price = p;
bcount++;

}



public void displayBook()
{
	System.out.println(bookid+bname+aname+price+bsname);
}



}
