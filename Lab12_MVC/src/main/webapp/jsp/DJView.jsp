<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.Task_2.BeatModel" %>
<%
    BeatModel beatModel = (BeatModel) application.getAttribute("beatModel");
    if (beatModel == null) {
        beatModel = new BeatModel();
        beatModel.initialize();
        application.setAttribute("beatModel", beatModel);
    }
%>
<!doctype html>
<html>
<head>
    <meta charset="utf-8">
    <title>DJ View</title>
</head>
<body>
<h1>DJ View</h1>
Beats per minute = <%= beatModel.getBPM() %>
<br><hr><br>

<form method="post" action="${pageContext.request.contextPath}/servlet/DJViewServlet">
    BPM: <input type="text" name="bpm" value="<%= beatModel.getBPM() %>">
    <input type="submit" name="set" value="set"><br />
    <input type="submit" name="decrease" value="<<">
    <input type="submit" name="increase" value=">>"><br />
    <input type="submit" name="on" value="on">
    <input type="submit" name="off" value="off"><br />
</form>
</body>
</html>