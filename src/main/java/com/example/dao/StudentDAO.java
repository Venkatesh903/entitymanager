package com.example.dao;
import java.util.List;

import com.example.model.*;

public interface StudentDAO {
	void save(Student theStudent);
	Student findById(Integer id);

    List<Student> findAll();

    List<Student> findByLastName(String theLastName);


}
