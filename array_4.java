import java.util.Scanner;

public class array_4 {
    public static void main(String[] args){
       System.out.println("enter the size of the array");
       Scanner input=new Scanner(System.in);
       int size=input.nextInt();

       int array[]=new int[size];


       for(int i=0; i<size; i++){
        array[i]=input.nextInt();

       }

     

        for(int j=0;j<size;j++){
            System.out.println(array[j]);

        }

       }
   

       

   
    }

