package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;

import java.util.Scanner;

public class Main {

  private Scanner sc = new Scanner(System.in);
  private UserController controller = new UserController();

  public void startProgram() {
    while (true) {
      showMenu();
      int choice = sc.nextInt();

      switch (choice) {
        case 1:
          addUser();
          break;
        case 2:
          controller.showAllUsers();
          break;
        case 3:
          viewUserById();
          break;
        case 4:
          System.out.println("Exiting...");
          System.exit(0);
          break;
        default:
          System.out.println("Invalid choice!");
      }
    }
  }

  public void showMenu() {
    System.out.println("\n===== MENU =====");
    System.out.println("1. Add User Profile");
    System.out.println("2. View All Users");
    System.out.println("3. View My Profile (by ID)");
    System.out.println("4. Exit");
    System.out.print("Enter choice: ");
  }

  public void addUser() {
    sc.nextLine();

    System.out.print("Enter Name: ");
    String name = sc.nextLine();

    System.out.print("Enter Email: ");
    String email = sc.nextLine();

    System.out.print("Enter Password: ");
    String password = sc.nextLine();

    boolean result = controller.addUser(name, email, password);

    if (result) {
      System.out.println("User added successfully!");
    } else {
      System.out.println("Error inserting user!");
    }
  }

  public void viewUserById() {
    System.out.print("Enter User ID: ");
    int id = sc.nextInt();

    controller.showUserById(id);
  }

  public static void main(String[] args) {
    new Main().startProgram();
  }
}