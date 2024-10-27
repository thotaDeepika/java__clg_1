import java.util.*;
class temp{
  double fah;
public void read()
{
  Scanner sn=new Scanner (System.in);
  fah=sn.nextDouble();
}
public void calc()
{
  System.out.println(""+fah+" degree Fahrenheit is equal to "+((fah-32)*(5.0/9))+" in celsius");
}

 public static void main(String[] args)
  {
    temp T1= new temp();
    T1.read();
    T1.calc();
  }
}
