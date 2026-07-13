import java.util.Arrays;
public class Search2D {
    public static void main(String[] args) {
        int[][] arr={
               {2,5,7},
               {9,4,2,6},
               {1,45,67}
              };
              
              System.out.println(Arrays.toString(search(arr, 45)));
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


}
