public class Practice_20261226 {
    public static void main(String[] args) {

        int[] books = {10, 20, 30, 40, 50};
        int target = 40;

        int answer = -1;
        int left = 0;
        int right = books.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (books[mid] == target) {
                answer = mid;
                break;
            } else if (books[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(answer);
    }
}