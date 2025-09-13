package vn.iotstar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import vn.iotstar.configs.JPAConfig;
import vn.iotstar.dao.VideoDao;
import vn.iotstar.entity.Video;

public class VideoDaoImpl implements VideoDao {

	@Override
	public List<Video> findAll() {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Video> query = em.createNamedQuery("Video.findAll", Video.class);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public Video findById(int id) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			return em.find(Video.class, id);
		} finally {
			em.close();
		}
	}

	@Override
	public List<Video> findByTitle(String title) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Video> query = em.createNamedQuery("Video.findByTitle", Video.class);
			query.setParameter("title", "%" + title + "%");
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public List<Video> findByCategoryId(int categoryId) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Video> query = em.createQuery("SELECT v FROM Video v WHERE v.category.cate_id = :categoryId",
					Video.class);
			query.setParameter("categoryId", categoryId);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public List<Video> findByUserId(int userId) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			TypedQuery<Video> query = em.createQuery("SELECT v FROM Video v WHERE v.user.id = :userId", Video.class);
			query.setParameter("userId", userId);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public void create(Video video) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(video);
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
	public void update(Video video) {
		EntityManager em = JPAConfig.getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(video);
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
			Video video = em.find(Video.class, id);
			if (video != null) {
				em.remove(video);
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
