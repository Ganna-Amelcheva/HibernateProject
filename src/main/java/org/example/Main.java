package org.example;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String path = "fileUser.txt";
        List<User> allUsers = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
            String data;
            while ((data = bufferedReader.readLine()) != null) {
                String[] loginAndPassword = data.split(":");
                allUsers.add(new User(loginAndPassword[0], loginAndPassword[1]));

            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        UserDao userDao = new UserDao();
        for (User u : allUsers) {
            userDao.save(u);
        }
    }
}