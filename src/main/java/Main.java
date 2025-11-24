import java.util.Scanner;
public class Main {
  public static void main(String[] args) 
  {
    Scanner scan= new Scanner(System.in);
    System.out.println("Enter the number of rows");
    int x=scan.nextInt();
    for (int i=1;i<=x;i++)
      {
        System.out.print("*");
      }
    System.out.println();
    for(int i=1;i<x-1;i++)
      {
        System.out.println("*"+" ".repeat(x-2)+"*");
      }
    for (int i=1;i<=x;i++)
      {
        System.out.print("*");
      }
    System.out.println();

    System.out.println("enter the number of rows");
    int y=scan.nextInt();
//--------------------------------------------------------------------
    int n=x;
    for(int i=0;i<x-1;i++)
      {
        System.out.println( " ".repeat(n-1)+"*".repeat(x-(n-1)));
        n--;
      }
    for(int j=0;j<x;j++)
      {
        System.out.print("*");
      }
//--------------------------------------------------------------------
    System.out.println();
    
    int m=x;
    System.out.println(" ".repeat(x)+"*");
    for(int i=1;i<x-1;i++)
      {
        System.out.println( " ".repeat(m-1)+"*"+" ".repeat(x-(m))+"*");
        m--;
      }
    System.out.print(" ");
    for(int j=0;j<x;j++)
      {
        System.out.print("*");
      }
  }
}