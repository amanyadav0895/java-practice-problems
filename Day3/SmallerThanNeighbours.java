package Day3;

public class SmallerThanNeighbours {
    public static void main(String[] args) {

        int[] arr = {2,8,3,9,4,7,5};

        int count = 0;

        for (int i = 1; i < arr.length - 1; i++) {

            if (arr[i] < arr[i-1] && arr[i] < arr[i+1]) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
