package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import beans.NumberGuessBean;

/**
 * Servlet implementation class NumGuessServlet
 */
@WebServlet("/guess")
public class NumGuessServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// lấy session của người dùng , tạo mới nếu chưa có 
		HttpSession session = request.getSession(true);
		
		// đọc numguess thuộc kiểu NumberGuessBean trong sesion
		// tạo mới nếu chưa có
		NumberGuessBean numguess = (NumberGuessBean) session.getAttribute("numguess");
		if(numguess == null) {
			numguess = new NumberGuessBean();
			session.setAttribute("numguess", numguess);
		}
		// nếu người chơi muốn chơi lại
		String action = request.getParameter("action");
		if("startAgain".equals(action)) {
			numguess.reset();
			request.getRequestDispatcher("start.jsp").forward(request, response);
			return;
		}
		// xử lý số đoán của người dùng
		numguess.guess(request.getParameter("guess"));
		if(numguess.getSuccess()) {
			request.getRequestDispatcher("done.jsp").forward(request, response);
			return;
		}else {
			request.getRequestDispatcher("again.jsp").forward(request, response);
			return;
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
