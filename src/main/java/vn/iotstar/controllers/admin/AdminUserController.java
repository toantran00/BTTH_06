package vn.iotstar.controllers.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.Users;
import vn.iotstar.services.UserService;
import vn.iotstar.services.impl.UserServiceImpl;

@WebServlet("/admin/users")
public class AdminUserController extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if (action == null) {
            action = "list";
        }
        
        switch (action) {
            case "edit":
                showEditForm(req, resp);
                break;
            case "delete":
                deleteUser(req, resp);
                break;
            case "search":
                searchUsers(req, resp);
                break;
            default:
                listUsers(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        
        if ("update".equals(action)) {
            updateUser(req, resp);
        }
    }

    private void listUsers(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        List<Users> users = userService.findAll();
        req.setAttribute("users", users);
        req.getRequestDispatcher("/views/admin/users/list.jsp").forward(req, resp);
    }

    private void searchUsers(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        List<Users> users;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            users = userService.findAll().stream()
                .filter(u -> u.getUsername().toLowerCase().contains(keyword.toLowerCase()) ||
                           u.getEmail().toLowerCase().contains(keyword.toLowerCase()) ||
                           u.getFullname().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
        } else {
            users = userService.findAll();
        }
        
        req.setAttribute("users", users);
        req.setAttribute("keyword", keyword);
        req.getRequestDispatcher("/views/admin/users/list.jsp").forward(req, resp);
    }

    private void showEditForm(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        Users user = userService.findById(id);
        
        if (user != null) {
            req.setAttribute("user", user);
            req.getRequestDispatcher("/views/admin/users/form.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/users?error=not_found");
        }
    }

    private void updateUser(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");
        int roleid = Integer.parseInt(req.getParameter("roleid"));
        
        Users user = userService.findById(id);
        if (user != null) {
            user.setUsername(username);
            user.setEmail(email);
            user.setFullname(fullname);
            user.setPhone(phone);
            user.setRoleid(roleid);
            
            userService.update(user);
            resp.sendRedirect(req.getContextPath() + "/admin/users?success=updated");
        } else {
            resp.sendRedirect(req.getContextPath() + "/admin/users?error=not_found");
        }
    }

    private void deleteUser(HttpServletRequest req, HttpServletResponse resp) 
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        userService.delete(id);
        resp.sendRedirect(req.getContextPath() + "/admin/users?success=deleted");
    }
}