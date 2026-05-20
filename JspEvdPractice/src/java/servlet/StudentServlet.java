/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import dao.StudentDao;
import entity.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author Admin
 */
@WebServlet(name = "StudentServlet", urlPatterns = {"/student"})
public class StudentServlet extends HttpServlet {
     StudentDao dao=new StudentDao();
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action=request.getParameter("action");
     if("add".equalsIgnoreCase(action)){
         int id=Integer.parseInt(request.getParameter("id"));
         dao.delete(id);
     }
     else if("update".equalsIgnoreCase(action)){
     }
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String action=request.getParameter("action");
       
       if("add".equalsIgnoreCase(action)){
           Student s=new Student();
           s.setName(request.getParameter("name"));
           s.setEmail(request.getParameter("email"));
           s.setDob(request.getParameter("dob"));
           s.setFee(Double.parseDouble(request.getParameter("fee")));
           
          dao.save(s);
          response.sendRedirect("home.jsp");
       }
       else if("update".equalsIgnoreCase(action)){
            Student s=new Student();
           s.setName(request.getParameter("name"));
           s.setEmail(request.getParameter("email"));
           s.setDob(request.getParameter("dob"));
           s.setFee(Double.parseDouble(request.getParameter("fee")));
           s.setId(Integer.parseInt(request.getParameter("id")));
           
           dao.update(s);
           response.sendRedirect("home.jsp");
       }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
