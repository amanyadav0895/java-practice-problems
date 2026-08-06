package Day1;

public class divi {
    public static void main(String[]args){
        int n=30;
        int count = 0;
        for(int i=1; i<n; i++){
         
            if(i % 3 == 0 && i % 5 == 0){
          
            count++;

         }

        }
        System.out.println(count);
    }
}
