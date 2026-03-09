package MODULE4;

class Student {

    static String college = "Sapthagiri College";
    String name;

    Student(String name) {
        this.name = name;
    }

    static void displayCollege() {
        System.out.println("College: " + college);
    }

    void display() {
        System.out.println(name + " studies at " + college);
    }

    public static void main(String[] args) {

        Student s1 = new Student("Ram");
        Student s2 = new Student("Shyam");

        s1.display();
        s2.display();

        Student.displayCollege();
    }
}