import java.util.Scanner;
public class OgrenciYonetimSistemi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentService service = new StudentService();
        while (true) {
            showMenu();
            int choice = input.nextInt();
            switch (choice) {
                case 1: service.addStudent();
                    break;
                case 2: service.listStudents();
                    break;
                case 3: service.deleteStudent();
                    break;
                case 4: service.updateStudent();
                    break;
                case 5: service.searchStudent();
                    break;
                case 0: System.out.println("Program sonlandırılıyor...");
                    return;
                default: System.out.println("Geçersiz seçim!");
            }
        }
    }
    public static void showMenu() {
        System.out.println("--- Öğrenci Yönetim Sistemi ---");
        System.out.println("1- Öğrenci Ekle");
        System.out.println("2- Öğrencileri Listele");
        System.out.println("3- Öğrenci Sil");
        System.out.println("4- Öğrenci Güncelle");
        System.out.println("5- Öğrenci Ara");
        System.out.println("0- Çıkış");
        System.out.print("Seçiminiz: ");
    }
}