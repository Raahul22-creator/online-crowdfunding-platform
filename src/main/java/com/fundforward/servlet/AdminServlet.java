package com.fundforward.servlet;
import com.fundforward.dao.CampaignDAO;
import com.fundforward.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(!isAdmin(req,resp))return;
        try{
            req.setAttribute("campaigns",new CampaignDAO().getAllCampaigns());
            req.getRequestDispatcher("/admin.jsp").forward(req,resp);
        }catch(Exception e){getServletContext().log("Admin page error",e);resp.sendError(500,"Unable to load admin page.");}
    }
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        if(!isAdmin(req,resp))return;
        try{
            int id=Integer.parseInt(req.getParameter("campaignId"));
            String status=req.getParameter("status");
            new CampaignDAO().updateStatus(id,status);
            resp.sendRedirect(req.getContextPath()+"/admin");
        }catch(Exception e){getServletContext().log("Campaign review error",e);resp.sendError(400,"Unable to update campaign.");}
    }
    private boolean isAdmin(HttpServletRequest req,HttpServletResponse resp)throws IOException{
        HttpSession s=req.getSession(false); User u=s==null?null:(User)s.getAttribute("user");
        if(u==null||!u.isAdmin()){resp.sendError(403,"Admin access required.");return false;}return true;
    }
}
