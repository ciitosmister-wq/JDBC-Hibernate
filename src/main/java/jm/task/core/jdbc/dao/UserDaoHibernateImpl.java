package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.*;
import javax.persistence.PersistenceException;
import java.util.ArrayList;
import java.util.List;

public class UserDaoHibernateImpl implements UserDao {
    SessionFactory sessionFactory = Util.getSessionFactory();
    public UserDaoHibernateImpl() {


    }


    @Override
    public void createUsersTable() {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Query query = session.createNativeQuery("CREATE TABLE IF NOT EXISTS Users(" +
                    "id BIGSERIAL PRIMARY KEY NOT NULL, " +
                    "name VARCHAR(255) NOT NULL, " +
                    "lastName VARCHAR(255) NOT NULL, " +
                    "age INTEGER NOT NULL);");
            query.executeUpdate();
            tx.commit();

            System.out.println("запрос на создание таблицы выполнен");
        }catch (PersistenceException e){

            System.out.println(e.getMessage());
            Throwable cause = e;
            while (cause.getCause() != null){
                cause = cause.getCause();
            }
            if (cause.getMessage().contains("already exists")) {
                System.out.println("Таблица уже существует!");
            }
        }

    }

    @Override
    public void dropUsersTable() {
        try (Session session = sessionFactory.openSession()) {
           Transaction tx = session.beginTransaction();

            Query query = session.createNativeQuery("DROP TABLE IF EXISTS Users");
            query.executeUpdate();
            tx.commit();
            System.out.println("status delete : OK");
        }catch (PersistenceException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            User user = new User();
            user.setName(name);
            user.setLastName(lastName);
            user.setAge(age);
            session.persist(user);
            tx.commit();
            System.out.println("status save : OK"+" юзер: " + user.toString()+ " успешно добавлен в базу данных");
        }catch (PersistenceException e){
            System.out.println(e.getCause().getCause().getMessage());
        }

    }

    @Override
    public void removeUserById(long id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            User removeUser = session.get(User.class, id);
            session.delete(removeUser);
            tx.commit();
            System.out.println("status delete : OK");
        } catch (PersistenceException e) {
            System.out.println(e.getCause().getCause().getMessage());
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Query query = session.createQuery("FROM User", User.class);
            users = query.list();
        }catch (PersistenceException e){
            System.out.println(e.getMessage());
        }
        return users;
    }

    @Override
    public void cleanUsersTable() {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Query query = session.createQuery("DELETE FROM User");
            int count = query.executeUpdate();
            tx.commit();
            System.out.println("status delete : OK"+" количество удалённых записей"+ count);
        }catch (PersistenceException e){
            System.out.println(e.getMessage());
        }

    }
}
