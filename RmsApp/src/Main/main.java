package Main;

import Config.config;
import java.util.Scanner;

public class main {

    // View Students
    public static void viewStudents() {
        String Query = "SELECT s_id, s_name, sbj_desc, final, CASE WHEN final >= 75 THEN 'Pass' ELSE 'Fail' END AS remarks FROM tbl_grades "
                     + "JOIN tbl_students ON tbl_grades.s_id = tbl_students.s_id "
                     + "JOIN tbl_subjects ON tbl_grades.sbj_id = tbl_subjects.sbj_id";
        
        String[] votersHeaders = {"SID", "Name", "Subject", "Final", "Remarks"};
        String[] votersColumns = {"s_id", "s_name", "sbj_desc", "final", "remarks"};
        config conf = new config();
        conf.viewRecords(Query, votersHeaders, votersColumns);
    }

    public static void viewUsers() {
        String Query = "SELECT * FROM tbl_users";
        String[] votersHeaders = {"ID", "Name", "Email", "Type", "Status"};
        String[] votersColumns = {"u_id", "u_name", "u_email", "u_type", "u_status"};
        config conf = new config();
        conf.viewRecords(Query, votersHeaders, votersColumns);
    }

    // View Subjects
    public static void viewSubjects() {
        String Query = "SELECT * FROM tbl_subjects";
        String[] subjHeaders = {"Subject ID", "Code", "Description"};
        String[] subjColumns = {"sbj_id", "sbj_code", "sbj_desc"};
        config conf = new config();
        conf.viewRecords(Query, subjHeaders, subjColumns);
    }

    public static void main(String[] args) {
        config con = new config();
        config.connectDB();
        int choice;
        char cont;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.println("======================");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter email: ");
                    String em = sc.next();
                    System.out.print("Enter Password: ");
                    String pas = sc.next();

                    while (true) {
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ? AND u_pass = ?";
                        java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, em, pas);
                        String pss;
                        if (result.isEmpty()) {
                            System.out.println("INVALID CREDENTIALS");
                            break;
                        } else {
                            java.util.Map<String, Object> user = result.get(0);
                            String stat = user.get("u_status").toString();
                            String type = user.get("u_type").toString();
                             pss = user.get("u_pass").toString();
                            
                            
                            if (stat.equals("Pending")) {
                                System.out.println("Account is Pending, Contact the Admin!");
                                break;
                            } else {
                                System.out.println("LOGIN SUCCESS!");

                                if (type.equals("Admin")) {
                                    System.out.println("WELCOME TO ADMIN DASHBOARD");
                                    System.out.println("1. View Users");
                                    System.out.println("2. Approved Accounts!");
                                    System.out.println("3. User Management");
                                    System.out.print("Enter Actions: ");
                                    int respo = sc.nextInt();

                                    switch (respo) {
                                        case 1:
                                            viewUsers();
                                            System.out.print("Enter ID to Approve: ");
                                            int ids = sc.nextInt();
                                            String sql = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                            con.updateRecord(sql, "Approved", ids);
                                            break;

                                        case 2:
                                          
                                             System.out.println("\n--- PENDING ACCOUNTS ---");

                                             String pendingQuery = "SELECT * FROM tbl_users WHERE u_status = 'Pending'";
                                             String[] pHeaders = {"ID", "Name", "Email", "Type", "Status"};
                                             String[] pColumns = {"u_id", "u_name", "u_email", "u_type", "u_status"};

                                              con.viewRecords(pendingQuery, pHeaders, pColumns);

                                              System.out.print("Enter User ID to Approve: ");
                                               int approveId = sc.nextInt();

                                               String approveSQL = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                               con.updateRecord(approveSQL, "Approved", approveId);

                                              System.out.println("User approved successfully.");
   
                                            break;

                                        case 3:
                                            System.out.println("\n--- USER MANAGEMENT ---");
                                            System.out.println("1. Add User");
                                            System.out.println("2. View Users");
                                            System.out.println("3. Update User");
                                            System.out.println("4. Delete User");
                                            System.out.print("Enter Action: ");
                                            int userAction = sc.nextInt();
                                            sc.nextLine();

                                            switch (userAction) {
                                                case 1:
                                                    System.out.println("\n--- Add New User ---");
                                                    System.out.print("Enter Name: ");
                                                    String newName = sc.nextLine();
                                                    System.out.print("Enter Email: ");
                                                    String newEmail = sc.nextLine();
                                                    System.out.print("Enter User Type: ");
                                                    String newType = sc.nextLine();
                                                    System.out.print("Enter Password: ");
                                                    String newPass = sc.nextLine();

                                                    String insertSQL = "INSERT INTO tbl_users(u_name, u_email, u_type, u_pass) VALUES (?, ?, ?, ?)";
                                                    con.addRecord(insertSQL, newName, newEmail, newType, newPass);
                                                    System.out.println("User added successfully.");
                                                    break;

                                                case 2:
                                                    System.out.println("\n--- View All Users ---");
                                                    String viewSQL = "SELECT * FROM tbl_users";
                                                    String[] headers = {"ID", "Name", "Email", "Type", "Password"};
                                                    String[] columns = {"u_id", "u_name", "u_email", "u_type", "u_pass"};
                                                    con.viewRecords(viewSQL, headers, columns);
                                                    break;

                                                case 3:
                                                    System.out.println("\n--- Update User ---");
                                                    System.out.print("Enter User ID to update: ");
                                                    int updateId = sc.nextInt();
                                                    sc.nextLine();

                                                    System.out.print("Enter New Name: ");
                                                    String updName = sc.nextLine();
                                                    System.out.print("Enter New Email: ");
                                                    String updEmail = sc.nextLine();

                                                    String updateSQL = "UPDATE tbl_users SET u_name = ?, u_email = ? WHERE u_id = ?";
                                                    con.updateRecord(updateSQL, updName, updEmail, updateId);
                                                    System.out.println("User updated successfully.");
                                                    break;

                                                case 4:
                                                    System.out.println("\n--- Delete User ---");
                                                    System.out.print("Enter User ID to delete: ");
                                                    int delId = sc.nextInt();
                                                    sc.nextLine();

                                                    String deleteSQL = "DELETE FROM tbl_users WHERE u_id = ?";
                                                    con.deleteRecord(deleteSQL, delId);
                                                    System.out.println("User deleted successfully.");
                                                    break;

                                                default:
                                                    System.out.println("Invalid User Management Action.");
                                                    break;
                                            }
                                            break;
                                    }
                                } else if (type.equals("Foodie")) {
                                   
                                    System.out.println("WELCOME TO FOODIE DASHBOARD");
                                    
                                }

                                break;
                            }
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String name = sc.next();
                    System.out.print("Enter user email: ");
                    String email = sc.next();

                    while (true) {
                        String qry1 = "SELECT * FROM tbl_users WHERE u_email = ?";
                        java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry1, email);

                        if (result.isEmpty()) {
                            break;
                        } else {
                            System.out.print("Email already exists, Enter another Email: ");
                            email = sc.next();
                        }
                    }

                    System.out.print("Enter user Type (1 - Admin / 2 - Foodie): ");
                    int type = sc.nextInt();
                    while (type > 2 || type < 1) {
                        System.out.print("Invalid, choose between 1 & 2 only: ");
                        type = sc.nextInt();
                    }

                    String tp = (type == 1) ? "Admin" : "Foodie";

                    System.out.print("Enter Password: ");
                    String pass = sc.next();

                    String hashedPassword = con.hashPassword(pass);
                    
                    String regSQL = "INSERT INTO tbl_users(u_name, u_email, u_type, u_status, u_pass) VALUES (?, ?, ?, ?, ?)";
                    con.addRecord(regSQL, name, email, tp, "Pending",hashedPassword);
                    break;

                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("Do you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);

        } while (cont == 'Y' || cont == 'y');

        System.out.println("Thank you! Program ended.");
    }
}
