package vn.iotstar.controllers.admin;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Users;
import vn.iotstar.entity.Video;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.VideoService;
import vn.iotstar.services.impl.CategoryServiceImpl;
import vn.iotstar.services.impl.VideoServiceImpl;

@WebServlet("/admin/videos")
public class AdminVideoController extends HttpServlet {
	private VideoService videoService = new VideoServiceImpl();
	private CategoryService categoryService = new CategoryServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String action = req.getParameter("action");

		if (action == null) {
			action = "list";
		}

		switch (action) {
		case "new":
			showNewForm(req, resp);
			break;
		case "edit":
			showEditForm(req, resp);
			break;
		case "delete":
			deleteVideo(req, resp);
			break;
		case "search":
			searchVideos(req, resp);
			break;
		default:
			listVideos(req, resp);
			break;
		}
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String action = req.getParameter("action");

		if ("create".equals(action)) {
			createVideo(req, resp);
		} else if ("update".equals(action)) {
			updateVideo(req, resp);
		}
	}

	private void listVideos(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Video> videos = videoService.findAll();
		req.setAttribute("videos", videos);
		req.getRequestDispatcher("/views/admin/videos/list.jsp").forward(req, resp);
	}

	private void searchVideos(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String keyword = req.getParameter("keyword");
		List<Video> videos;

		if (keyword != null && !keyword.trim().isEmpty()) {
			videos = videoService.findByTitle(keyword);
		} else {
			videos = videoService.findAll();
		}

		req.setAttribute("videos", videos);
		req.setAttribute("keyword", keyword);
		req.getRequestDispatcher("/views/admin/videos/list.jsp").forward(req, resp);
	}

	private void showNewForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Category> categories = categoryService.findAll();
		req.setAttribute("categories", categories);
		req.getRequestDispatcher("/views/admin/videos/form.jsp").forward(req, resp);
	}

	private void showEditForm(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		Video video = videoService.findById(id);
		List<Category> categories = categoryService.findAll();

		if (video != null) {
			req.setAttribute("video", video);
			req.setAttribute("categories", categories);
			req.getRequestDispatcher("/views/admin/videos/form.jsp").forward(req, resp);
		} else {
			resp.sendRedirect(req.getContextPath() + "/admin/videos?error=not_found");
		}
	}

	private void createVideo(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		String title = req.getParameter("title");
		String description = req.getParameter("description");
		String url = req.getParameter("url");
		String thumbnail = req.getParameter("thumbnail");
		int categoryId = Integer.parseInt(req.getParameter("categoryId"));

		Video video = new Video();
		video.setTitle(title);
		video.setDescription(description);
		video.setUrl(url);
		video.setThumbnail(thumbnail);
		video.setViews(0);
		video.setCreatedAt(new Date());
		video.setUpdatedAt(new Date());

		Category category = categoryService.findById(categoryId);
		video.setCategory(category);

		Users user = (Users) req.getSession().getAttribute("user");
		if (user != null) {
			video.setUser(user);
		}

		videoService.create(video);
		resp.sendRedirect(req.getContextPath() + "/admin/videos?success=created");
	}

	private void updateVideo(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String title = req.getParameter("title");
		String description = req.getParameter("description");
		String url = req.getParameter("url");
		String thumbnail = req.getParameter("thumbnail");
		int categoryId = Integer.parseInt(req.getParameter("categoryId"));

		Video video = videoService.findById(id);
		if (video != null) {
			video.setTitle(title);
			video.setDescription(description);
			video.setUrl(url);
			video.setThumbnail(thumbnail);
			video.setUpdatedAt(new Date());

			Category category = categoryService.findById(categoryId);
			video.setCategory(category);

			videoService.update(video);
			resp.sendRedirect(req.getContextPath() + "/admin/videos?success=updated");
		} else {
			resp.sendRedirect(req.getContextPath() + "/admin/videos?error=not_found");
		}
	}

	private void deleteVideo(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		videoService.delete(id);
		resp.sendRedirect(req.getContextPath() + "/admin/videos?success=deleted");
	}
}