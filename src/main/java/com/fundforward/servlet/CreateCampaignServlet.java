package com.fundforward.servlet;
import com.fundforward.dao.CampaignDAO;
import com.fundforward.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.math.BigDecimal;
@WebServlet("/create-campaign")
public class CreateCampaignServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        HttpSession session=req.getSession(false);
        User user=session==null?null:(User)session.getAttribute("user");
        if(user==null){resp.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        String title=clean(req.getParameter("title")), description=clean(req.getParameter("description"));
        try{
            String raw=req.getParameter("targetAmount");
            if(title.isBlank()||description.isBlank()||raw==null||raw.isBlank()||title.length()>150)
                throw new IllegalArgumentException();
            BigDecimal target=new BigDecimal(raw.trim());
            if(target.signum()<=0||target.scale()>2||target.compareTo(new BigDecimal("9999999999"))>0)
                throw new IllegalArgumentException();
            boolean ok=new CampaignDAO().create(title,description,user.getFullName(),user.getId(),target);
            if(ok){resp.sendRedirect(req.getContextPath()+"/campaign-submitted.jsp");return;}
            throw new Exception("Insert failed");
        }catch(IllegalArgumentException e){
            req.setAttribute("error","Enter a title, description and a valid positive target amount (up to 2 decimal places).");
            req.getRequestDispatcher("/create-campaign.jsp").forward(req,resp);
        }catch(Exception e){
            getServletContext().log("Create campaign error",e);
            resp.sendError(500,"Unable to save campaign.");
        }
    }
    private String clean(String s){return s==null?"":s.trim();}
}
