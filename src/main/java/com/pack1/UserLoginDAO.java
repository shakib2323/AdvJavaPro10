package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserLoginDAO {

  
     
    public UserBean CheckLogin(String username, String password)
    {
        String sql = "select * from registration WHERE username = ? AND password = ?";
           UserBean ub=null;
        try 
        {
        	Connection con = DDconnect.connect();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            
                while (rs.next())
                {
                     ub = new UserBean();
                    ub.setU_name(rs.getString(1));
                    ub.setU_pwd(rs.getString(2)); 
                    ub.setU_fname(rs.getString(3));
                    ub.setU_lname(rs.getString(4));
                    ub.setU_mail(rs.getString(5));
                    ub.setU_phone(rs.getString(6));
                 
                }
            }
            catch(Exception e)
            {
            	e.printStackTrace();
            }
        
        return ub;
    }
}
