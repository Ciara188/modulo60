package com.ebac.modulo35.model;
import com.ebac.modulo34.dto.Telefono;
import com.ebac.modulo35.dto.Telefonos;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.List;

public class TelefonoModel {
    private final EntityManager entityManager;
    public TelefonoModel (EntityManager entityManager) {this.entityManager=entityManager;}


    public void guardar (Telefonos telefonos){
        EntityTransaction transaction = entityManager.getTransaction();
        try{
            transaction.begin();
            entityManager.persist(telefonos);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public void actualizar (Telefonos telefonos){
        EntityTransaction transaction = entityManager.getTransaction();
        try{
            transaction.begin();
            entityManager.merge(telefonos);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public Telefonos obtenerPorId(int id){
        return entityManager.find(Telefonos.class, id);
    }

    public void eliminar (Telefonos telefonos){
        EntityTransaction transaction = entityManager.getTransaction();
        try{
            transaction.begin();
            entityManager.remove(telefonos);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }

    public List<Telefono> obtenerTelefonos(){
        CriteriaBuilder cb =entityManager.getCriteriaBuilder();
        CriteriaQuery<Telefono> cq = cb.createQuery(Telefono.class);
        Root<Telefono> rootEntry = cq.from(Telefono.class);
        CriteriaQuery<Telefono> select = cq.select(rootEntry);

        TypedQuery<Telefono> query = entityManager.createQuery(select);
        return query.getResultList();
    }
/*
    public List<Telefonos> obtenerTelefonos(){
        String sqlQuery = "SELECT * FROM telefonos";
        return entityManager.createNativeQuery(sqlQuery, Telefonos.class).getResultList();
    }
*/
}
