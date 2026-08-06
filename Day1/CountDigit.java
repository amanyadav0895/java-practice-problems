package Day1;

public class CountDigit {
    public static void main(String[]args){
        int num = 1222345;
        int n = 2;
        int count = 0;
        while (num!=0){
            int digit = num%10;
            if(digit == n){
                count++;
                
            }
            num = num/10;

        }
        System.out.println(count );
    
}
}
