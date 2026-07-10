
import java.util.ArrayList;
import java.util.Scanner;
public class ArrayListEx{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        ArrayList<Integer> list =new ArrayList<>(10);
        list.add(5);
        list.add(4);
        list.add(7);
        list.add(9);
     
         list.remove(2);
         
        System.out.println(list);
        
        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
            
        }
        System.out.println(list);
    
    for(int i=0;i<5;i++){
        list.get(i);
          }
          System.out.println(list);
    }
}
