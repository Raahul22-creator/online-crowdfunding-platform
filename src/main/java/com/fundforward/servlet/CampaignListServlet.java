package com.fundforward.servlet;
import com.fundforward.dao.CampaignDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
@WebServlet("/campaigns")
public class CampaignListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        try{
            req.setAttribute("campaigns",new CampaignDAO().getApprovedCampaigns());
            req.getRequestDispatcher("/campaigns.jsp").forward(req,resp);
        }catch(Exception e){getServletContext().log("Campaign list error",e);resp.sendError(500,"Unable to load campaigns.");}
    }
}
