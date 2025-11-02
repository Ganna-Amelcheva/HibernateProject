package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UserDao {
    public UserDao() {
    }

    public void save(User user){
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()){
           transaction = session.beginTransaction();
            session.save(user);
           transaction.commit();
        }catch (Exception e){
            if(transaction !=null && transaction.isActive()){
                transaction.rollback();
            }
        }
    }

    public List<User> getUsers(){
        try(Session session = Util.getSessionFactory().openSession()){
            return session.createQuery("from User", User.class).list();
        }catch(Exception e){
            return null;
        }
    }
}
