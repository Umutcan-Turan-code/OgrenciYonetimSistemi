import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
public class StudentService {
    ArrayList<Student> students=new ArrayList<Student>();
    Scanner input=new Scanner(System.in);

    public void addStudent(){
        System.out.println("Numara: ");
        int number = input.nextInt();
        for (Student s : students) {
            if (s.getNumber() == number) {
                System.out.println("Bu numarada öğrenci zaten var!");
                return;
            }
        }
        input.nextLine();
        System.out.println("Ad: ");
        String name = input.nextLine();

        System.out.println("Soyad: ");
        String lastName = input.nextLine();

        System.out.println("Bölüm: ");
        String department = input.nextLine();

        System.out.println("Ortalama: ");
        double average = input.nextDouble();

        Student newStudent = new Student(name, lastName, number, department, average);
        students.add(newStudent);

        System.out.println("Öğrenci eklendi.");
    }
    public void listStudents(){
        if (students.isEmpty()) {
            System.out.println("Öğrenci yok.");
            return;
        }
        Iterator iterator= students.iterator();
        while(iterator.hasNext()){
            Student s=(Student)iterator.next();
            System.out.println(s);
        }

    }

    public void deleteStudent(){
        System.out.print("Silinecek numara: ");
        int number = input.nextInt();
        for (Student s : students) {
            if (s.getNumber() == number) {
                students.remove(s);
                System.out.println("Silindi.");
                return;
            }
        }
        System.out.println("Bulunamadı.");

}

    public void updateStudent(){
        System.out.print("Güncellenecek numara: ");
        int number = input.nextInt();
        for (Student s : students) {
            if (s.getNumber() == number) {
                input.nextLine();

                System.out.print("Yeni Ad: ");
                s.setName(input.nextLine());

                System.out.print("Yeni Soyad: ");
                s.setLastName(input.nextLine());

                System.out.print("Yeni Bölüm: ");
                s.setDepartment(input.nextLine());

                System.out.print("Yeni Ortalama: ");
                s.setAverage(input.nextDouble());

                System.out.println("Güncellendi.");
                return;
            }
        }
        System.out.println("Bulunamadı.");
    }

    public void searchStudent(){
        System.out.print("Aranacak numara: ");
        int number = input.nextInt();
        for (Student s : students) {
            if (s.getNumber() == number) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Bulunamadı.");
    }
}
