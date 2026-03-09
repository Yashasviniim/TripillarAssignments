package MODULE4;

    public class StringImmutable {
        public static void main(String[] args) {

            String s = "Hello";
            s.concat(" World");

            System.out.println(s); // Still Hello

            s = s.concat(" World");
            System.out.println(s); // Hello World
        }
    }

