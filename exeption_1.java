public class exeption_1 {
    public static void main(String[] args){
        int a=300;
        int b=0;
        try{
        int c=a/b;
        System.out.println("the result is" +c);
    }
    catch(Exception e){
        System.out.println("we failed to divede. reason: ");
        System.out.println(e);
    }

    }
    
    
}
