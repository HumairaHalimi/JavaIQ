package sep28;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
        public static void main(String[] args) {
            List<User> users = Arrays.asList(
                    new User("Alice", 30),
                    new User("Bob", 25),
                    new User("Charlie", 35)
            );

          //  users.sort(Comparator.comparing(User::getAge));
            users.sort(Comparator.comparing(User::getName));

            for (User user : users) {
                System.out.println(user.getName() + " - " + user.getAge());
            }
        }
    }

    class User {
        private String name;
        private int age;

        public User(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }
    }


