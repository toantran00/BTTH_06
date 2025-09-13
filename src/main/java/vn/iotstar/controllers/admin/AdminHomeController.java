package vn.iotstar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.Category;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.impl.CategoryServiceImpl;

@WebServlet("/admin/home")
public class AdminHomeController extends HttpServlet {
	 private CategoryService categoryService = new CategoryServiceImpl();
	    
	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
	            throws ServletException, IOException {
	        List<Category> categories = categoryService.findAll();
	        req.setAttribute("categories", categories);
	        req.getRequestDispatcher("/views/admin/home.jsp").forward(req, resp);
	    }
}
