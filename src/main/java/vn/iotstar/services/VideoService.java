package vn.iotstar.services;

import java.util.List;

import vn.iotstar.entity.Video;

public interface VideoService {
	List<Video> findAll();

	Video findById(int id);

	List<Video> findByTitle(String title);

	List<Video> findByCategoryId(int categoryId);

	List<Video> findByUserId(int userId);

	void create(Video video);

	void update(Video video);

	void delete(int id);
}
