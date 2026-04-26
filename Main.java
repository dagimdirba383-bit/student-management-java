class Student {
    String name;
    int id;
    double mark;

    Student(String name, int id, double mark) {
        this.name = name;
        this.id = id;
        this.mark = mark;
    
    }

    void show() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Mark: " + mark);
        
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Mahilet", 101, 89.5);
        Student s2 = new Student("Sara", 102, 92.0);

        s1.show();
        s2.show();
    }
}
