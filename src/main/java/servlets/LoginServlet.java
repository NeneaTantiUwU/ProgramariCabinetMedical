package servlets;

import commons.UserDto;
import ejb.UserBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Inject
    private UserBean userBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showForm(request, response, null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String email = clean(request.getParameter("email")).toLowerCase();
        String password = request.getParameter("password");

        if (email.isEmpty() || password == null || password.isEmpty()) {
            showForm(request, response, "Completează emailul și parola");
            return;
        }

        UserDto user = userBean.login(email, password);
        if (user == null) {
            showForm(request, response, "Email sau parolă incorectă");
            return;
        }

        // Schimba id-ul sesiunii la autentificare, ca unul vechi sa nu poata fi refolosit
        request.getSession();
        request.changeSessionId();
        request.getSession().setAttribute("user", user);

        response.sendRedirect(request.getContextPath() + "/");
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, String error)
            throws ServletException, IOException {
        request.setAttribute("error", error);
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
