package backend;
import java.util.ArrayList;
import java.util.Scanner;

class Student {

    int id;
    String name;
    String branch;
    double cgpa;

    Student(int id, String name,
            String branch, double cgpa) {

        this.id = id;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void displayStudent() {

        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Branch  : " + branch);
        System.out.println("CGPA    : " + cgpa);

        System.out.println("-----------------------");
    }
}

class Company {

    int id;
    String companyName;
    double minCgpa;

    Company(int id,
            String companyName,
            double minCgpa) {

        this.id = id;
        this.companyName = companyName;
        this.minCgpa = minCgpa;
    }

    void displayCompany() {

        System.out.println("Company ID   : " + id);
        System.out.println("Company Name : " + companyName);
        System.out.println("Minimum CGPA : " + minCgpa);

        System.out.println("-----------------------");
    }
}

public class PlacementManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Student> students =
            new ArrayList<>();

    static ArrayList<Company> companies =
            new ArrayList<>();

    // ================= ADD STUDENT =================

    static void addStudent() {

        try {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();

            System.out.print("Enter CGPA: ");
            double cgpa = sc.nextDouble();

            students.add(
                    new Student(id, name, branch, cgpa));

            System.out.println(
                    "Student Added Successfully!");

        } catch (Exception e) {

            System.out.println("Invalid Input.");

            sc.nextLine();
        }
    }

    // ================= VIEW STUDENTS =================

    static void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Found.");

        } else {

            for (Student s : students) {

                s.displayStudent();
            }
        }
    }

    // ================= ADD COMPANY =================

    static void addCompany() {

        try {

            System.out.print("Enter Company ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Company Name: ");
            String companyName = sc.nextLine();

            System.out.print("Enter Minimum CGPA: ");
            double minCgpa = sc.nextDouble();

            companies.add(
                    new Company(id, companyName, minCgpa));

            System.out.println(
                    "Company Added Successfully!");

        } catch (Exception e) {

            System.out.println("Invalid Input.");

            sc.nextLine();
        }
    }

    // ================= VIEW COMPANIES =================

    static void viewCompanies() {

        if (companies.isEmpty()) {

            System.out.println("No Companies Found.");

        } else {

            for (Company c : companies) {

                c.displayCompany();
            }
        }
    }

    // ================= CHECK ELIGIBILITY =================

    static void checkEligibility() {

        try {

            System.out.print(
                    "Enter Student ID: ");

            int studentId = sc.nextInt();

            Student selectedStudent = null;

            for (Student s : students) {

                if (s.id == studentId) {

                    selectedStudent = s;

                    break;
                }
            }

            if (selectedStudent == null) {

                System.out.println(
                        "Student Not Found.");

                return;
            }

            boolean eligible = false;

            System.out.println(
                    "\nEligible Companies:");

            for (Company c : companies) {

                if (selectedStudent.cgpa
                        >= c.minCgpa) {

                    System.out.println(
                            c.companyName);

                    eligible = true;
                }
            }

            if (!eligible) {

                System.out.println(
                        "No Eligible Companies.");
            }

        } catch (Exception e) {

            System.out.println(
                    "Invalid Input.");

            sc.nextLine();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println(
                    "\n===== PLACEMENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Check Eligibility");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    addCompany();
                    break;

                case 4:
                    viewCompanies();
                    break;

                case 5:
                    checkEligibility();
                    break;

                case 6:
                    System.out.println(
                            "Exiting Program...");
                    break;

                default:
                    System.out.println(
                            "Invalid Choice.");
            }

        } while (choice != 6);

        sc.close();
    }
}
