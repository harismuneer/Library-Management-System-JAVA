
package LMS;

// Including Header Files.
import java.io.*;
import java.sql.*;
import java.util.*;

public class Main 
{
    // Clearing Required Area of Screen
    public static void clrscr()
    {
        for (int i = 0; i < 20; i++)
            System.out.println();
    }

    // Display a welcome page before entering the main system menu
    public static void showWelcomePage()
    {
        clrscr();
        System.out.println("========================================================");
        System.out.println("\t       WELCOME TO THE LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================================");
        System.out.println();
        System.out.println("\t    FAST Library brings knowledge, access, and service");
        System.out.println("\t    to students, staff, and readers in one place.");
        System.out.println();
        System.out.println("\t      Manage books, borrowers, loans, and requests");
        System.out.println("\t                 with ease and efficiency.");
        System.out.println();
        System.out.println("========================================================");
        System.out.println("\t    Press Enter to continue to the main menu...");
        System.out.println("========================================================");
    }

    // Asking for Input as Choice
    public static int takeInput(int min, int max)
    {    
        String choice;
        Scanner input = new Scanner(System.in);        
        
        while(true)
        {
            System.out.println("\nEnter Choice: ");

            choice = input.next();

            if((!choice.matches(".*[a-zA-Z]+.*")) && (Integer.parseInt(choice) > min && Integer.parseInt(choice) < max))
            {
                return Integer.parseInt(choice);
            }
            
            else
                System.out.println("\nInvalid Input.");
        }
          
    }

    // Functionalities of all Persons
    public static void allFunctionalities(Person person, int choice) throws IOException
    {
        Library lib = Library.getInstance();
        
        Scanner scanner = new Scanner(System.in);
        int input;

        switch (choice)
        {
            case 1 -> lib.searchForBooks();
            case 2 -> {
                ArrayList<Book> booksForHold = lib.searchForBooks();
                
                if (booksForHold != null)
                {
                    input = takeInput(-1, booksForHold.size());
                    Book b = booksForHold.get(input);
                    
                    if("Clerk".equals(person.getClass().getSimpleName()) || "Librarian".equals(person.getClass().getSimpleName()))
                    {                
                        Borrower bor = lib.findBorrower();

                        if (bor != null)
                            b.makeHoldRequest(bor);
                    }
                    else                
                        b.makeHoldRequest((Borrower)person);
                }
            }
            case 3 -> {
                if("Clerk".equals(person.getClass().getSimpleName()) || "Librarian".equals(person.getClass().getSimpleName()))
                {
                    Borrower bor = lib.findBorrower();
                    
                    if(bor!=null)
                        bor.printInfo();
                }
                else
                    person.printInfo();
            }
            case 4 -> {
                if("Clerk".equals(person.getClass().getSimpleName()) || "Librarian".equals(person.getClass().getSimpleName()))
                {
                    Borrower bor = lib.findBorrower();
                    
                    if(bor!=null)
                    {
                        double totalFine = lib.computeFine2(bor);
                        System.out.println("\nYour Total Fine is : Rs " + totalFine );                     
                    }
                }
                else
                {
                    double totalFine = lib.computeFine2((Borrower)person);
                    System.out.println("\nYour Total Fine is : Rs " + totalFine );                 
                }
            }
            case 5 -> {
                ArrayList<Book> booksForQueue = lib.searchForBooks();
                
                if (booksForQueue != null)
                {
                    input = takeInput(-1, booksForQueue.size());
                    booksForQueue.get(input).printHoldRequests();
                }
            }
            case 6 -> {
                ArrayList<Book> booksForIssue = lib.searchForBooks();

                if (booksForIssue != null)
                {
                    input = takeInput(-1, booksForIssue.size());
                    Book bookToIssue = booksForIssue.get(input);
                    
                    Borrower bor = lib.findBorrower();

                    if(bor!=null)
                    {
                        bookToIssue.issueBook(bor, (Staff)person);            
                    }
                }
            }
            case 7 -> {
                Borrower borrowerToReturn = lib.findBorrower();

                if(borrowerToReturn!=null)
                {
                    borrowerToReturn.printBorrowedBooks();
                    ArrayList<Loan> loans = borrowerToReturn.getBorrowedBooks();
                    
                    if (!loans.isEmpty())
                    {
                        input = takeInput(-1, loans.size());
                        Loan loan = loans.get(input);
                        
                        loan.getBook().returnBook(borrowerToReturn, loan, (Staff)person);            
                    }
                    else
                        System.out.println("\nThis borrower " + borrowerToReturn.getName() + " has no book to return.");
                }
            }
            case 8 -> {
                Borrower borrowerToRenew = lib.findBorrower();

                if(borrowerToRenew!=null)
                {
                    borrowerToRenew.printBorrowedBooks();
                    ArrayList<Loan> loans = borrowerToRenew.getBorrowedBooks();
                    
                    if (!loans.isEmpty())
                    {
                        input = takeInput(-1, loans.size());
                        loans.get(input).renewIssuedBook(new java.util.Date()); 
                    }
                    else
                        System.out.println("\nThis borrower " + borrowerToRenew.getName() + " has no issued book which can be renewed.");                    
                }
            }
            case 9 -> lib.createPerson('b');
            case 10 -> {
                Borrower borrowerToUpdate = lib.findBorrower();
                
                if(borrowerToUpdate != null)
                    borrowerToUpdate.updateBorrowerInfo();
            }
            case 11 -> {
                BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("\nEnter Title:");
                String title = reader.readLine();

                System.out.println("\nEnter Subject:");
                String subject = reader.readLine();

                System.out.println("\nEnter Author:");
                String author = reader.readLine();
                
                lib.createBook(title, subject, author);
            }
            case 12 -> {
                ArrayList<Book> booksForRemove = lib.searchForBooks();
                
                if (booksForRemove != null)
                {
                    input = takeInput(-1, booksForRemove.size());
                    lib.removeBookfromLibrary(booksForRemove.get(input));
                }
            }
            case 13 -> {
                ArrayList<Book> booksForChange = lib.searchForBooks();
                
                if (booksForChange!=null)
                {
                    input = takeInput(-1, booksForChange.size());
                    booksForChange.get(input).changeBookInfo();
                }
            }
            case 14 -> {
                Clerk clerk = lib.findClerk();

                if(clerk!=null)
                    clerk.printInfo();
            }
            default -> {
            }
        }
        
        // Functionality Performed.
        System.out.println("\nPress any key to continue..\n");
        scanner.next();
    }
    
    
    
    
   
    
    /*-------------------------------------MAIN---------------------------------------------------*/
    
    public static void main(String[] args)
    {
        Scanner admin = new Scanner(System.in);
        
        //-------------------INTERFACE---------------------------//
        
        Library lib = Library.getInstance();
        
        // Setting some by default information like name of library ,fine, deadline and limit of hold request
        lib.setFine(20);
        lib.setRequestExpiry(7);
        lib.setReturnDeadline(5);
        lib.setName("FAST Library");
        
        // Making connection with Database.
        Connection con = lib.makeConnection();
        
        if (con == null)    // Oops can't connnect !
        {
            System.out.println("\nError connecting to Database. Exiting.");
            return;
        }
        
        try {

        lib.populateLibrary(con);   // Populating Library with all Records

        showWelcomePage();
        admin.nextLine();
        
        boolean stop = false;
        while(!stop)
        {   
            clrscr();

            // FRONT END //
            System.out.println("--------------------------------------------------------");
            System.out.println("\tWelcome to Library Management System");
            System.out.println("--------------------------------------------------------");
            
            System.out.println("Following Functionalities are available: \n");
            System.out.println("1- Login");
            System.out.println("2- Exit");
            System.out.println("3- Admininstrative Functions"); // Administration has access only 
            
            System.out.println("-----------------------------------------\n");        
            
            int choice;

            choice = takeInput(0,4);

            switch (choice)
            {
                case 3 -> {
                    System.out.println("\nEnter Password: ");
                    String aPass = admin.next();
                    
                    if(aPass.equals("lib"))
                    {
                        while (true)    // Way to Admin Portal
                        {
                            clrscr();

                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Admin's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");

                            System.out.println("1- Add Clerk");
                            System.out.println("2- Add Librarian"); 
                            System.out.println("3- View Issued Books History");  
                            System.out.println("4- View All Books in Library"); 
                            System.out.println("5- Logout"); 

                            System.out.println("---------------------------------------------");

                            choice = takeInput(0,6);

                            if (choice == 5)
                                break;

                            switch (choice)
                            {
                                case 1 -> lib.createPerson('c');
                                case 2 -> lib.createPerson('l');
                                case 3 -> lib.viewHistory();
                                case 4 -> lib.viewAllBooks();
                                default -> { }
                            }
                            
                            System.out.println("\nPress any key to continue..\n");
                            admin.next();                        
                        }
                    }
                    else
                        System.out.println("\nSorry! Wrong Password.");
                }
                case 1 -> {
                    Person person = lib.login();

                    if (person == null)
                    {
                        // no user logged in
                    }
                    else if (person.getClass().getSimpleName().equals("Borrower"))
                    {                    
                        while (true)    // Way to Borrower's Portal
                        {
                            clrscr();
                                            
                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Borrower's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower"); 
                            System.out.println("5- Check Hold Requests Queue of a Book");                         
                            System.out.println("6- Logout");
                            System.out.println("--------------------------------------------------------");
                            
                            choice = takeInput(0,7);

                            if (choice == 6)
                                break;
                            
                            allFunctionalities(person, choice);
                        }
                    }
                    else if (person.getClass().getSimpleName().equals("Clerk"))
                    {
                        while(true) // Way to Clerk's Portal
                        {
                            clrscr();
                                            
                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Clerk's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");               
                            System.out.println("5- Check Hold Requests Queue of a Book");                        
                            System.out.println("6- Check out a Book");
                            System.out.println("7- Check in a Book");                        
                            System.out.println("8- Renew a Book");
                            System.out.println("9- Add a new Borrower");
                            System.out.println("10- Update a Borrower's Info");
                            System.out.println("11- Logout");
                            System.out.println("--------------------------------------------------------");                    
                            
                            choice = takeInput(0,12);

                            if (choice == 11)
                                break;
                                                
                            allFunctionalities(person, choice);                        
                        }                    
                    }
                    else if (person.getClass().getSimpleName().equals("Librarian"))
                    {
                        while(true) // Way to Librarian Portal
                        {
                            clrscr();
                                            
                            System.out.println("--------------------------------------------------------");
                            System.out.println("\tWelcome to Librarian's Portal");
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Following Functionalities are available: \n");
                            System.out.println("1- Search a Book");
                            System.out.println("2- Place a Book on hold");
                            System.out.println("3- Check Personal Info of Borrower");
                            System.out.println("4- Check Total Fine of Borrower");      
                            System.out.println("5- Check Hold Requests Queue of a Book");                        
                            System.out.println("6- Check out a Book");
                            System.out.println("7- Check in a Book");                        
                            System.out.println("8- Renew a Book");
                            System.out.println("9- Add a new Borrower");
                            System.out.println("10- Update a Borrower's Info");
                            System.out.println("11- Add new Book");
                            System.out.println("12- Remove a Book");
                            System.out.println("13- Change a Book's Info");
                            System.out.println("14- Check Personal Info of Clerk");                        
                            System.out.println("15- Logout");
                            System.out.println("--------------------------------------------------------");
                            
                            choice = takeInput(0,16);

                            if (choice == 15)
                                break;
                                                   
                            allFunctionalities(person, choice);                        
                        }                    
                    }
                }
                default -> stop = true;
            }

            System.out.println("\nPress any key to continue..\n");
            Scanner scanner = new Scanner(System.in);
            scanner.next();            
        }
        
        //Loading back all the records in database
        lib.fillItBack(con);
        }
        catch (SQLException | IOException e)
        {
            System.out.println("\nExiting...\n");
        }   // System Closed!
       
    }    // Main Closed
    
}   // Class closed.

