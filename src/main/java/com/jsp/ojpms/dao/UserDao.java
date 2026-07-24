package com.jsp.ojpms.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

import com.jsp.ojpms.entity.User;
import com.jsp.ojpms.util.JPAUtil;

public class UserDao {

	public static void save(User user) {
		EntityManager em = JPAUtil.getEm();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		em.persist(user);
		et.commit();
		
	}
}
