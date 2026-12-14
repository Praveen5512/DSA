/*Time complexity : O(n)
 Space complexity:(1)
 

 */

 import  java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
 

class LargestNumber{
public static int arrayLargest(int arr[]){
    int largest =0;
    for (int i = 0; i < arr.length; i++) {
        if(largest<arr[i])
        {
            largest=arr[i];
        }
    }
    return largest;

}

public  static int[] arrayGenerator(int s)
{
    
    List <Integer> l1 = new ArrayList<Integer>();
    Random random=new Random();
    for (int i = 0; i < s; i++) {
        int num= random.nextInt(1,100);
        l1.add(num);
    }
    System.out.println(l1);
    int arr[]=l1.stream().mapToInt(Integer::intValue).toArray();


    return  arr;
}

public static void main(String[] args){
    int arr[] =arrayGenerator(10);
    int largest = arrayLargest(arr);
    System.out.println(largest);
    
}

}
