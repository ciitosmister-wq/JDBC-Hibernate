package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class UserDaoJDBCImpl implements UserDao {

    public UserDaoJDBCImpl() {

    }

    public void createUsersTable() {
        try(PreparedStatement pStatement = Util.getConnection().prepareStatement(
                        "CREATE TABLE Users(" +
                                "ID BIGSERIAL PRIMARY KEY NOT NULL," +
                                "Name VARCHAR(32) NOT NULL," +
                                "Lastname VARCHAR(32) NOT NULL," +
                                "age INTEGER NOT NULL);"
        );
                ){
                boolean result = pStatement.execute();
                System.out.println("создание таблицы users ...");

        }catch(SQLException e) {
            if(e.getMessage().contains("already exists")){
                System.out.println("таблица уже существует");
            }else System.out.println("ошибка в базе данных!"+e.getMessage());

        }

    }

    public void dropUsersTable() {
        try(
                Statement Statement = Util.getConnection().createStatement();
                ){
            String qwery = "DROP TABLE IF EXISTS Users;";
            Statement.executeUpdate(qwery);
            System.out.println("статус удаления: OK");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        try(
            PreparedStatement pStatement = Util.getConnection()
                    .prepareStatement(

                            "INSERT INTO Users (Name, Lastname, age) " +
                            "VALUES (?, ?, ?);");
            )
        {
            //pStatement.setInt(1, (int)((100* Math.random())+(100* Math.random())));
            pStatement.setString(1, name);
            pStatement.setString(2, lastName);
            pStatement.setByte(3, age);
            pStatement.execute();
            System.out.println("User с именем – "+name+" добавлен в базу данных" );
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void removeUserById(long id) {
        try (
            PreparedStatement pStatement = Util.getConnection()
                    .prepareStatement("DELETE FROM Users WHERE ID = ?;");
            ){
            pStatement.setLong(1, id);
            int count = pStatement.executeUpdate();
            System.out.println("удалено строк - "+count);

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public List<User> getAllUsers() {
        List<User> usersList = new ArrayList<>();

        try (
                PreparedStatement pStatement =Util.getConnection()
                        .prepareStatement("SELECT * FROM Users;");
                ResultSet rs = pStatement.executeQuery();
        ){
            while (rs.next()) {
                usersList.add(new User(rs.getLong("id"),rs.getString("Name"), rs.getString("Lastname"), rs.getByte("age")));
            }

            usersList.forEach(System.out::println);
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
       return usersList;

    }

    public void cleanUsersTable() {
        try (
             PreparedStatement pStatement = Util.getConnection().prepareStatement("DELETE  FROM Users;");
        ){
            System.out.println(pStatement.executeUpdate()+"- количество удалённых строк");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
