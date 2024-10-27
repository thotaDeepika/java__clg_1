import java.util.*;
class add{
  int n;
  int num;
  int rem;
  int sum=0;
public void read()
{
  Scanner sn=new Scanner (System.in);
  System.out.println("input an integer between 0 and 1000:");
  n=sn.nextInt();
  num=n;
}
public void calc()
{ 
  while(n>0 && n<1000)
  {
    rem=n%10;
    sum=sum+rem;
    n=n/10;
  }
  System.out.println("the sum of all digits in "+num+" is "+sum);
}

 public static void main(String[] args)
  {
    add A1= new add();
    A1.read();
    A1.calc();
  }
}
