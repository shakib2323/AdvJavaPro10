package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/reg")
public class UserRegisterServlet extends HttpServlet {
    @Override
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		UserBean ub=new UserBean();
		ub.setU_name(req.getParameter("uname"));
		ub.setU_pwd(req.getParameter("upwd"));
		ub.setU_fname(req.getParameter("ufname"));
		ub.setU_lname(req.getParameter("ulname"));
		ub.setU_mail(req.getParameter("umail"));
		ub.setU_phone(req.getParameter("uphone"));
		
		int rowCount=new UserRegisterDAO().insertNewUser(ub);
		if(rowCount==0)
		{
			req.setAttribute("msg", "Data not inserted");
			req.getRequestDispatcher("Register.jsp").forward(req, res);
		}else
		{
			req.setAttribute("msg", "Data inserted into database");
			req.getRequestDispatcher("Register.jsp").forward(req, res);
		}
	}
}
