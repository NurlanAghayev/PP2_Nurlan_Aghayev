import java.util.Objects;

class Person {
    private String firstName, lastName, gender;

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public boolean equals(Person p) {
        if (p == null) return false;
        return Objects.equals(firstName, p.firstName)
            && Objects.equals(lastName, p.lastName)
            && Objects.equals(gender, p.gender);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + gender + ")";
    }
}

class Teacher extends Person {
    private String department;
    private String[] courses;

    public Teacher(String firstName, String lastName, String gender, String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public boolean equals(Teacher t) {
        return t != null && super.equals(t)
            && Objects.equals(department, t.department)
            && java.util.Arrays.equals(courses, t.courses);
    }

    @Override
    public String toString() {
        return "Teacher: " + super.toString() + ", Dept=" + department + ", Courses=" + java.util.Arrays.toString(courses);
    }
}

class Student extends Person {
    private String studentId;

    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() { return studentId; }
    public boolean equals(Student s) {
        return s != null && super.equals(s) && Objects.equals(studentId, s.studentId);
    }

    @Override
    public String toString() {
        return "Student: " + super.toString() + ", ID=" + studentId;
    }
}

class PhdStudent extends Student {
    private String department;
    private String[] courses;

    public PhdStudent(String firstName, String lastName, String gender, String studentId, String department, String[] courses) {
        super(firstName, lastName, gender, studentId);
        this.department = department;
        this.courses = courses;
    }

    public boolean equals(PhdStudent pStud) {
        return pStud != null && super.equals(pStud)
            && Objects.equals(department, pStud.department)
            && java.util.Arrays.equals(courses, pStud.courses);
    }

    @Override
    public String toString() {
        return "PhdStudent: " + super.toString() + ", Dept=" + department + ", Courses=" + java.util.Arrays.toString(courses);
    }
}

public class PersonHierarchyDemo {
    public static void main(String[] args) {
        Person p = new Person("Ali", "Aliyev", "M");
        Teacher t = new Teacher("Leyla", "Mammadova", "F", "CS", new String[]{"PP2", "OOP"});
        Student s = new Student("Nurlan", "Aghayev", "M", "16699");
        PhdStudent phd = new PhdStudent("Aylin", "Huseynova", "F", "9001", "CS", new String[]{"ML"});
        System.out.println(p);
        System.out.println(t);
        System.out.println(s);
        System.out.println(phd);
    }
}
