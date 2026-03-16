/* WAP to accept score of two cricket team(ind,pak) and 
make a decision who won the match.
*/

import java.util.Scanner;
class IfelDemo
{
    public static void main(String args[])
    {
          int pak,ind;

          Scanner sc=new Scanner(System.in);
          System.out.println("Enter score of India:");
          ind=sc.nextInt();
          System.out.println("Enter score of Pakistan");
          pak=sc.nextInt();
          if(ind>pak)
          {
               System.out.println("India won the match an the score is"+ind);
          }
          else
          {
              System.out.println("Pakistan won the match");
          }
    }
}
