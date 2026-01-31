class UniformBinarySearch {

    static int uniformBinarySearch(int[] arr, int key) {
        int n = arr.length;

        // Calculate number of steps needed
        int k = (int) (Math.log(n) / Math.log(2)) + 1;

        // Precompute the jump sizes
        int[] step = new int[k];
        step[0] = (n + 1) / 2;

        for (int i = 1; i < k; i++) {
            step[i] = step[i - 1] / 2;
        }

        int index = step[0] - 1;

        // Perform search using uniform steps
        for (int i = 1; i < k; i++) {

            if (index < 0 || index >= n) {
                return -1;
            }

            if (arr[index] == key) {
                return index;
            } else if (key < arr[index]) {
                index = index - step[i];
            } else {
                index = index + step[i];
            }
        }

        // Final comparison
        if (index >= 0 && index < n && arr[index] == key) {
            return index;
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int key = 38;

        int result = uniformBinarySearch(arr, key);

        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
