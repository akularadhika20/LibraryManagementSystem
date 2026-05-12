package models;

public class Admin extends Person {

    public Admin(int id, String name,
                 String username, String password) {

        super(id, name, username, password);
    }

    @Override
    public void displayMenu() {
        System.out.println("ADMIN MENU");
        System.out.println("1. View Books");
        System.out.println("2. Loan Book");
        System.out.println("3. View My Loans");
        System.out.println("4. Run Reports");
    }
}
