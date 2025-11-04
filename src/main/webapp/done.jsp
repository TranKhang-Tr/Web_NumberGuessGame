<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="beans.NumberGuessBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Number Guess</title>
</head>
<body>
	<%
	NumberGuessBean numguess = (NumberGuessBean) session.getAttribute("numguess");
	%>
	Congratulations! You got it. 
	And after just <%=numguess.getNumGuesses()%> tries.
	<%numguess.reset();%>
	<p>
		Care to <a href="guess?action = startAgain"> try again </a>?</p>
</body>
</html>