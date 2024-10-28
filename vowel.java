import java.util.*;
class vowel{
    char ch;
    public void read()
    {
        Scanner sn=new Scanner(System.in);
        ch=sn.next().charAt(0);
    }
    public void calc()
    {
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            System.out.println("Its a vowel");
        }
        else
        {
             System.out.println("its not a vowel");
        }
    }
    public static void main(String[] args)
    {
        vowel V1 = new vowel();
        V1.read();
        V1.calc();
    }
}
