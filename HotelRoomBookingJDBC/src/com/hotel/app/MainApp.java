package com.hotel.app;
import java.util.Scanner;
import com.hotel.dao.BookingDAO;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        BookingDAO dao = new BookingDAO();

        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    dao.viewRooms();
                    break;
                case 2:
                    System.out.print("Enter Room ID: ");
                    int roomId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    dao.bookRoom(roomId, name);
                    break;
                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }

	}

}
