package com.fundforward.servlet;

import com.fundforward.dao.UserDAO;
import com.fundforward.model.User;
import com.fundforward.util.PasswordUtil;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        String email=req.getParameter("email"), password=req.getParameter("password");
        try{
            UserDAO dao=new UserDAO();
            String hash=dao.getPasswordHash(email==null?"":email.trim().toLowerCase());
            User user=dao.findByEmail(email==null?"":email.trim().toLowerCase());
            if(hash!=null && user!=null && password!=null && PasswordUtil.verify(password,hash)){
                req.getSession(true).setAttribute("user",user);
                resp.sendRedirect(req.getContextPath()+"/campaigns");return;
            }
            req.setAttribute("error","Invalid email or password.");
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
        }catch(Exception e){
            getServletContext().log("Login error",e);
            req.setAttribute("error","Login failed. Check database connection.");
            req.getRequestDispatcher("/login.jsp").forward(req,resp);
        }
    }
}
