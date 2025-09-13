package texasgym;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MemberManager manager = new MemberManager();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Texas Gym Management System ---");
            System.out.println("1. Add Member");
            System.out.println("2. View All Members");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            switch (choice) {
                case 1:
                    System.out.print("Enter member name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter membership type: ");
                    String type = scanner.nextLine();
                    manager.addMember(name, age, type);
                    System.out.println("Member added successfully.");
                    break;
                case 2:
                    List<Member> members = manager.getAllMembers();
                    if (members.isEmpty()) {
                        System.out.println("No members found.");
                    } else {
                        for (Member member : members) {
                            System.out.println(member);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter member ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter new age: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new membership type: ");
                    String newType = scanner.nextLine();
                    if (manager.updateMember(updateId, newName, newAge, newType)) {
                        System.out.println("Member updated successfully.");
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter member ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    if (manager.deleteMember(deleteId)) {
                        System.out.println("Member deleted successfully.");
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
} 