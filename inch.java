import java.util.*;
class inch{
  double i;
public void read()
{
  Scanner sn=new Scanner (System.in);
  System.out.println("input a value for inch:");
  i=sn.nextDouble();
}
public void calc()
{
  System.out.println(""+i+" inch is "+(i*0.0254)+" meters ");
}

 public static void main(String[] args)
  {
    inch I1= new inch();
    I1.read();
    I1.calc();
  }
}
