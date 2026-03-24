package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateProfileDAO {

	public int updateData(UserBean ub)
	{
		int rowCount=0;
		try
		{
			Connection con=DDconnect.connect();
		    PreparedStatement ps=con.prepareStatement("update registration set firstname=?,mailid,phome=? where username=?");
		    ps.setString(1, ub.getU_fname());
		    ps.setString(2, ub.getU_lname());
		    ps.setString(3, ub.getU_mail());
		    ps.setString(4, ub.getU_phone());
		    ps.setString(5, ub.getU_name());
		    rowCount=ps.executeUpdate();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
