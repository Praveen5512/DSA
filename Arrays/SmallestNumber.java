
class SmallestNumber{
    public static void main(String[] args) {
        LargestNumber l1 = new LargestNumber();
        int arr[]=l1.arrayGenerator(10);
        System.out.println(smallestNumber(arr));        
    }
    public static int smallestNumber(int[] arr) {
        int smallest=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(smallest>arr[i]){
                smallest = arr[i];
            }
        }
        
        return smallest;
    }
}