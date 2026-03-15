package MODULE7;

class SearchComparison {

    static int linearSearch(int arr[], int key) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == key)
                return i;
        }
        return -1;
    }

    static int binarySearch(int arr[], int key) {

        int low = 0;
        int high = arr.length - 1;

        while(low <= high) {

            int mid = (low + high) / 2;

            if(arr[mid] == key)
                return mid;

            else if(arr[mid] < key)
                low = mid + 1;

            else
                high = mid - 1;
        }

        return -1;
    }

    public static void main(String args[]) {

        int arr[] = {10,20,30,40,50,60,70,80,90};

        int key = 70;

        int lin = linearSearch(arr, key);
        int bin = binarySearch(arr, key);

        System.out.println("Linear Search Index: " + lin);
        System.out.println("Binary Search Index: " + bin);

        System.out.println("Linear Search Time Complexity: O(n)");
        System.out.println("Binary Search Time Complexity: O(log n)");
    }
}