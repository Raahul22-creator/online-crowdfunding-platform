package com.fundforward.servlet;
import com.fundforward.dao.CampaignDAO;
import com.fundforward.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
@WebServlet("/history")
public class ContributionHistoryServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        HttpSession s=req.getSession(false);User u=s==null?null:(User)s.getAttribute("user");
        if(u==null){resp.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        try{
            req.setAttribute("rows",new CampaignDAO().getUserContributions(u.getId()));
            req.getRequestDispatcher("/history.jsp").forward(req,resp);
        }catch(Exception e){getServletContext().log("History error",e);resp.sendError(500,"Unable to load history.");}
    }
}
