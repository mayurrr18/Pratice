
import java.util.Arrays;
import java.util.Scanner;

public class MultiDimension {
    public static void main(String[] args) {
        int[][] arr=new int[3][3];

        System.out.println(arr.length);

        Scanner ip=new Scanner(System.in);

        int row;
        int colm;

        for (row = 0; row<arr.length; row++) {
          for(colm=0;colm<arr[row].length;colm++) {
            arr[row][colm]=ip.nextInt();
          }
            ///input lene ke liye loop liya tha

        }

         /*  for ( row = 0; row < arr.length; row++) {
          //for each col in every row
          for ( colm = 0; colm < arr[row].length; colm++) {
              System.out.print(arr[row][colm] + " ");
           }
           //ouput ko show karne ke liye use kar rahe hai
         System.out.println();           
        }

        for(row=0;row<arr.length;row++){
            System.out.println(Arrays.toString(arr[row]));
        }*/

        for(int[] nums:arr){
 System.out.println(Arrays.toString(nums));
        }
    }
}
