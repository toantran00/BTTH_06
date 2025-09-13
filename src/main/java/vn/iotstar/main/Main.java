package vn.iotstar.main;

import jakarta.persistence.EntityManager;
import vn.iotstar.configs.JPAConfig;

public class Main {
	public static void main(String[] args)
	{
		EntityManager em = JPAConfig.getEntityManager();
		 if (em != null) {
	            System.out.println("Kết nối thành công! Tables đã được tạo.");
	            em.close();
	        } else {
	            System.out.println("Kết nối thất bại!");
	        }
	}
}
