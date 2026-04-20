package com.HTTP_REQ_RES;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/processResult")
public class ResultServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String roll = request.getParameter("roll");
        String name = request.getParameter("name");

        String message = "";

        int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0;

        try {
            s1 = Integer.parseInt(request.getParameter("sub1"));
            s2 = Integer.parseInt(request.getParameter("sub2"));
            s3 = Integer.parseInt(request.getParameter("sub3"));
            s4 = Integer.parseInt(request.getParameter("sub4"));
            s5 = Integer.parseInt(request.getParameter("sub5"));
        } catch (Exception e) {
            message = "Error: Invalid marks input";
        }

        if (roll == null || roll.isEmpty() || name == null || name.isEmpty()) {
            message = "Error: Roll No and Name are required";
        }

        String result = "";
        double avg = 0;

        if (message.equals("")) {

            // Server-side validation for marks
            if (s1 < 0 || s1 > 100 || s2 < 0 || s2 > 100 ||
                s3 < 0 || s3 > 100 || s4 < 0 || s4 > 100 ||
                s5 < 0 || s5 > 100) {

                message = "Error: Marks must be between 0 and 100";
            } else {

                avg = (s1 + s2 + s3 + s4 + s5) / 5.0;

                if (s1 >= 40 && s2 >= 40 && s3 >= 40 && s4 >= 40 && s5 >= 40) {
                    result = "PASS";
                } else {
                    result = "FAIL";
                }

                message = "Result processed successfully";

                request.setAttribute("roll", roll);
                request.setAttribute("name", name);
                request.setAttribute("avg", avg);
                request.setAttribute("result", result);
            }
        }

        request.setAttribute("message", message);

        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }

    // FIX: prevents 405 error
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}