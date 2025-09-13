// ForgotPasswordController.java
package vn.iotstar.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.Users;
import vn.iotstar.services.UserService;
import vn.iotstar.services.impl.UserServiceImpl;

@WebServlet("/forgotpassword")
public class ForgotPasswordController extends HttpServlet {
    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String newPassword = req.getParameter("newPassword");
        String confirmPassword = req.getParameter("confirmPassword");

        if (newPassword == null) {
            Users user = userService.findByUsername(username);
            
            if (user == null || !user.getEmail().equals(email)) {
                req.setAttribute("error", "Tên đăng nhập và email không khớp");
                req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
                return;
            }
            
            req.getSession().setAttribute("resetUser", user);
            req.setAttribute("showPasswordForm", true);
            req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
        } else {
            Users user = (Users) req.getSession().getAttribute("resetUser");
            
            if (user == null) {
                req.setAttribute("error", "Phiên làm việc đã hết hạn. Vui lòng thực hiện lại.");
                req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
                return;
            }
            
            if (!newPassword.equals(confirmPassword)) {
                req.setAttribute("error", "Mật khẩu mới và xác nhận mật khẩu không khớp");
                req.setAttribute("showPasswordForm", true);
                req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
                return;
            }
            
            if (newPassword.length() < 6) {
                req.setAttribute("error", "Mật khẩu phải có ít nhất 6 ký tự");
                req.setAttribute("showPasswordForm", true);
                req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
                return;
            }
            
            user.setPassword(newPassword);
            userService.update(user);
            
            req.getSession().removeAttribute("resetUser");
            
            req.setAttribute("success", "Mật khẩu đã được đặt lại thành công. Vui lòng đăng nhập.");
            req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
        }
    }
}