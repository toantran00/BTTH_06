package vn.iotstar.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Users;
import vn.iotstar.services.CategoryService;
import vn.iotstar.services.impl.CategoryServiceImpl;

@WebServlet("/category")
public class CategoryController extends HttpServlet {
    private CategoryService categoryService = new CategoryServiceImpl();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("edit".equals(action)) {
            showEditForm(req, resp);
        } else {
            redirectBasedOnUserRole(req, resp);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        HttpSession session = req.getSession();
        Users user = (Users) session.getAttribute("user");
        String action = req.getParameter("action");
        
        if ("create".equals(action)) {
            createCategory(req, resp, user);
        } else if ("update".equals(action)) {
            updateCategory(req, resp, user);
        } else if ("delete".equals(action)) {
            deleteCategory(req, resp, user);
        }
    }
    
    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Category category = categoryService.findById(id);
        
        req.setAttribute("category", category);
        req.getRequestDispatcher("/views/edit-category.jsp").forward(req, resp);
    }
    
    private void createCategory(HttpServletRequest req, HttpServletResponse resp, Users user) 
            throws IOException {
        String name = req.getParameter("name");
        String icons = req.getParameter("icons");
        
        Category category = new Category();
        category.setCate_name(name);
        category.setIcons(icons);
        category.setUser(user);
        
        categoryService.create(category);
        
        redirectBasedOnUserRole(req, resp);
    }
    
    private void updateCategory(HttpServletRequest req, HttpServletResponse resp, Users user) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Category category = categoryService.findById(id);
        
        if (user.getRoleid() == 3 || category.getUser().getId() == user.getId()) {
            String name = req.getParameter("name");
            String icons = req.getParameter("icons");
            
            category.setCate_name(name);
            category.setIcons(icons);
            categoryService.update(category);
        }
        
        redirectBasedOnUserRole(req, resp);
    }
    
    private void deleteCategory(HttpServletRequest req, HttpServletResponse resp, Users user) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Category category = categoryService.findById(id);
        
        if (user.getRoleid() == 3 || category.getUser().getId() == user.getId()) {
            categoryService.delete(id);
        }
        
        redirectBasedOnUserRole(req, resp);
    }
    
    private void redirectBasedOnUserRole(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        HttpSession session = req.getSession();
        Users user = (Users) session.getAttribute("user");
        
        if (user != null) {
            switch (user.getRoleid()) {
                case 1: resp.sendRedirect(req.getContextPath() + "/user/home"); break;
                case 2: resp.sendRedirect(req.getContextPath() + "/manager/home"); break;
                case 3: resp.sendRedirect(req.getContextPath() + "/admin/home"); break;
                default: resp.sendRedirect(req.getContextPath() + "/login"); break;
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}