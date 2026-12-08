package com.fundforward.servlet;
import com.fundforward.dao.CampaignDAO;
import com.fundforward.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;
import java.math.BigDecimal;
@WebServlet("/contribute")
public class ContributeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse resp)throws ServletException,IOException{
        HttpSession session=req.getSession(false);
        User user=session==null?null:(User)session.getAttribute("user");
        if(user==null){resp.sendRedirect(req.getContextPath()+"/login.jsp");return;}
        try{
            int id=Integer.parseInt(req.getParameter("campaignId"));
            BigDecimal amount=new BigDecimal(req.getParameter("amount"));
            if(amount.signum()<=0||amount.scale()>2)throw new IllegalArgumentException();
            boolean ok=new CampaignDAO().contribute(id,user.getId(),amount);
            if(!ok){resp.sendError(400,"Campaign is not available for contributions.");return;}
            resp.sendRedirect(req.getContextPath()+"/campaigns?contributed=1");
        }catch(IllegalArgumentException e){resp.sendError(400,"Enter a valid campaign and amount.");}
        catch(Exception e){getServletContext().log("Contribution error",e);resp.sendError(500,"Unable to record contribution.");}
    }
}
