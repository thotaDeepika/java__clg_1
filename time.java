import java.util.*;
class time{
  int min;
  int years;
  int days;
  int rem;
public void read()
{
  Scanner sn=new Scanner (System.in);
  System.out.println("Input the number of minutes:");
  min=sn.nextInt();
}
public void calc()
{ 
  years=min/(60*24*365);
  rem=min%(60*24*365);
  days=rem/(60*24);
  System.out.println(min+" minutes is approximately equal to "+years+" years "+days+" days");
}

 public static void main(String[] args)
  {
    time T1= new time();
    T1.read();
    T1.calc();
  }
}
