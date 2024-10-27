import java.util.*;
class speed{
  Double speed1;
  Double speed2;
  Double speed3;
  Double distance;
  Double h,m,s;
  
 public void read()
{
  Scanner sn=new Scanner (System.in);
  System.out.println("Input the distance in meters");
  distance=sn.nextDouble();
  System.out.println("Input hour:");
  h=sn.nextDouble();
  System.out.println("Input minutes:");
  m=sn.nextDouble();
  System.out.println("Input seconds:");
  s=sn.nextDouble();
}
public void calc()
{ 
  speed1=distance/((h*60*60)+(m*60)+(s));
  System.out.println("Your speed in meters/seconds:"+speed1);
  speed2=((distance/1000)/((h)+(m/60)+(s/(60*60))));
  System.out.println("Your speed in km/h:"+speed2);
  speed3=((distance/1609)/((h)+(m/60)+(s/(60*60))));
  System.out.println("Your speed in miles/h:"+speed3);
}

 public static void main(String[] args)
  {
    speed T1= new speed();
    T1.read();
    T1.calc();
  }
}
