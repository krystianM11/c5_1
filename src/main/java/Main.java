/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/






import java.io.IOException;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            Scanner input = new Scanner(System.in);
            Service s = new Service();

            while (true) {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Dodaj studenta");
                System.out.println("2. Wypisz wszystkich studentów");
                System.out.println("3. Wyjście");
                System.out.println("4. Wyszukaj studenta po imieniu");
                System.out.print("Wybierz opcję: ");

                int option = input.nextInt();
                input.nextLine(); 

                switch (option) {

                    case 1:
                        System.out.println("Podaj imię studenta:");
                        String name = input.nextLine();

                        System.out.println("Podaj wiek studenta:");
                        int age = input.nextInt();
                        input.nextLine();

                        System.out.println("Podaj datę urodzenia (YYYY-MM-DD):");
                        String birthDate = input.nextLine();

                        s.addStudent(new Student(name, age, birthDate));
                        System.out.println("Dodano studenta.");
                        break;

                    case 2:
                        var students = s.getStudents();
                        if (students.isEmpty()) {
                            System.out.println("Brak studentów.");
                        } else {
                            for (Student st : students) {
                                System.out.println(st.ToString());
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Zakończono program.");
                        input.close();
                        return;

                    case 4:
                        System.out.println("Podaj imię studenta do wyszukania:");
                        String searchName = input.nextLine();

                        Student found = s.findStudentByName(searchName);
                        if (found == null) {
                            System.out.println("Nie znaleziono studenta o imieniu: " + searchName);
                        } else {
                            System.out.println("Znaleziono: " + found.ToString());
                        }
                        break;

                    default:
                        System.out.println("Nieprawidłowa opcja.");
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
