<%@ page import="com.travel.dao.PlaceDAO,com.travel.model.Place" %>
<%
int id = Integer.parseInt(request.getParameter("id"));
Place p = PlaceDAO.getPlaceById(id);
%>
<html>
<head>
    <title>Edit Place</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h2>Edit Place</h2>
<form action="UpdatePlaceServlet" method="post">
    <input type="hidden" name="id" value="<%=p.getId()%>">
    Name: <input type="text" name="name" value="<%=p.getName()%>"><br>
    Country: <input type="text" name="country" value="<%=p.getCountry()%>"><br>
    Description: <textarea name="description"><%=p.getDescription()%></textarea><br>
    Visited: 
    <select name="visited">
        <option value="Yes" <%= p.getVisited().equals("Yes") ? "selected" : "" %>>Yes</option>
        <option value="No" <%= p.getVisited().equals("No") ? "selected" : "" %>>No</option>
    </select><br>
    <input type="submit" value="Update">
</form>
</body>
</html>
