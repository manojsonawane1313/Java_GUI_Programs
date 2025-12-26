public class array_2 {
    public static void main(String [] args){
        int[] array=new int[5];
        // int array[]=new int[5];               both syntax are valid
        array[0]=10;
        array[1]=12;
        array[2]=14;
        array[3]=16;
        array[4]=17;

        for(int i=0; i<5; i++){
            System.out.println(array[i]);
        }
    }    
}
