package com.pack1;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class UserLoginServlet extends HttpServlet
{
	@Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException
    {

		 UserLoginDAO dao = new UserLoginDAO();  
        String uname=req.getParameter("username");
        String upwd =req.getParameter("password");
                
        UserBean ub = dao.CheckLogin(req.getParameter("username"), req.getParameter("password"));
        
        if(ub==null|| (uname!=null && upwd==null)|| (uname==null && upwd!=null))
        {
        	req.setAttribute("msg", "Invalid login creditional");
        	req.getRequestDispatcher("Register.jsp").forward(req, res);
        }else
        {
        	ServletContext context=req.getServletContext();
        	context.setAttribute("UserBean",ub);
        	Cookie c=new Cookie("ck1", ub.getU_fname());
        	res.addCookie(c);
        	req.getRequestDispatcher("Home.jsp").forward(req, res);
        }
       
    }

}
