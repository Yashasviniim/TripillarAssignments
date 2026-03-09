package MODULE5;

public class TryCatchFinallyExample {

    public static void main(String[] args) {

        try {
            int arr[] = {1,2,3};
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is invalid");
        }
        finally {
            System.out.println("Finally block always executes");
        }
    }
}