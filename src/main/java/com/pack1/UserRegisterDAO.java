package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class UserRegisterDAO {

	public int insertNewUser(UserBean ub)
	{
		int rowCount=0;
		try
		{
			Connection con=DDconnect.connect();
			PreparedStatement ps=con.prepareStatement("insert into registration values (?,?,?,?,?,?)");
			ps.setString(1, ub.getU_name());
			ps.setString(2,ub.getU_pwd());
			ps.setString(3,ub.getU_fname());
			ps.setString(4, ub.getU_lname());
			ps.setString(5,ub.getU_mail());
			ps.setString(6, ub.getU_phone());
			rowCount=ps.executeUpdate();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
