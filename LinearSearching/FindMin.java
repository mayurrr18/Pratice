public class FindMin {
    public static void main(String[] args) {
    int arr[]={23,54,96,55,23,5,45} ;
    System.out.println(min(arr));
   
    }
    static int min(int[] arr){
        int ans=arr[0];
        for (int i = 0; i < arr.length; i++){
        if(ans >arr[i]){
            ans=arr[i];
        }
        
        }
       return ans;
    }
}

