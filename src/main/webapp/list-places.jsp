<%@ page import="java.util.*,com.travel.model.Place" %>
<%
List<Place> list = (List<Place>) request.getAttribute("list");
%>
<html>
<head>
    <title>All Places</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h2>All Planned Destinations</h2>
<a href="add-place.jsp">Add New</a> | <a href="index.jsp">Home</a>
<table border="1" cellpadding="5">
<tr>
    <th>ID</th><th>Name</th><th>Country</th><th>Description</th><th>Visited</th><th>Actions</th>
</tr>
<%
for(Place p : list){
%>
<tr>
    <td><%=p.getId()%></td>
    <td><%=p.getName()%></td>
    <td><%=p.getCountry()%></td>
    <td><%=p.getDescription()%></td>
    <td><%=p.getVisited()%></td>
    <td>
        <a href="edit-place.jsp?id=<%=p.getId()%>">Edit</a> | 
        <a href="DeletePlaceServlet?id=<%=p.getId()%>">Delete</a>
    </td>
</tr>
<%
}
%>
</table>
</body>
</html>
