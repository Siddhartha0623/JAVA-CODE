class Student {
    // Private variables (data hiding)
    private String name;
    private int age;

    // Setter method (to set value)
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Getter method (to get value)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

// Main class
public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();

        // Setting values using setter
        s.setName("Siddhartha");
        s.setAge(20);

        // Getting values using getter
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());
    }
}