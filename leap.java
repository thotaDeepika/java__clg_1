import java.util.*;
class leap{
    int year;
    public void read()
    {
        Scanner sn=new Scanner(System.in);
        year=sn.nextInt();
    }
    public void calc()
    {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
        {
            System.out.println("Its a leap year");
        }
        else
        {
             System.out.println("its not a leap year");
        }
    }
    public static void main(String[] args)
    {
        leap V1 = new leap();
        V1.read();
        V1.calc();
    }
}
