package com.example.dao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.example.model.*;

@Repository
public class StudentDAOImpl implements StudentDAO{
	private EntityManager entityManager;
	
	@Autowired
	public StudentDAOImpl(EntityManager entityManager) {
		this.entityManager = entityManager;
	}
	// implement save method
    @Override
    @Transactional
    public void save(Student theStudent) {
        entityManager.persist(theStudent);
    }
    @Override
    public Student findById(Integer id) {
    	return entityManager.find(Student.class, id);
 	
    }
    @Override
    public List<Student> findAll(){
    	TypedQuery<Student> theQuery = entityManager.createQuery("FROM Student", Student.class);
        // return query results
        return theQuery.getResultList();
    }
    @Override
    public List<Student> findByLastName(String theLastName){
    	TypedQuery<Student> query  = entityManager.createQuery("FROM Student WHERE lastName=:theData", Student.class);
    	query.setParameter("theData", theLastName);
    	return query.getResultList();
    }
	

}
