package mvcpackage.controller;

import mvcpackage.model.bean.Login;
import mvcpackage.model.dao.LoginDAO;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uname = request.getParameter("username");
		String upassword = request.getParameter("psw");
		Login loginBean = new Login();
		loginBean.setUname(uname);
		loginBean.setUpassword(upassword);

		try {
			if (LoginDAO.validate(loginBean)) {
				HttpSession session = request.getSession();
				session.setAttribute("username", uname);
				response.sendRedirect("Success.jsp");
			} else {
				// HttpSession session = request.getSession();
				response.sendRedirect("Error.jsp");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
