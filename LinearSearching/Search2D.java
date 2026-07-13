import java.util.Arrays;
public class Search2D {
    public static void main(String[] args) {
        int[][] arr={
               {2,5,7},
               {9,4,2,6},
               {1,45,67}
              };
              
              System.out.println(Arrays.toString(search(arr, 45)));

              System.out.println(max(arr));
    }



    static int[] search(int[][] arr,int target){
        
        for (int i = 0; i < arr.length; i++) {
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }




      static int max(int[][] arr){
        int max=Integer.MIN_VALUE;
        for(int[] num:arr){
            for(int element:num){
                if(element>max){
                    max=element;
                }
            }
        }
        return max;

      }
}
