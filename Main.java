import java.util.Arrays;
import java.util.Scanner;

// Class Person sebagai parent class
class Person {
    private final String name;
    private String address;

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return name + "(" + address + ")";
    }
}

// Class Student turunan dari Person
class Student extends Person {
    private int numCourses = 0;
    private String[] courses = {};
    private int[] grades = {};

    public Student(String name, String address) {
        super(name, address);
    }

    public void addCourseGrade(String course, int grade) {
        courses = Arrays.copyOf(courses, numCourses + 1);
        grades = Arrays.copyOf(grades, numCourses + 1);

        courses[numCourses] = course;
        grades[numCourses] = grade;
        numCourses++;
    }

    public void printGrades() {
        System.out.println("Daftar nilai mahasiswa:");
        for (int i = 0; i < numCourses; i++) {
            System.out.println((i + 1) + ". " + courses[i] + " = " + grades[i]);
        }
    }

    public double getAverageGrade() {
        if (numCourses == 0) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < numCourses; i++) {
            total += grades[i];
        }

        return (double) total / numCourses;
    }

    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}

// Class Teacher turunan dari Person
class Teacher extends Person {
    private int numCourses = 0;
    private String[] courses = {};

    public Teacher(String name, String address) {
        super(name, address);
    }

    public boolean addCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false;
            }
        }

        courses = Arrays.copyOf(courses, numCourses + 1);
        courses[numCourses] = course;
        numCourses++;

        return true;
    }

    public boolean removeCourse(String course) {
        int index = -1;

        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        for (int i = index; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }

        numCourses--;
        courses = Arrays.copyOf(courses, numCourses);

        return true;
    }

    public void printCourses() {
        System.out.println("Mata kuliah yang diampu dosen:");
        if (numCourses == 0) {
            System.out.println("Belum ada mata kuliah.");
        } else {
            for (int i = 0; i < numCourses; i++) {
                System.out.println((i + 1) + ". " + courses[i]);
            }
        }
    }

    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}

// Class Main untuk simulasi input menggunakan Scanner
public class Main {
    public static void main(String[] args) {
    try (Scanner input = new Scanner(System.in)) {

        System.out.println("=== PROGRAM SIMULASI PERSON, STUDENT, DAN TEACHER ===");

        System.out.println("\n=== INPUT DATA MAHASISWA ===");
        System.out.print("Masukkan nama mahasiswa: ");
        String namaMahasiswa = input.nextLine();

        System.out.print("Masukkan alamat mahasiswa: ");
        String alamatMahasiswa = input.nextLine();

        Student student = new Student(namaMahasiswa, alamatMahasiswa);

        System.out.print("Masukkan jumlah mata kuliah mahasiswa: ");
        int jumlahMatkulMahasiswa = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahMatkulMahasiswa; i++) {
            System.out.println("\nMata kuliah ke-" + (i + 1));
            System.out.print("Nama mata kuliah: ");
            String course = input.nextLine();

            System.out.print("Nilai: ");
            int grade = input.nextInt();
            input.nextLine();

            student.addCourseGrade(course, grade);
        }

        System.out.println("\n=== INPUT DATA DOSEN ===");
        System.out.print("Masukkan nama dosen: ");
        String namaDosen = input.nextLine();

        System.out.print("Masukkan alamat dosen: ");
        String alamatDosen = input.nextLine();

        Teacher teacher = new Teacher(namaDosen, alamatDosen);

        System.out.print("Masukkan jumlah mata kuliah yang diampu dosen: ");
        int jumlahMatkulDosen = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahMatkulDosen; i++) {
            System.out.println("\nMata kuliah ke-" + (i + 1));
            System.out.print("Nama mata kuliah: ");
            String course = input.nextLine();

            boolean berhasil = teacher.addCourse(course);

            if (berhasil) {
                System.out.println("Mata kuliah berhasil ditambahkan.");
            } else {
                System.out.println("Mata kuliah sudah ada, tidak bisa ditambahkan lagi.");
            }
        }

        System.out.println("\n=== HASIL DATA MAHASISWA ===");
        System.out.println(student);
        student.printGrades();
        System.out.println("Rata-rata nilai: " + student.getAverageGrade());

        System.out.println("\n=== HASIL DATA DOSEN ===");
        System.out.println(teacher);
        teacher.printCourses();

        System.out.println("\n=== SIMULASI HAPUS MATA KULIAH DOSEN ===");
        System.out.print("Masukkan nama mata kuliah yang ingin dihapus: ");
        String hapusCourse = input.nextLine();

        boolean berhasilHapus = teacher.removeCourse(hapusCourse);

        if (berhasilHapus) {
            System.out.println("Mata kuliah berhasil dihapus.");
        } else {
            System.out.println("Mata kuliah tidak ditemukan.");
        }

        System.out.println("\n=== DATA DOSEN SETELAH PENGHAPUSAN ===");
        System.out.println(teacher);
        teacher.printCourses();

        input.close();
    }
}
}

