package servlets;

import commons.DoctorDto;
import ejb.DoctorBean;
import ejb.SpecializationBean;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctors")
public class DoctorsServlet extends HttpServlet {

    @Inject
    private DoctorBean doctorBean;

    @Inject
    private SpecializationBean specializationBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String specializationId = request.getParameter("specializationId");

        List<DoctorDto> doctors;

        if (specializationId != null && specializationId.matches("\\d{1,9}")) {
            doctors = doctorBean.findBySpecialization(Integer.valueOf(specializationId));
        } else {
            doctors = doctorBean.findAll();
        }

        request.setAttribute("doctors", doctors);
        request.setAttribute("specializations", specializationBean.findAll());
        request.getRequestDispatcher("/doctors.jsp").forward(request, response);
    }
}
