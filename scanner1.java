import java.util.Scanner;


class scanner1{
public static void main(String[] args)
{
Scanner input=new Scanner(System.in);
Scanner input1=new Scanner(System.in);
Scanner input2=new Scanner(System.in);

System.out.println("enter your roll number");
int no=input.nextInt();

System.out.println("enter your name");
String name=input1.nextLine();

System.out.println("enter your grade points");
double grade=input2.nextDouble();


System.out.println("the roll number is: " + no);

System.out.println("your name is: " + name);

System.out.println("your grade points is: " + grade);





}
}