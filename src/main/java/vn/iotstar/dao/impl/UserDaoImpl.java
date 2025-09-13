package vn.iotstar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.dao.UserDao;
import vn.iotstar.entity.Users;

public class UserDaoImpl implements UserDao {

	@Override
	public Users findByUsernameAndPassword(String username, String password) {
		try (EntityManager em = JPAConfig.getEntityManager()) {
			TypedQuery<Users> query = em.createQuery(
					"SELECT u FROM Users u WHERE u.username = :username AND u.password = :password", Users.class);
			query.setParameter("username", username);
			query.setParameter("password", password);
			return query.getResultList().stream().findFirst().orElse(null);
		}
	}

	@Override
	public Users findById(int id) {
		try (EntityManager em = JPAConfig.getEntityManager()) {
			return em.find(Users.class, id);
		}
	}

	@Override
	public Users findByUsername(String username) {
		try (EntityManager em = JPAConfig.getEntityManager()) {
			TypedQuery<Users> query = em.createQuery("SELECT u FROM Users u WHERE u.username = :username", Users.class);
			query.setParameter("username", username);
			return query.getResultList().stream().findFirst().orElse(null);
		}
	}

	@Override
	public Users findByEmail(String email) {
		try (EntityManager em = JPAConfig.getEntityManager()) {
			TypedQuery<Users> query = em.createQuery("SELECT u FROM Users u WHERE u.email = :email", Users.class);
			query.setParameter("email", email);
			return query.getResultList().stream().findFirst().orElse(null);
		}
	}

	@Override
	public List<Users> findAll() {
		try (EntityManager em = JPAConfig.getEntityManager()) {
			TypedQuery<Users> query = em.createQuery("SELECT u FROM Users u", Users.class);
			return query.getResultList();
		}
	}

	@Override
	public void insert(Users user) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	@Override
	public void update(Users user) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}

	@Override
	public void delete(int id) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			Users user = em.find(Users.class, id);
			if (user != null) {
				em.remove(user);
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
		}
	}
}