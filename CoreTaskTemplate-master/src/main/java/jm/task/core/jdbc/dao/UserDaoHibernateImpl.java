package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import jm.task.core.jdbc.util.Util;
import java.util.List;

public class UserDaoHibernateImpl implements UserDao
{
    public UserDaoHibernateImpl() {}

    @Override
    public void createUsersTable()
    {
        String hql = """ 
                CREATE TABLE IF NOT EXISTS "User" (
                id BIGSERIAL PRIMARY KEY,
                name VARCHAR(50) NOT NULL,
                lastName VARCHAR(50) NOT NULL,
                age SMALLINT NOT NULL
                )
                """;
        Session session = Util.getSessionFactory().openSession();
        Transaction transaction = null;
        try
        {
            transaction = session.beginTransaction();
            session.createSQLQuery(hql).executeUpdate();
            transaction.commit();
        }
        catch (Exception e)
        {
            System.out.println("Ошибка создания таблицы: " + e.getMessage());
        }
        finally
        {
            session.close();
        }
    }

    @Override
    public void dropUsersTable()
    {
        String hql = "DROP TABLE IF EXISTS \"User\"";
        Session session = Util.getSessionFactory().openSession();
        Transaction transaction = null;
        try
        {
            transaction = session.beginTransaction();
            session.createSQLQuery(hql).executeUpdate();
            transaction.commit();
        }
        catch (Exception e)
        {
            System.out.println("Ошибка удаления таблицы: " + e.getMessage());
        }
        finally
        {
            session.close();
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age)
    {
        Session session = Util.getSessionFactory().openSession();
        Transaction transaction = null;
        try
        {
            transaction = session.beginTransaction();
            session.save(new User(name, lastName, age));
            transaction.commit();
            System.out.println("User с именем - " + name + " добавлен в базу данных");
        }
        catch (Exception e)
        {
            System.out.println("Ошибка сохранения пользователя: " + e.getMessage());
        }
        finally
        {
            session.close();
        }
    }

    @Override
    public void removeUserById(long id)
    {
        Session session = Util.getSessionFactory().openSession();
        Transaction transaction = null;
        try
        {
            transaction = session.beginTransaction();
            User user = (User) session.get(User.class, id);
            if(user != null) session.delete(user);
            transaction.commit();
        }
        catch (Exception e)
        {
            System.out.println("Ошибка удаления пользователя: " + e.getMessage());
        }
        finally
        {
            session.close();
        }
    }

    @Override
    public List<User> getAllUsers()
    {
        Session session = Util.getSessionFactory().openSession();
        try
        {
            return session.createQuery("FROM User").list();
        }
        catch (Exception e)
        {
            System.out.println("Ошибка получения пользователей: " + e.getMessage());
            return List.of();
        }
        finally
        {
            session.close();
        }
    }

    @Override
    public void cleanUsersTable()
    {
        Session session = Util.getSessionFactory().openSession();
        Transaction transaction = null;
        try
        {
            transaction = session.beginTransaction();
            session.createQuery("DELETE FROM User").executeUpdate();
            transaction.commit();
        }
        catch (Exception e)
        {
            System.out.printf("Ошибка отчистки таблицы: " + e.getMessage());
        }
        finally
        {
            session.close();
        }
    }
}
