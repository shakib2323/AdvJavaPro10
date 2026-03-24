<%@page import="com.pack1.UserBean"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
      <center>
      <h1>
      <%
      String data=(String)request.getAttribute("msg");
      String fn=(String)request.getAttribute("fname");
      UserBean ub=(UserBean)application.getAttribute("UserBean");
      
      out.println("This session belong to "+fn);
      out.println(data+"<br><br>");
      String pwd=ub.getU_pwd();
      String configpwd=pwd.substring(0,1)+"*****"+pwd.substring(pwd.length()-1);
      out.println(ub.getU_name()+"   "+configpwd+"  "+ub.getU_fname()+"  "+ub.getU_lname()+"  "+ub.getU_mail()+"  "+ub.getU_phone());
      %>
    <br><br>  <a href="edit">Edit Profile</a><br><br>
      <a href="logout">Logout</a><br><br>
      
      </h1>
</body>
</html>