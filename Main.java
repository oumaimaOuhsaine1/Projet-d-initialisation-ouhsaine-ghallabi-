import models.Course;
import models.Student;
import service.UniversityService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UniversityService service = new UniversityService();
        Scanner sc = new Scanner(System.in, "UTF-8");
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Lister étudiants");
            System.out.println("2 - Ajouter étudiant");
            System.out.println("3 - Lister cours");
            System.out.println("4 - Ajouter cours");
            System.out.println("5 - Inscrire étudiant");
            System.out.println("6 - Lister cours d’un étudiant");
            System.out.println("7 - Supprimer étudiant");
            System.out.println("0 - Quitter");
            System.out.print("Choix : ");

            try {
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        service.listStudents().forEach(
                                s -> System.out.println(s.getId() + " - " + s.getName() + " - " + s.getEmail()));
                        break;
                    case 2:
                        System.out.print("Nom : ");
                        String name = sc.nextLine();
                        System.out.print("Email : ");
                        String email = sc.nextLine();
                        service.addStudent(name, email);
                        System.out.println("Étudiant ajouté.");
                        break;
                    case 3:
                        service.listCourses().forEach(c -> System.out.println(c.getId() + " - " + c.getTitle()));
                        break;
                    case 4:
                        System.out.print("Titre du cours : ");
                        String title = sc.nextLine();
                        service.addCourse(title);
                        System.out.println("Cours ajouté.");
                        break;
                    case 5:
                        System.out.print("ID étudiant : ");
                        int sid = sc.nextInt();
                        System.out.print("ID cours : ");
                        int cid = sc.nextInt();
                        sc.nextLine();
                        service.enroll(sid, cid);
                        System.out.println("Inscription ajoutée.");
                        break;
                    case 6:
                        System.out.print("ID étudiant : ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Cours de l'étudiant:");
                        service.getCoursesForStudent(id)
                                .forEach(c -> System.out.println(c.getId() + " - " + c.getTitle()));
                        break;
                    case 7:
                        System.out.print("ID étudiant à supprimer : ");
                        int del = sc.nextInt();
                        sc.nextLine();
                        service.deleteStudent(del);
                        System.out.println("Étudiant supprimé.");
                        break;
                    case 0:
                        System.out.println("Au revoir !");
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Entrée invalide, recommence.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Erreur: " + e.getMessage());
                e.printStackTrace();
            }
        }
        sc.close();
    }
}
