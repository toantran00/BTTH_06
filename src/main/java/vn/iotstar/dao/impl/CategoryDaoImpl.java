package vn.iotstar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.dao.CategoryDao;
import vn.iotstar.entity.Category;

public class CategoryDaoImpl implements CategoryDao {

	@Override
	public List<Category> findAll() {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			TypedQuery<Category> query = enma.createNamedQuery("Category.findAll", Category.class);
			return query.getResultList();
		} finally {
			enma.close();
		}
	}

	@Override
	public void create(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			enma.getTransaction().begin();
			enma.persist(category);
			enma.getTransaction().commit();
		} catch (Exception e) {
			if (enma.getTransaction().isActive()) {
				enma.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			enma.close();
		}
	}

	@Override
	public void update(Category category) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			enma.getTransaction().begin();
			enma.merge(category);
			enma.getTransaction().commit();
		} catch (Exception e) {
			if (enma.getTransaction().isActive()) {
				enma.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			enma.close();
		}
	}

	@Override
	public void delete(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			enma.getTransaction().begin();
			Category category = enma.find(Category.class, id);
			if (category != null) {
				enma.remove(category);
			}
			enma.getTransaction().commit();
		} catch (Exception e) {
			if (enma.getTransaction().isActive()) {
				enma.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			enma.close();
		}
	}

	@Override
	public Category findById(int id) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			return enma.find(Category.class, id);
		} finally {
			enma.close();
		}
	}

	@Override
	public List<Category> findByUserId(int userId) {
		EntityManager enma = JPAConfig.getEntityManager();
		try {
			TypedQuery<Category> query = enma.createQuery("SELECT c FROM Category c WHERE c.user.id = :userId",
					Category.class);
			query.setParameter("userId", userId);
			return query.getResultList();
		} finally {
			enma.close();
		}
	}

}
