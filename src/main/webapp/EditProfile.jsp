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
<style>
body {
  font-family: Arial, sans-serif;
  background: linear-gradient(135deg, #1111, #9face6);
  height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  margin: 0;
}

h1 {
  color: #333;
  margin-bottom: 20px;
  text-shadow: 1px 1px 2px rgba(0,0,0,0.1);
}

form {
  background-color: #fff;
  padding: 25px 40px;
  border-radius: 15px;
  box-shadow: 0 5px 15px rgba(0,0,0,0.2);
  text-align: left;
  width: 300px;
}

form input[type="text"] {
  width: 100%;
  padding: 10px;
  margin-top: 5px;
  margin-bottom: 15px;
  border: 1px solid #ccc;
  border-radius: 8px;
  box-sizing: border-box;
  font-size: 14px;
  transition: border-color 0.3s ease;
}

form input[type="text"]:focus {
  border-color: #6a5acd;
  outline: none;
}

form input[type="submit"] {
  width: 100%;
  background-color: #6a5acd;
  color: white;
  border: none;
  padding: 10px;
  border-radius: 8px;
  font-size: 16px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

form input[type="submit"]:hover {
  background-color: #1b4bc9;
}
</style>

             <center>
             <h1>
             
             <%
          
             UserBean ub=(UserBean)application.getAttribute("UserBean");
             String fn=(String)request.getAttribute("fname");
             out.println("This session belong to "+fn+"<br><br>");
             %>
          <form action="update" method="post">
    First Name: <input type="text" name="f_name" value="<%=ub.getU_fname()%>"><br><br>
    Last Name: <input type="text" name="l_name" value="<%=ub.getU_lname()%>"><br><br>
    Mail Id: <input type="text" name="Mail_Id" value="<%=ub.getU_mail()%>"><br><br>
    Phone Number: <input type="text" name="phn_num" value="<%=ub.getU_phone()%>"><br><br>
    <input type="submit" value="Update">
</form>
             <a href="logout">Logout</a><br><br>
             </h1>
</body>
</html>