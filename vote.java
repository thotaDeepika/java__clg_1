import java.util.*;
class vote{
    int age;
    public void read()
    {
        Scanner sn=new Scanner(System.in);
        age=sn.nextInt();
    }
    public void calc()
    {
        if (age>=18 && age<68)
        {
            System.out.println("Eligible to vote");
        }
        else
        {
            System.out.println("not Eligible to vote");
        }
    }
    public static void main(String[] args)
    {
        vote V1 = new vote();
        V1.read();
        V1.calc();
    }
}
