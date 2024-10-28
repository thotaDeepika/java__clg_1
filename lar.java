import java.util.*;
class emp{
    int num1;
    int num2,num3,largest;
    public void read()
    {
        Scanner sn=new Scanner(System.in);
        System.out.println("num1");
        num1=sn.nextInt();
        System.out.println("num2");
        num2=sn.nextInt();
        num3=sn.nextInt();
    }
    public void calc()
    {
        if (num1 >= num2) {
            if (num1 >= num3) {
                largest = num1;
            } else {
                largest = num3;
            }
        } else {
            if (num2 >= num3) {
                largest = num2;
            } else {
                largest = num3;
            }
        }
        System.out.println("largest:"+largest);
    }
    
    public static void main(String[] args)
    {
        emp V1 = new emp();
        V1.read();
        V1.calc();
    }
}
