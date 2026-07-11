public class Max {

    public static void main(String[] args) {

        int[] arr = {12, 43, 4, 2, 99};

        int max = maxno(arr);

        System.out.println(max);
    }

    static int maxno(int[] arr) {

        int maxn = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > maxn) {
                maxn = arr[i];
            }
        }

        return maxn;
    }
}