package wiki.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import wiki.model.bean.Wiki;
import wiki.model.bean.Login;
import wiki.model.dao.WikiDAO;


/**
 * Servlet implementation class WikiServlet
 */
@WebServlet("/WikiServlet")
public class WikiServlet extends HttpServlet {
	private WikiDAO wikiDAO;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public WikiServlet() {
        super();
        // TODO Auto-generated constructor stub
    }
    
    @Override
    public void init() {
    	wikiDAO = new WikiDAO();
    }
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String action = request.getParameter("action");
		if (action == null)
		{
			action = "No action";
		} try {
			switch (action) {
			case "articles":
				goToArticles(request, response);
				break;
			case "categories":
				goToCategories(request, response);
				break;
			case "login":
				goToSuccess(request, response);
				break;
			case "read":
				goToRead(request, response);
				break;
			case "search":
				goToSearch(request, response);
				break;
			case "searched":
				goToSearched(request, response);
				break;
			case "admin":
				goToAdmin(request, response);
				break;
			case "adminhome":
				goToAdminPage(request, response);
				break;
			case "hide":
				toggleHidden(request, response);
				break;
			case "editpage":
				goToEdit(request, response);
				break;
			case "saveedit":
				editedArticle(request, response);
				break;
			case "delete":
				deletePage(request, response);
				break;
			case "ccategory":
				createCategory(request, response);
				break;
			case "carticle":
				createArticle(request, response);
				break;
			case "createdcategory":
				createdCategory(request, response);
				break;
			case "createdarticle":
				createdPage(request, response);
				break;
			default:
				goToHome(request, response);
				break;
			}
		} catch (Exception ex) {
			throw new ServletException(ex);
		}
	}
	
	private void goToHome(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Wiki> listWiki = wikiDAO.selectRecentWiki();
		request.setAttribute("listWiki", listWiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("home.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToArticles(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Wiki> listWiki = wikiDAO.selectAllWiki();
		request.setAttribute("listWiki", listWiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("articles.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToCategories(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<String> listCat = wikiDAO.selectWikiCat();
		request.setAttribute("listCat", listCat);
		RequestDispatcher dispatcher = request.getRequestDispatcher("categories.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToAdmin(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		//List<Wiki> listWiki = wikiDAO.selectWikiCat();
		//request.setAttribute("listWiki", listWiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("AdminLogin.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToRead(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		int id = Integer.parseInt(request.getParameter("id"));
		Wiki wiki = wikiDAO.selectWiki(id);
		request.setAttribute("wiki", wiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("read.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToSearch(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("search.jsp");
		dispatcher.forward(request, response);
	}
	
	private void goToSearched(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		String term = request.getParameter("term");
		term = "%" + term + "%";
		List<Wiki> wiki = wikiDAO.searchTerm(term);
		request.setAttribute("listWiki", wiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("Searched.jsp");
		dispatcher.forward(request, response);
	}

	private void goToSuccess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
		String uname = request.getParameter("uname");
		String upassword = request.getParameter("psw");
		Login loginBean = new Login();
		loginBean.setUname(uname);
		loginBean.setUpassword(upassword);

		try {
			if (wikiDAO.validate(loginBean)) {
				HttpSession session = request.getSession();
				session.setAttribute("username", uname);
				goToAdminPage(request, response);
			} else {
				// HttpSession session = request.getSession();
				response.sendRedirect("AdminLogin.jsp");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
	
	private void goToAdminPage(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<Wiki> wiki = wikiDAO.selectAllAdmin();
		request.setAttribute("listWiki", wiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("AdminPage.jsp");
		dispatcher.forward(request, response);
	}
	
	private void toggleHidden(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		int id = Integer.parseInt(request.getParameter("id"));
		wikiDAO.toggleHidden(id);
		goToAdminPage(request, response);
	}
	
	private void goToEdit(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		int id = Integer.parseInt(request.getParameter("id"));
		Wiki wiki = wikiDAO.selectWiki(id);
		request.setAttribute("wiki", wiki);
		RequestDispatcher dispatcher = request.getRequestDispatcher("edit.jsp");
		dispatcher.forward(request, response);
	}
	
	private void editedArticle(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		int Pid = Integer.parseInt(request.getParameter("Pid"));
		String Ptitle = request.getParameter("Ptitle");
		String Pcontent = request.getParameter("Pcontent");
		int Pcategory = Integer.parseInt(request.getParameter("Pcategory"));

		wikiDAO.editPage(Pid, Ptitle, Pcategory, Pcontent);
		
		
	}
	
	private void deletePage(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		int id = Integer.parseInt(request.getParameter("id"));
		wikiDAO.deletePage(id);
		goToAdminPage(request, response);
	}
	
	private void createCategory(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("createCategory.jsp");
		dispatcher.forward(request, response);
	}
	
	private void createdCategory(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		String CName = request.getParameter("CName");
		wikiDAO.insertCategory(CName);
		goToAdminPage(request, response);
	}
	
	private void createArticle(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		List<String> listCat = wikiDAO.selectWikiCat();
		request.setAttribute("listCat", listCat);
		RequestDispatcher dispatcher = request.getRequestDispatcher("createPage.jsp");
		dispatcher.forward(request, response);
	}
	
	private void createdPage(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
		String Ptitle = request.getParameter("Ptitle");
		String Pcontent = request.getParameter("Pcontent");
		int Pcategory = Integer.parseInt(request.getParameter("Pcategory"));
		wikiDAO.insertPage(Ptitle, Pcontent, Pcategory);
		goToAdminPage(request, response);
	}
}