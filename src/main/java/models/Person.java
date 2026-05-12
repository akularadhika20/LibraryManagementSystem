package models;

public abstract class Person {

    protected int id;
    protected String name;
    protected String username;
    protected String password;

    public Person(int id, String name,
                  String username, String password) {

        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
    }

    public abstract void displayMenu();

    // ADD THIS
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }
}