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

@WebServlet("/admin/categories")
public class AdminCategoryController extends HttpServlet {
    private CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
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
                deleteCategory(req, resp);
                break;
            case "search":
                searchCategories(req, resp);
                break;
            default:
                listCategories(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("create".equals(action)) {
            createCategory(req, resp);
        } else if ("update".equals(action)) {
            updateCategory(req, resp);
        }
    }

    private void listCategories(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        List<Category> categories = categoryService.findAll();
        req.setAttribute("categories", categories);
        req.getRequestDispatcher("/views/admin/categories/list.jsp").forward(req, resp);
    }

    private void searchCategories(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        List<Category> categories;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            categories = categoryService.findAll().stream()
                .filter(c -> c.getCate_name().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
        } else {
            categories = categoryService.findAll();
        }
        
        req.setAttribute("categories", categories);
        req.setAttribute("keyword", keyword);
        req.getRequestDispatcher("/views/admin/categories/list.jsp").forward(req, resp);
    }

    private void showNewForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/admin/categories/form.jsp").forward(req, resp);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Category category = categoryService.findById(id);
        
        if (category != null) {
            req.setAttribute("category", category);
            req.getRequestDispatcher("/views/admin/categories/form.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/categories?error=not_found");
        }
    }

    private void createCategory(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        String name = req.getParameter("name");
        String icons = req.getParameter("icons");
        
        Category category = new Category();
        category.setCate_name(name);
        category.setIcons(icons);
        
        categoryService.create(category);
        resp.sendRedirect(req.getContextPath() + "/admin/categories?success=created");
    }

    private void updateCategory(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String icons = req.getParameter("icons");
        
        Category category = categoryService.findById(id);
        if (category != null) {
            category.setCate_name(name);
            category.setIcons(icons);
            categoryService.update(category);
            resp.sendRedirect(req.getContextPath() + "/admin/categories?success=updated");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/categories?error=not_found");
        }
    }

    private void deleteCategory(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        categoryService.delete(id);
        resp.sendRedirect(req.getContextPath() + "/admin/categories?success=deleted");
    }
}