<html>
<head>
    <title>Add Place</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<h2>Add New Place</h2>
<form action="AddPlaceServlet" method="post">
    Name: <input type="text" name="name"><br>
    Country: <input type="text" name="country"><br>
    Description: <textarea name="description"></textarea><br>
    Visited: 
    <select name="visited">
        <option value="No">No</option>
        <option value="Yes">Yes</option>
    </select><br>
    <input type="submit" value="Add Place">
</form>
</body>
</html>
