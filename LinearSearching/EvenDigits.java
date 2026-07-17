//https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/

public class EvenDigits {
    public static void main(String []arg){
        int[] num={23,4,2233,1,5};
        System.out.println(findnumber(num));
    }

    static int findnumber(int[] nums){
        int count=0;
        for(int num:nums){
            if(even(num)){
               count++;
            }

        }
        return count;

    }
    
    static boolean even(int num){
        int noofdigit=digit(num);
        if(noofdigit%2==0){
            return true;
        }
        return false;
    }

    static int digit(int num){
        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }
}
