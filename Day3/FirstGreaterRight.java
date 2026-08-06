package Day3;

public class FirstGreaterRight {
    public static void main(String[] args) {
        int[] arr = {4,2,5,7};
       
        for(int i = 1; i < arr.length; i++){
           int ans = -1 ;
           for(int j = i+1; j<arr.length; j++){
            if(arr[j]>arr[i]){
                ans = arr[j];
                break;

            }

           }
           System.out.println(ans + "");
        }


    }

}
