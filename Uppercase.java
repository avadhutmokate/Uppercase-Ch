import java.util.Scanner;
class Uppercase
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character : ");

        char ch = sc.next().charAt(0);
        String op = 
        (ch>=65 && ch<=90)?
        ("Uppercase"):
        ("not a Uppercase");

        System.out.println(op);


    }
}