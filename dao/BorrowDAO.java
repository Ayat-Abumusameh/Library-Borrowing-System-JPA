package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Borrow;

public class BorrowDAO{
    
    public List<Borrow> findAll(){
        EntityManager em = null;
        try{
            em = JPAUtil.getEntityManager();
            return em.createQuery("select b from Borrow b",Borrow.class).getResultList();
        }finally{
            em.close();
        }
    }
    
    public boolean insertOne(Borrow b){
        EntityManager em = null;
        try{
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.persist(b);
            em.getTransaction().commit();
            return true;
        }catch(Exception e){
            return false;
        }finally{
            em.close(); // managed state => detached state
        }
    }
    
    public boolean updateOne(Borrow b){ // detached
        EntityManager em = null;
        try{
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            em.merge(b); // detached state => manage state
            em.getTransaction().commit();
            return true;
        }catch(Exception e){
            return false;
        }finally{
            em.close(); // managed state => detached state
        }
    }
    
    public boolean deleteOne(Borrow b){
        EntityManager em = null;
        try{
            em = JPAUtil.getEntityManager();
            em.getTransaction().begin();
            Borrow managedBorrow = em.merge(b);
            em.remove(managedBorrow);
            em.getTransaction().commit();
            return true;
        }catch(Exception e){
            return false;
        }finally{
            em.close();
        }
    }
    
    /////////////////////
    public List<Borrow> findCurrentlyBorrowed(){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            return em.createQuery("select b from Borrow b where b.status = false", Borrow.class).getResultList();
        }finally{
            em.close();
        }
    }
    
    public List<Borrow> searchByIds(int bookId, int studentId){
        EntityManager em = JPAUtil.getEntityManager();
        try{
            return em.createQuery("select b from Borrow b where b.book.bookId = :bid and b.student.studentId = :sid", Borrow.class)
                    .setParameter("bid", bookId)
                    .setParameter("sid", studentId)
                    .getResultList();
        }finally{
            em.close();
        }
    }
    
}