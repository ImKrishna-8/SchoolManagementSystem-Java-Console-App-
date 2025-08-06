import java.util.Scanner;

interface globalInfo {
    int StudentSize = 30;
    int TeacherSize = 5;
}

class Student implements globalInfo {
    String name;
    String er;
    int age;
    String branch;
    int sem;
    static int NoOfStudent = 0;

    void add(String name, String er, int age, String branch, int sem) {
        if (NoOfStudent < StudentSize) {
            this.name = name;
            this.age = age;
            this.er = er;
            this.branch = branch;
            this.sem = sem;
        } else {
            System.out.println("Classroom FULL!!");
        }
    }
}

class Teacher implements globalInfo {
    int teacheId;
    String subjectTaught;
    String name;
    String education;
    static int NoOfTeacher = 0;

    void add(int id, String subject, String name, String education) {
        if (NoOfTeacher < TeacherSize) {
            this.teacheId = id;
            this.subjectTaught = subject;
            this.name = name;
            this.education = education;
        } else {
            System.out.println("Teacher FULL!!");
        }
    }

}

public class School implements globalInfo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[StudentSize];
        Teacher[] teachers = new Teacher[TeacherSize];
        int tindex = 0, sindex = 0;
        int choice = 0;

        while (choice != 4) {
            System.out.println("=================================");
            System.out.println("            SCHOOL               ");
            System.out.println("=================================");
            System.out.println("| 1. Principal                  |");
            System.out.println("| 2. Teacher                    |");
            System.out.println("| 3. Student                    |");
            System.out.println("| 4. Exit                       |");
            System.out.println("=================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    boolean isAuthenticate = false;
                    System.out.println("hello Principal!!");
                    while (!isAuthenticate) {
                        System.out.println("===================================");
                        System.out.println("         LOGIN FOR PRINCIPAL      ");
                        System.out.println("===================================");
                        System.out.print("Please Enter your ID: ");
                        int id = sc.nextInt();
                        if (id != 6014) {
                            System.out.println("sorry Wrong ID");
                            continue;
                        }
                        System.out.print("Please Enter your Password: ");
                        int pass = sc.nextInt();
                        if (pass != 2507) {
                            System.out.println("sorry Wrong Password");
                            continue;
                        }
                        isAuthenticate = true;
                    }
                    if (isAuthenticate) {
                        System.out.println("Okay You Are Principal ");
                        System.out.println();
                        System.out.println();
                        int pc = 0;
                        while (pc != 5) {
                            System.out.println("===================================");
                            System.out.println("             PRINCIPAL             ");
                            System.out.println("===================================");
                            System.out.println("What do you want to do?");
                            System.out.println("-----------------------------------");
                            System.out.println("1. Add Teacher to School");
                            System.out.println("2. Add Student to School");
                            System.out.println("3. View Teachers");
                            System.out.println("4. View Students");
                            System.out.println("5. Previous Menu");
                            System.out.println("===================================");
                            System.out.print("Enter your choice: ");

                            pc = sc.nextInt();

                            // Principal Choices
                            switch (pc) {
                                case 1:
                                    System.out.print("Enter Teacher ID: ");
                                    int tid = sc.nextInt();
                                    sc.nextLine();
                                    System.out.print("Enter Subject will taugth: ");
                                    String subject = sc.nextLine();
                                    System.out.print("Enter Name: ");
                                    String tname = sc.nextLine();
                                    System.out.print("Enter Education of Teacher: ");

                                    String teducation = sc.nextLine();
                                    teachers[tindex] = new Teacher();
                                    teachers[tindex].add(tid, subject, tname, teducation);
                                    System.out.println("\n Teacher Added Successfully! \n");
                                    tindex++;
                                    Teacher.NoOfTeacher++;
                                    break;
                                case 2:
                                    sc.nextLine();
                                    System.out.print("Enter Student enrollment: ");
                                    String ser = sc.nextLine();
                                    System.out.print("Enter Name: ");
                                    String sname = sc.nextLine();
                                    System.out.print("Enter Age: ");
                                    int sage = sc.nextInt();
                                    sc.nextLine();
                                    System.out.print("Enter Branch: ");
                                    String branch = sc.nextLine();
                                    System.out.print("Enter Semester: ");
                                    int sem = sc.nextInt();
                                    sc.nextLine();

                                    students[sindex] = new Student();
                                    students[sindex].add(sname, ser, sage, branch, sem);
                                    sindex++;
                                    Student.NoOfStudent++;
                                    System.out.println("Stduent Added Successfully");
                                    break;
                                case 3:
                                    if (tindex == 0) {
                                        System.out.println("There is No teacher in School");
                                        break;
                                    }
                                    System.out.println();
                                    System.out.println();

                                    System.out.println("Teacher's LIST ");
                                    System.out.println(
                                            "--------------------------------------------------------------------------");
                                    System.out.println();

                                    System.out.printf("\n%-5s %-20s %-20s %-20s\n", "ID", "Name", "Education",
                                            "Subject");
                                    System.out.println(
                                            "--------------------------------------------------------------------------");
                                    for (int i = 0; i < tindex; i++) {
                                        System.out.printf("%-5d %-20s %-20s %-20s\n",
                                                teachers[i].teacheId,
                                                teachers[i].name,
                                                teachers[i].education,
                                                teachers[i].subjectTaught);
                                    }
                                    System.out.println(
                                            "--------------------------------------------------------------------------");

                                    System.out.println();
                                    System.out.println();
                                    break;
                                case 4:
                                    if (sindex == 0) {
                                        System.out.println("There is No Students in School");
                                        break;
                                    }
                                    System.out.println();
                                    System.out.println();

                                    System.out.println("Student's LIST ");
                                    System.out.println(
                                            "--------------------------------------------------------------------------");
                                    System.out.println();

                                    System.out.printf("%-15s %-20s %-15s %-10s %-5s\n",
                                            "Enrollment", "Name", "Branch", "Semester", "Age");
                                    System.out.println(
                                            "----------------------------------------------------------------------");

                                    for (int i = 0; i < sindex; i++) {
                                        System.out.printf("%-15s %-20s %-15s %-10d %-5d\n",
                                                students[i].er,
                                                students[i].name,
                                                students[i].branch,
                                                students[i].sem,
                                                students[i].age);
                                    }
                                    System.out.println();
                                    System.out.println();

                                    break;
                                case 5:
                                    System.out.println("Previous Menu-");
                                    break;
                                default:
                                    if (choice < 1 || choice > 5) {
                                        System.out.println("===================================");
                                        System.out.println("⚠️  Wrong Input. Please enter a valid option.");
                                        System.out.println("===================================");
                                    }

                            }
                        }
                    }
                    break;
                case 2:

                    if (tindex == 0) {
                        System.out.println("There is No teacher in School");
                        break;
                    }
                    System.out.println("hello Teacher");
                    Teacher LoggedTeacher = null;
                    boolean isExist = false;
                    sc.nextLine();
                    while (!isExist) {
                        System.out.println("===================================");
                        System.out.println("         LOGIN FOR TEACHER         ");
                        System.out.println("===================================");
                        System.out.print("Enter Your ID: ");
                        int tid = sc.nextInt();
                        sc.nextLine();
                        for (int i = 0; i < tindex; i++) {
                            if (tid == teachers[i].teacheId) {
                                LoggedTeacher = teachers[i];
                                isExist = true;
                                break;
                            }
                        }
                    }
                    System.out.println();
                    System.out.println("Login Successfully");
                    System.out.println();
                    int tc = 0;

                    while (tc != 4) {
                        System.out.println("+----------------------------+");
                        System.out.println("|         TEACHER            |");
                        System.out.println("+----------------------------+");
                        System.out.println("| 1 | Add Student to School  |");
                        System.out.println("| 2 | View Students          |");
                        System.out.println("| 3 | View Profile           |");
                        System.out.println("| 4 | Previous Menu          |");
                        System.out.println("+----------------------------+");
                        System.out.print("Enter your choice: ");

                        tc = sc.nextInt();
                        sc.nextLine();

                        // Teacher Choices
                        switch (tc) {
                            case 1:
                                System.out.print("Enter Student enrollment: ");
                                String ser = sc.nextLine();
                                System.out.print("Enter Name: ");
                                String sname = sc.nextLine();
                                System.out.print("Enter Age: ");
                                int sage = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Enter Branch: ");
                                String branch = sc.nextLine();
                                System.out.print("Enter Semester: ");
                                int sem = sc.nextInt();
                                sc.nextLine();

                                students[sindex] = new Student();
                                students[sindex].add(sname, ser, sage, branch, sem);
                                sindex++;
                                Student.NoOfStudent++;
                                System.out.println("Stduent Added Successfully");
                                break;

                            case 2:
                                if (sindex == 0) {
                                    System.out.println("There is No Student in School");
                                    break;
                                }
                                System.out.println();
                                System.out.println();

                                System.out.println("Student's LIST ");
                                System.out.println(
                                        "--------------------------------------------------------------------------");
                                System.out.println();
                                System.out.printf("\n%-20s %-18s %-10s %-10s\n", "Name", "Enrollment", "Branch",
                                        "Semester");
                                System.out
                                        .println("------------------------------------------------------------------");

                                for (int i = 0; i < sindex; i++) {
                                    System.out.printf("%-20s %-18s %-10s %-10s\n",
                                            students[i].name,
                                            students[i].er,
                                            students[i].branch,
                                            students[i].sem);
                                }
                                System.out.println();
                                System.out.println();
                                break;
                            case 3:
                                System.out.println();
                                System.out.println();

                                System.out.println("Your Profile");
                                System.out.println(
                                        "--------------------------------------------------------------------------");
                                System.out.println();
                                System.out.println("+----------------+----------------------+");
                                System.out.printf("| %-14s | %-20s |\n", "Teacher ID", LoggedTeacher.teacheId);
                                System.out.printf("| %-14s | %-20s |\n", "Name", LoggedTeacher.name);
                                System.out.printf("| %-14s | %-20s |\n", "Subject Taught", LoggedTeacher.subjectTaught);
                                System.out.printf("| %-14s | %-20s |\n", "Education", LoggedTeacher.education);
                                System.out.println("+----------------+----------------------+");
                                System.out.println();
                                System.out.println();
                                break;
                            case 4:
                                System.out.println("Previous Menu-");
                                break;
                            default:
                                if (choice < 1 || choice > 3) {
                                    System.out.println("===================================");
                                    System.out.println("⚠️  Wrong Input. Please enter a valid option.");
                                    System.out.println("===================================");
                                }
                                break;
                        }
                    }

                    break;
                case 3:
                    if (sindex == 0) {
                        System.out.println("There is No Student in School");
                        break;
                    }
                    String enrollment;
                    Student LoggedStudent = null;
                    boolean isStudentAuthenticate = false;
                    sc.nextLine();
                    while (!isStudentAuthenticate) {
                        System.out.println("===================================");
                        System.out.println("         LOGIN FOR STUDENT         ");
                        System.out.println("===================================");
                        System.out.println("Enter your Enrollment No:");
                        enrollment = sc.nextLine();

                        for (int i = 0; i < sindex; i++) {
                            if (enrollment.equals(students[i].er)) {
                                isStudentAuthenticate = true;
                                LoggedStudent = students[i];
                                break;
                            }
                        }
                        if (!isStudentAuthenticate) {
                            System.out.println("👀 Enrollment not found. Try again.");
                        }
                    }
                    System.out.println();
                    System.out.println("Login Successfully");
                    System.out.println();
                    int stc = 0;
                    while (stc != 3) {
                        System.out.println("+-----------------------------+");
                        System.out.println("|            STUDENT          |");
                        System.out.println("+-----------------------------+");
                        System.out.println("| 1 | See All Teachers        |");
                        System.out.println("| 2 | View Profile            |");
                        System.out.println("| 3 | Previous Menu           |");
                        System.out.println("+-----------------------------+");
                        System.out.print("Enter your choice: ");

                        stc = sc.nextInt();
                        sc.nextLine();

                        // Student Choices
                        switch (stc) {
                            case 1:
                                if (tindex == 0) {
                                    System.out.println("There is no Teacher in School");
                                    break;
                                }
                                System.out.println();
                                System.out.println();

                                System.out.println("Teacher's LIST ");
                                System.out.println(
                                        "--------------------------------------------------------------------------");
                                System.out.println();
                                System.out.printf("\n%-5s %-20s %-20s\n", "ID", "Name", "Subject");
                                System.out.println("--------------------------------------------------");
                                for (int i = 0; i < tindex; i++) {
                                    System.out.printf("%-5d %-20s %-20s\n",
                                            teachers[i].teacheId,
                                            teachers[i].name,
                                            teachers[i].subjectTaught);
                                }
                                System.out.println("--------------------------------------------------");
                                System.out.println();
                                System.out.println();
                                break;
                            case 2:
                                System.out.println();
                                System.out.println();

                                System.out.println("Your Profile");
                                System.out.println(
                                        "--------------------------------------------------------------------------");
                                System.out.println();
                                System.out.println("+----------------+----------------------+");
                                System.out.printf("| %-14s | %-20s |\n", "Enrollment", LoggedStudent.er);
                                System.out.printf("| %-14s | %-20s |\n", "Name", LoggedStudent.name);
                                System.out.printf("| %-14s | %-20s |\n", "Branch", LoggedStudent.branch);
                                System.out.printf("| %-14s | %-20s |\n", "Semester", LoggedStudent.sem);
                                System.out.printf("| %-14s | %-20d |\n", "Age", LoggedStudent.age);
                                System.out.println("+----------------+----------------------+");
                                System.out.println();
                                System.out.println();
                                break;
                            case 3:
                                System.out.println("Previous Menu-");
                                break;
                            default:
                                if (choice < 1 || choice > 3) {
                                    System.out.println("===================================");
                                    System.out.println("⚠️  Wrong Input. Please enter a valid option.");
                                    System.out.println("===================================");
                                }
                                break;
                        }
                    }
                    break;
                case 4:
                    System.out.println("you will Exit soon...");
                    break;
                default:
                    if (choice < 1 || choice > 4) {
                        System.out.println("===================================");
                        System.out.println("⚠️  Wrong Input. Please enter a valid option.");
                        System.out.println("===================================");
                    }
            }

        }
        System.out.println("your Exited");
    }
}