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
	<%-- NumberGuessBean numguess = (NumberGuessBean) session.getAttribute("numguess"); --%>
	<jsp:useBean id="numguess" type="beans.NumberGuessBean" scope="session"></jsp:useBean>
	Good guess, but nope. Try
	<%--numguess.getAnswer()--%><jsp:getProperty property="answer" name="numguess"/>. You have made
	<%--numguess.getNumGuesses()--%><jsp:getProperty property="numGuesses" name="numguess"/> guesses.
	<p>I'm thinking of a number between 1 and 100.
	<form method=get action="guess">
		<p>
			What's your guess? <input type=text name=guess> <input
				type=submit value="Submit">
	</form>
</body>
</html>