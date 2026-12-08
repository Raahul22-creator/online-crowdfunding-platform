package com.fundforward.servlet;

import com.fundforward.dao.UserDAO;
import com.fundforward.util.PasswordUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        req.setCharacterEncoding("UTF-8");
        String name=value(req.getParameter("fullName")), email=value(req.getParameter("email")).toLowerCase();
        String password=req.getParameter("password");
        if(name.isBlank()||email.isBlank()||password==null||password.length()<8){
            req.setAttribute("error","Enter all details. Password must be at least 8 characters.");
            req.getRequestDispatcher("/register.jsp").forward(req,resp);return;
        }
        try{
            boolean ok=new UserDAO().register(name,email,PasswordUtil.hash(password));
            if(!ok) throw new Exception("Registration failed");
            resp.sendRedirect(req.getContextPath()+"/login.jsp?registered=1");
        }catch(java.sql.SQLIntegrityConstraintViolationException e){
            req.setAttribute("error","This email is already registered.");
            req.getRequestDispatcher("/register.jsp").forward(req,resp);
        }catch(Exception e){
            getServletContext().log("Registration error",e);
            req.setAttribute("error","Could not create account. Check database connection.");
            req.getRequestDispatcher("/register.jsp").forward(req,resp);
        }
    }
    private String value(String s){return s==null?"":s.trim();}
}
