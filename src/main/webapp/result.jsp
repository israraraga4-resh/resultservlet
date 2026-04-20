<%@ page contentType="text/html;charset=UTF-8" %>

<%
String msg = (String) request.getAttribute("message");
String color = (msg != null && msg.contains("Error")) ? "red" : "green";
%>

<html>
<body>

<h2 style="color:<%= color %>;"><%= msg %></h2>

<% if(request.getAttribute("roll") != null) { %>

    <h3>Student Details</h3>

    Roll No: <%= request.getAttribute("roll") %><br>
    Name: <%= request.getAttribute("name") %><br>
    Average: <%= request.getAttribute("avg") %><br>
    Result: <%= request.getAttribute("result") %><br>

<% } %>

<br><a href="index.jsp">Back to Form</a>

</body>
</html>