import java.util.*;
public class LinearSearch{
     public static int linearSearch(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                return i;
            }
        }
        return Integer.MAX_VALUE;//when index not found
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] number={10,20,30,40,50};
        int target=sc.nextInt();
        int result=linearSearch(number, target);
        if(result !=  target){
            System.out.println("found at index :" + result);
        }
        else{
            System.out.println("not found at index");
        }
     sc.close();
    }
    
}