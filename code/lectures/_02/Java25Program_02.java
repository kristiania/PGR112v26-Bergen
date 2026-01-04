import lectures._02.Student;

Student student1 = new Student();
Student student2 = new Student();

void main() {


    student1.setName("Alice");
    student2.setName("Bob");

    IO.println(student1.getName());
    IO.println(student2.getName());
}