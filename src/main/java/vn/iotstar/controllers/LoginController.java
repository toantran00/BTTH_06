package vn.iotstar.controllers;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.entity.Users;
import vn.iotstar.services.UserService;
import vn.iotstar.services.impl.UserServiceImpl;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private UserService userService = new UserServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username = req.getParameter("username");
		String password = req.getParameter("password");

		Users user = userService.findByUsernameAndPassword(username, password);

		if (user != null) {
			HttpSession session = req.getSession();
			session.setAttribute("user", user);

			switch (user.getRoleid()) {
			case 1: // user
				resp.sendRedirect(req.getContextPath() + "/user/home");
				break;
			case 2: // manager
				resp.sendRedirect(req.getContextPath() + "/manager/home");
				break;
			case 3: // admin
				resp.sendRedirect(req.getContextPath() + "/admin/home");
				break;
			default:
				resp.sendRedirect(req.getContextPath() + "/login?error=invalid_role");
				break;
			}
		} else {
			resp.sendRedirect(req.getContextPath() + "/login?error=invalid_credentials");
		}
	}
}
