import java.util.*;
class bmi{
  Double bmi;
  Double height;
  Double weight;
 public void read()
{
  Scanner sn=new Scanner (System.in);
  System.out.println("Input the weight in pounds");
  weight=sn.nextDouble();
  System.out.println("Input the height in inches:");
  height=sn.nextDouble();
}
public void calc()
{ 
  bmi=(703*weight)/(height*height);
  System.out.println("body mass index is:"+bmi);
  
}

 public static void main(String[] args)
  {
    bmi T1= new bmi();
    T1.read();
    T1.calc();
  }
}
