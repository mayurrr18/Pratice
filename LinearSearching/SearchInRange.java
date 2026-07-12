public class SearchInRange {
    public static void main(String arg[]){
      int[] arr={2,4,56,4,6};
      int ans=LinearSearch(arr,5,0,4);
      System.out.println(ans);
    }

    static int LinearSearch(int[] arr,int target,int start,int end){
        int index=0;
        
     if(arr.length==0){
        return -1;
     }
       for(index=start;index<end;index++){
        int element=arr[index];
        if(target==element){
            return index;
        }
       }
       return -1;
     }
    }

