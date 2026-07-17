
import java.util.Arrays;

public class BuildArray1920 {
    public static void main(String arg[]){
        int[] nums={0,2,1,5,3,4};
       // System.out.println(Arrays.toString(BuildArr(nums)));
       int ans[]=new int[nums.length];
        permutation(ans,0,nums);
        return ans;

    }

   // static int[] BuildArr(int[] nums){
       // int[] resultIndex=new int [nums.length];
       // for(int i=0;i<nums.length;i++){
       //     resultIndex[i]=nums[nums[i]];

       // }
       // return resultIndex;
      // int Const=1001;
      // for(int i =0;i<nums.length;i++){
      //  int a=nums[i];
      //  int b=nums[a]/Const;
      //  nums[i]=a+b*Const;
      // }
      // for (int i = 0; i <nums.length; i++) {
      //     nums[i]=nums[i]/Const;
      // }
      //  return nums;

         static int  permutation(int[] ans,int indx,int[] nums){
        if(indx==nums.length){
            return 0;
        }
        ans[indx]=nums[nums[indx]];
        return permutation(ans,indx+1,nums);
    }

    }

