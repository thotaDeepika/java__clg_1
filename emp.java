import java.util.*;
class emp{
    int age;
    int years;
    public void read()
    {
        Scanner sn=new Scanner(System.in);
        System.out.println("age");
        age=sn.nextInt();
        System.out.println("years of exp");
        years=sn.nextInt();
    }
    public void calc()
    {
        if (age >= 21 && years >= 2)
        {
            System.out.println("Eligible");
        }
        else
        {
             System.out.println("not Eligible");
        }
    }
    public static void main(String[] args)
    {
        emp V1 = new emp();
        V1.read();
        V1.calc();
    }
}
