package vn.iotstar.filters;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("*")
public class AuthenticationFilter implements Filter {
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		HttpSession session = req.getSession(false);

		String loginURI = req.getContextPath() + "/login";
		String registerURI = req.getContextPath() + "/register";
		String forgotPasswordURI = req.getContextPath() + "/forgotpassword";
		boolean loggedIn = session != null && session.getAttribute("user") != null;
		boolean loginRequest = req.getRequestURI().equals(loginURI);
		boolean registerRequest = req.getRequestURI().equals(registerURI);
		boolean forgotPasswordRequest = req.getRequestURI().equals(forgotPasswordURI);

		if (loggedIn || loginRequest || registerRequest || forgotPasswordRequest
				|| req.getRequestURI().startsWith(req.getContextPath() + "/resources/")) {
			chain.doFilter(request, response);
		} else {
			resp.sendRedirect(loginURI);
		}
	}
}