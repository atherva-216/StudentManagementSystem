
package com.studentmanagement;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Students by Branch");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    sc.nextLine();

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Enter age: ");
                    int age = sc.nextInt();

                    Student student = new Student(
                            0, name, email, branch, age
                    );

                    try {
                        dao.addStudent(student);
                    } catch (Exception e) {
                        System.out.println("Error adding student!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 2: {
                    try {
                        List<Student> students = dao.getAllStudents();

                        if (students.isEmpty()) {
                            System.out.println("No students found!");
                        } else {
                            for (Student student : students) {
                                System.out.println("ID: " + student.getId());
                                System.out.println("Name: " + student.getName());
                                System.out.println("Email: " + student.getEmail());
                                System.out.println("Branch: " + student.getBranch());
                                System.out.println("Age: " + student.getAge());
                                System.out.println("-------------------------");
                            }
                        }

                    } catch (Exception e) {
                        System.out.println("Error retrieving students!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 3: {
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();

                    try {
                        Student student = dao.getStudentById(id);

                        if (student != null) {
                            System.out.println("Student found!");
                            System.out.println("ID: " + student.getId());
                            System.out.println("Name: " + student.getName());
                            System.out.println("Email: " + student.getEmail());
                            System.out.println("Branch: " + student.getBranch());
                            System.out.println("Age: " + student.getAge());
                        } else {
                            System.out.println("Student not found!");
                        }

                    } catch (Exception e) {
                        System.out.println("Error searching for student!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 4: {
                    System.out.print("Enter student ID to update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    try {
                        Student existingStudent = dao.getStudentById(updateId);

                        if (existingStudent != null) {
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter new email: ");
                            String newEmail = sc.nextLine();

                            System.out.print("Enter new branch: ");
                            String newBranch = sc.nextLine();

                            System.out.print("Enter new age: ");
                            int newAge = sc.nextInt();

                            Student updatedStudent = new Student(
                                    updateId,
                                    newName,
                                    newEmail,
                                    newBranch,
                                    newAge
                            );

                            dao.updateStudent(updatedStudent);

                        } else {
                            System.out.println("Student not found!");
                        }

                    } catch (Exception e) {
                        System.out.println("Error updating student!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 5: {
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();

                    try {
                        Student student = dao.getStudentById(deleteId);

                        if (student != null) {
                            System.out.println("Student details:");
                            System.out.println("Name: " + student.getName());
                            System.out.println("Email: " + student.getEmail());

                            System.out.print(
                                    "Are you sure you want to delete this student? (yes/no): "
                            );

                            sc.nextLine();
                            String confirmation = sc.nextLine();

                            if (confirmation.equalsIgnoreCase("yes")) {
                                dao.deleteStudent(deleteId);
                            } else {
                                System.out.println("Deletion cancelled.");
                            }

                        } else {
                            System.out.println("Student not found!");
                        }

                    } catch (Exception e) {
                        System.out.println("Error deleting student!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 6: {
                    sc.nextLine();

                    System.out.print("Enter branch: ");
                    String branch = sc.nextLine();

                    try {
                        List<Student> students =
                                dao.getStudentsByBranch(branch);

                        if (students.isEmpty()) {
                            System.out.println(
                                    "No students found in this branch!"
                            );
                        } else {
                            System.out.println("Students in " + branch + ":");

                            for (Student student : students) {
                                System.out.println("ID: " + student.getId());
                                System.out.println("Name: " + student.getName());
                                System.out.println("Email: " + student.getEmail());
                                System.out.println("Branch: " + student.getBranch());
                                System.out.println("Age: " + student.getAge());
                                System.out.println("-------------------------");
                            }
                        }

                    } catch (Exception e) {
                        System.out.println("Error searching by branch!");
                        e.printStackTrace();
                    }

                    break;
                }

                case 7: {
                    System.out.println(
                            "Thank you for using Student Management System!"
                    );
                    break;
                }

                default: {
                    System.out.println("Invalid choice! Try again.");
                    break;
                }
            }

        } while (choice != 7);

        sc.close();
    }
}
