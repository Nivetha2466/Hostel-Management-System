 package main;

import java.util.Scanner;
import dao.StudentDAO;
import dao.RoomDAO;
import dao.AllocationDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO sdao = new StudentDAO();
        RoomDAO rdao = new RoomDAO();
        AllocationDAO adao = new AllocationDAO();

        int choice;

        do {
            System.out.println("\n===== HOSTEL SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Room");
            System.out.println("4. View Rooms");
            System.out.println("5. Allocate Room");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Dept: ");
                    String dept = sc.nextLine();

                    sdao.addStudent(id, name, dept);
                    break;

                case 2:
                    sdao.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Room ID: ");
                    int rid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Type: ");
                    String type = sc.nextLine();

                    System.out.print("Available (true/false): ");
                    boolean avail = sc.nextBoolean();

                    rdao.addRoom(rid, type, avail);
                    break;

                case 4:
                    rdao.viewRooms();
                    break;

                case 5:
                    System.out.print("Enter Student ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Enter Room ID: ");
                    int rm = sc.nextInt();

                    adao.allocateRoom(sid, rm);
                    break;

                case 6:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}