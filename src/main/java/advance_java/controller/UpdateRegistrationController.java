package advance_java.controller;

import java.io.IOException;
import java.sql.ResultSet;

import advance_java.model.DAOService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateRegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public UpdateRegistrationController() {
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");
		request.setAttribute("email", email);
		request.setAttribute("mobile", mobile);

		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/updateRegistration.jsp");
		rd.forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String oldEmail = request.getParameter("oldEmail");
		String email = request.getParameter("email");
		String mobile = request.getParameter("mobile");

		DAOService service = new DAOService();
		service.connectDB();
		service.updateRegistration(oldEmail, email, mobile);

		ResultSet result = service.getRegistrations();

		request.setAttribute("result", result);

		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/views/list_registration.jsp");
		rd.forward(request, response);

	}

}
