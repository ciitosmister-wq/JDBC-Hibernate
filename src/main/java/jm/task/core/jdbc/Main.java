package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDaoJDBCImpl;

public class Main {
    public static void main(String[] args) {
        // реализуйте алгоритм здесь
        UserDaoJDBCImpl userDao = new UserDaoJDBCImpl();
        userDao.createUsersTable();
        userDao.saveUser("Joe","Viks", (byte)45);

        userDao.saveUser("Bob","Charger", (byte)11);
        userDao.getAllUsers();
        //userDao.cleanUsersTable();
        userDao.removeUserById(1);
        userDao.getAllUsers();
    }
}
