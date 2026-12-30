package servlets;

import ejb.SpecializationBean;
import ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/signup")
public class SignUpServlet extends HttpServlet {

    @Inject
    private UserBean userBean;

    @Inject
    private SpecializationBean specializationBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showForm(request, response, null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String firstName = clean(request.getParameter("firstName"));
        String lastName = clean(request.getParameter("lastName"));
        String email = clean(request.getParameter("email")).toLowerCase();
        String password = request.getParameter("password");
        boolean isDoctor = request.getParameter("isDoctor") != null;

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
            showForm(request, response, "Completează toate câmpurile");
            return;
        }
        if (password == null || password.length() < 8) {
            showForm(request, response, "Parola trebuie să aibă minimum 8 caractere");
            return;
        }
        if (userBean.emailExists(email)) {
            showForm(request, response, "Emailul este deja folosit");
            return;
        }

        if (isDoctor) {
            String specializationId = clean(request.getParameter("specializationId"));
            if (!specializationId.matches("\\d{1,9}")) {
                showForm(request, response, "Alege o specializare");
                return;
            }
            userBean.registerDoctor(firstName, lastName, email, password,
                    Integer.valueOf(specializationId));
        } else {
            userBean.registerPatient(firstName, lastName, email, password);
        }

        response.sendRedirect(request.getContextPath() + "/login");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, String error) throws ServletException, IOException {
        request.setAttribute("error", error);
        request.setAttribute("specializations", specializationBean.findAll());
        request.getRequestDispatcher("/signup.jsp").forward(request, response);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}