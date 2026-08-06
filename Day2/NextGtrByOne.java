package Day2;

public class NextGtrByOne{
   public static void main(String[] args) {
     int []arr = {2,3,5,6,8,10};
     for(int i = 0; i <arr.length-1;i++){
             if(arr[i+1]==arr[i]+1){
                System.out.println(arr[i]+"");
             }
     }
   }
}
