package com.pack1;

import java.io.IOException;

import javax.management.RuntimeErrorException;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class UpdateProfileServlet extends HttpServlet {
    @Override
	protected void doPost(HttpServletRequest req , HttpServletResponse res) throws ServletException,IOException
	{
		Cookie arr[]=req.getCookies();
		String fname=null;
		if(arr==null)
		{
		req.setAttribute("fname", "Session expired");
		req.getRequestDispatcher("Register.jsp").forward(req, res);
		}
		else
		{
			ServletContext context=req.getServletContext();
			UserBean ub=(UserBean)context.getAttribute("UserBean");
			
			ub.setU_fname(req.getParameter("f_name"));//f_name
			ub.setU_lname(req.getParameter("l_name"));
			ub.setU_fname(req.getParameter("Mail_Id"));
			ub.setU_phone(req.getParameter("phn_num"));
			int rowCount=new UpdateProfileDAO().updateData(ub);
			if(rowCount>0)
			{
				req.setAttribute("msg", "ProfileUpdated!!!");
				for(Cookie c:arr)
				if("ck1".equals(c.getName()))
					fname=c.getValue();
				req.setAttribute("fname", fname);
				req.getRequestDispatcher("UpdateProfile.jsp").forward(req, res);
			}else
			{
				throw new RuntimeException("Technical error!!!");
			}
		}
	}
}
