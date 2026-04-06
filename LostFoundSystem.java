import java.util.*;


public class LostFoundSystem {


    static class Student {
        String username;
        String password;
        String fullName;

        // Constructor: runs when we write "new Student(...)"
        Student(String username, String password, String fullName) {
            this.username = username;
            this.password = password;
            this.fullName = fullName;
        }
    }

    static class Item {
        int    id;           
        String type;         
        String name;
        String description;
        String category;
        String location;
        String date;
        String time;
        String reporterName;
        String status;       
        String claimantName; 

        Item(int id, String type, String name, String description,
             String category, String location, String date, String time,
             String reporterName) {

            this.id           = id;
            this.type         = type;
            this.name         = name;
            this.description  = description;
            this.category     = category;
            this.location     = location;
            this.date         = date;
            this.time         = time;
            this.reporterName = reporterName;
            this.claimantName = "";  

            
            if (type.equals("LOST")) {
                this.status = "PUBLISHED";
            } else {
                this.status = "ACTIVE";
            }
        }
    }

    static ArrayList<Student> students   = new ArrayList<>();
    static ArrayList<Item>    items      = new ArrayList<>();
    static Scanner            sc         = new Scanner(System.in);
    static int                nextItemId = 1; 

   
    public static void main(String[] args) {
        mainMenu();      
    }

    static void mainMenu() {
        while (true) {
            header("LOST AND FOUND INFORMATION SYSTEM");
            System.out.println("  [1] Log In as Admin");
            System.out.println("  [2] Log In as Student");
            System.out.println("  [3] Register as Student");
            System.out.println("  [4] Exit");
            line();
            System.out.print("  Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                adminLogin();
            } else if (choice.equals("2")) {
                studentLogin();
            } else if (choice.equals("3")) {
                registerStudent();
            } else if (choice.equals("4")) {
                System.out.println("\n  Goodbye!\n");
                break;
            } else {
                System.out.println("\n  [!] Invalid choice. Try again.");
            }
        }
    }
 
    static void adminLogin() {
        header("ADMIN LOGIN");
        System.out.print("  Username: ");
        String username = sc.nextLine().trim();
        System.out.print("  Password: ");
        String password = sc.nextLine().trim();

        if (username.equals("admin1") && password.equals("admin123")) {
            System.out.println("\n  [OK] Welcome, Admin!");
            adminMenu();
        } else {
            System.out.println("\n  [!] Wrong username or password.");
        }
    }

    static void studentLogin() {
        header("STUDENT LOGIN");
        System.out.print("  Username: ");
        String username = sc.nextLine().trim();
        System.out.print("  Password: ");
        String password = sc.nextLine().trim();

    
        Student loggedIn = null;
        for (Student s : students) {
            if (s.username.equalsIgnoreCase(username) && s.password.equals(password)) {
                loggedIn = s;
                break;
            }
        }

        if (loggedIn != null) {
            System.out.println("\n  [OK] Welcome, " + loggedIn.fullName + "!");
            studentMenu(loggedIn);
        } else {
            System.out.println("\n  [!] Account not found. Check your credentials.");
        }
    }

    static void registerStudent() {
        header("STUDENT REGISTRATION");
        System.out.println("  Type 0 at any field to cancel.\n");

        String fullName = "";
        while (fullName.isEmpty()) {
            System.out.print("  Full Name (0 to cancel): ");
            fullName = sc.nextLine().trim();
            if (fullName.equals("0")) { cancelled(); return; }
            if (fullName.isEmpty()) {
                System.out.println("  [!] Full name cannot be empty.");
            }
        }

        String username = "";
        boolean usernameFree = false;
        while (!usernameFree) {
            System.out.print("  Username (0 to cancel): ");
            username = sc.nextLine().trim();
            if (username.equals("0")) { cancelled(); return; }
            if (username.isEmpty()) {
                System.out.println("  [!] Username cannot be empty.");
                continue;
            }
       
            boolean taken = false;
            for (Student s : students) {
                if (s.username.equalsIgnoreCase(username)) {
                    taken = true;
                    break;
                }
            }
            if (taken) {
                System.out.println("  [!] That username is already taken. Try another one.");
            } else {
                usernameFree = true;
            }
        }

        String password = "";
        while (password.length() < 6) {
            System.out.print("  Password (min. 6 characters, 0 to cancel): ");
            password = sc.nextLine().trim();
            if (password.equals("0")) { cancelled(); return; }
            if (password.length() < 6) {
                System.out.println("  [!] Password must be at least 6 characters.");
            }
        }

        students.add(new Student(username, password, fullName));
        System.out.println("\n  [OK] Registration successful! You can now log in.");
    }

    static void adminMenu() {
        while (true) {
            header("ADMIN MENU");
            System.out.println("  [1] View All Records");
            System.out.println("  [2] Search Item");
            System.out.println("  [3] Claim Approval");
            System.out.println("  [4] Delete Record");
            System.out.println("  [0] Log Out");
            line();
            System.out.print("  Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                viewRecords();
            } else if (choice.equals("2")) {
                searchItem();
            } else if (choice.equals("3")) {
                claimApproval();
            } else if (choice.equals("4")) {
                deleteRecord();
            } else if (choice.equals("0")) {
                System.out.println("\n  [OK] Logged out.");
                return;
            } else {
                System.out.println("\n  [!] Invalid choice.");
            }
        }
    }

    static void viewRecords() {
        while (true) {
            header("VIEW RECORDS");
            System.out.println("  [1] All Items");
            System.out.println("  [2] Pending Claims Only");
            System.out.println("  [0] Back");
            line();
            System.out.print("  Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                header("ALL ITEMS");
                if (items.isEmpty()) {
                    System.out.println("  No records found.");
                } else {
                    for (Item item : items) {
                        printItem(item);
                    }
                }
                pause();

            } else if (choice.equals("2")) {
                header("PENDING CLAIMS");
                boolean found = false;
                for (Item item : items) {
                    if (item.status.equals("REQUESTED")) {
                        printItem(item);
                        found = true;
                    }
                }
                if (!found) {
                    System.out.println("  No pending claims at the moment.");
                }
                pause();

            } else if (choice.equals("0")) {
                return;
            } else {
                System.out.println("\n  [!] Invalid choice.");
            }
        }
    }

    static void claimApproval() {
        header("CLAIM APPROVAL");

   
        boolean hasPending = false;
        for (Item item : items) {
            if (item.status.equals("REQUESTED")) {
                printItem(item);
                hasPending = true;
            }
        }

        if (!hasPending) {
            System.out.println("  No pending claims to process.");
            pause();
            return;
        }

        line();
        boolean done = false;
        while (!done) {
            System.out.print("  Enter Item ID to approve (0 to cancel): ");
            String input = sc.nextLine().trim();
            if (input.equals("0")) { cancelled(); return; }

            if (input.isEmpty()) {
                System.out.println("  [!] Please enter an Item ID.");
                continue;
            }

            Item target = findItem(input);

            if (target == null) {
                System.out.println("  [!] Item ID not found. Try again.");
            } else if (!target.type.equals("FOUND")) {
                System.out.println("  [!] Only FOUND items can be approved.");
            } else if (!target.status.equals("REQUESTED")) {
                System.out.println("  [!] Item status is \"" + target.status + "\", not REQUESTED.");
            } else {
                // Valid item found — ask for confirmation
                System.out.println("\n  Item     : " + target.name);
                System.out.println("  Claimant : " + target.claimantName);
                System.out.print("  Approve this claim? (Y/N): ");
                String confirm = sc.nextLine().trim();

                if (confirm.equalsIgnoreCase("Y")) {
                    target.status = "CLAIMED";
                    System.out.println("\n  [OK] Item marked as CLAIMED successfully.");
                } else {
                    System.out.println("\n  [--] Approval cancelled.");
                }
                done = true;
            }
        }
    }

    static void deleteRecord() {
        header("DELETE RECORD");

       
        boolean hasClaimed = false;
        for (Item item : items) {
            if (item.status.equals("CLAIMED")) {
                printItem(item);
                hasClaimed = true;
            }
        }

        if (!hasClaimed) {
            System.out.println("  No claimed records available for deletion.");
            pause();
            return;
        }

        line();
        boolean done = false;
        while (!done) {
            System.out.print("  Enter Item ID to delete (0 to cancel): ");
            String input = sc.nextLine().trim();
            if (input.equals("0")) { cancelled(); return; }

            if (input.isEmpty()) {
                System.out.println("  [!] Please enter an Item ID.");
                continue;
            }

            Item target = findItem(input);

            if (target == null) {
                System.out.println("  [!] Item ID not found. Try again.");
            } else if (!target.status.equals("CLAIMED")) {
                System.out.println("  [!] Only CLAIMED items can be deleted.");
            } else {
                // Valid — ask for confirmation before deleting
                System.out.println("\n  Item : " + target.name + "  (ID: ITEM-" + target.id + ")");
                System.out.print("  Confirm deletion? (Y/N): ");
                String confirm = sc.nextLine().trim();

                if (confirm.equalsIgnoreCase("Y")) {
                    items.remove(target); // removes from the list permanently
                    System.out.println("\n  [OK] Record deleted.");
                } else {
                    System.out.println("\n  [--] Deletion cancelled.");
                }
                done = true;
            }
        }
    }

    static void studentMenu(Student student) {
        while (true) {
            header("STUDENT MENU  |  " + student.fullName);
            System.out.println("  [1] Report Lost Item");
            System.out.println("  [2] Report Found Item");
            System.out.println("  [3] Search Item");
            System.out.println("  [4] Claim Item");
            System.out.println("  [0] Log Out");
            line();
            System.out.print("  Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                reportItem("LOST");
            } else if (choice.equals("2")) {
                reportItem("FOUND");
            } else if (choice.equals("3")) {
                searchItem();
            } else if (choice.equals("4")) {
                claimItem();
            } else if (choice.equals("0")) {
                System.out.println("\n  [OK] Logged out.");
                return;
            } else {
                System.out.println("\n  [!] Invalid choice.");
            }
        }
    }

    static void reportItem(String type) {
        if (type.equals("LOST")) {
            header("REPORT LOST ITEM");
        } else {
            header("REPORT FOUND ITEM");
        }
        System.out.println("  Type 0 at any field to cancel.\n");

      
        String name = "";
        while (name.isEmpty()) {
            System.out.print("  Item Name: ");
            name = sc.nextLine().trim();
            if (name.equals("0")) { cancelled(); return; }
            if (name.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

        String description = "";
        while (description.isEmpty()) {
            System.out.print("  Description: ");
            description = sc.nextLine().trim();
            if (description.equals("0")) { cancelled(); return; }
            if (description.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

        String category = "";
        while (category.isEmpty()) {
            System.out.print("  Category (Electronics / Accessories / Documents / Others)\n");
            System.out.print("  Your input: ");
            category = sc.nextLine().trim();
            if (category.equals("0")) { cancelled(); return; }
            if (category.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

        String location = "";
        while (location.isEmpty()) {
            if (type.equals("LOST")) {
                System.out.print("  Last Seen Location: ");
            } else {
                System.out.print("  Found Location: ");
            }
            location = sc.nextLine().trim();
            if (location.equals("0")) { cancelled(); return; }
            if (location.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

        String date = "";
        while (date.isEmpty()) {
            System.out.print("  Date (MM/DD/YYYY): ");
            date = sc.nextLine().trim();
            if (date.equals("0")) { cancelled(); return; }
            if (date.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

        String time = "";
        while (time.isEmpty()) {
            System.out.print("  Time (HH:MM): ");
            time = sc.nextLine().trim();
            if (time.equals("0")) { cancelled(); return; }
            if (time.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }

      
        String reporterName = "";
        while (reporterName.isEmpty()) {
            System.out.print("  Your Name: ");
            reporterName = sc.nextLine().trim();
            if (reporterName.equals("0")) { cancelled(); return; }
            if (reporterName.isEmpty()) { System.out.println("  [!] Cannot be empty."); }
        }
       
        Item newItem = new Item(nextItemId++, type, name, description, category,
                                location, date, time, reporterName);
        items.add(newItem);

        System.out.println("\n  [OK] Item reported successfully!");
        System.out.println("       Item ID : ITEM-" + newItem.id);
        System.out.println("       Status  : " + newItem.status);
    }

 
    static void searchItem() {
        header("SEARCH ITEM");
        System.out.print("  Enter keyword (0 to cancel): ");
        String keyword = sc.nextLine().trim();

        if (keyword.equals("0") || keyword.isEmpty()) {
            System.out.println("  [--] Search cancelled.");
            return;
        }

        String kw = keyword.toLowerCase();
        boolean found = false;

        for (Item item : items) {
            boolean matches = item.name.toLowerCase().contains(kw)
                           || item.category.toLowerCase().contains(kw)
                           || item.description.toLowerCase().contains(kw)
                           || item.location.toLowerCase().contains(kw);

            if (matches) {
                printItem(item);
                found = true;
            }
        }

        if (!found) {
            System.out.println("  No items matched \"" + keyword + "\".");
        }
        pause();
    }

    static void claimItem() {
        header("CLAIM ITEM");
        System.out.println("  Type 0 to cancel.\n");

        boolean hasAvailable = false;
        System.out.println("  Available Found Items:");
        for (Item item : items) {
            if (item.type.equals("FOUND") && item.status.equals("ACTIVE")) {
                printItem(item);
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("  No found items available for claiming right now.");
            pause();
            return;
        }

        line();

        String claimantName = "";
        while (claimantName.isEmpty()) {
            System.out.print("  Your Name (0 to cancel): ");
            claimantName = sc.nextLine().trim();
            if (claimantName.equals("0")) { cancelled(); return; }
            if (claimantName.isEmpty()) { System.out.println("  [!] Name cannot be empty."); }
        }

        boolean done = false;
        while (!done) {
            System.out.print("  Enter Item ID to claim (0 to cancel): ");
            String input = sc.nextLine().trim();
            if (input.equals("0")) { cancelled(); return; }

            if (input.isEmpty()) {
                System.out.println("  [!] Please enter an Item ID.");
                continue;
            }

            Item target = findItem(input);

            if (target == null) {
                System.out.println("  [!] Item ID not found.");
            } else if (!target.type.equals("FOUND")) {
                System.out.println("  [!] Only FOUND items can be claimed.");
            } else if (!target.status.equals("ACTIVE")) {
                System.out.println("  [!] This item is not available (Status: " + target.status + ").");
            } else {
               
                target.status       = "REQUESTED";
                target.claimantName = claimantName;
                System.out.println("\n  [OK] Claim request sent for \"" + target.name + "\".");
                System.out.println("       Please wait for admin approval.");
                done = true;
            }
        }
    }
  
    static Item findItem(String input) {
        String cleaned = input.toUpperCase().replace("ITEM-", "").trim();
        for (Item item : items) {
            if (String.valueOf(item.id).equals(cleaned)) {
                return item;
            }
        }
        return null;
    }

    // Print item details.
    static void printItem(Item item) {
        line();
        System.out.println("  ID        : ITEM-" + item.id);
        System.out.println("  Type      : " + item.type);
        System.out.println("  Name      : " + item.name);
        System.out.println("  Category  : " + item.category);
        System.out.println("  Desc      : " + item.description);
        System.out.println("  Location  : " + item.location);
        System.out.println("  Date/Time : " + item.date + "  " + item.time);
        System.out.println("  Reporter  : " + item.reporterName);
        System.out.println("  Status    : " + item.status);
        if (!item.claimantName.isEmpty()) {
            System.out.println("  Claimant  : " + item.claimantName);
        }
    }

    // Print a section header with title
    static void header(String title) {
        System.out.println("\n==========================================");
        System.out.println("  " + title);
        System.out.println("==========================================");
    }

    // Print a divider line
    static void line() {
        System.out.println("  ------------------------------------------");
    }

    static void pause() {
        System.out.print("\n  Press Enter to continue...");
        sc.nextLine();
    }

    static void cancelled() {
        System.out.println("\n  [--] Cancelled. Returning to menu.");
    }
}