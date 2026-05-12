package services;

import models.Admin;
import models.Person;
import models.User;

import java.util.ArrayList;
import java.util.List;

public class AuthService {

    private List<Person> users = new ArrayList<>();

    public AuthService() {

        users.add(new Admin(
                1,
                "Admin",
                "admin",
                "admin123"
        ));

        users.add(new User(
                2,
                "John",
                "john",
                "1234"
        ));
    }

    public Person login(
            String username,
            String password
    ) {

        for (Person person : users) {

            if (person.getUsername()
                    .equals(username)
                    &&
                    person.getPassword()
                            .equals(password)) {

                return person;
            }
        }

        return null;
    }
}
