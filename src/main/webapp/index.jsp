<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/include/taglib.jsp" %>
<html>
<head>
	<title>登录</title>
	<style type="text/css">
		.loginForm{
			/*设置form大小*/
			width:400px;
			height:250px;
			/*背景颜色*/
			background-color:#E1E9EF;
			text-align:center;
			/*内边距*/
			padding:120px 100px;
			/*外边距*/
			margin:120px auto;
			
			font-size:18px;
			border-radius:10px;
		}
		.textInput{
			/*设置文本输入框大小*/
			width:300px;
			height:40px;
			/*内边距*/
			padding:0 35px;
			/*去除边框*/
			border:none;
			background:#F8F9F9;
			font-size:15px;
			box-shadow:0px 1px 1px rgba(255,255,255,0.7),inset 0px 2px 5px #AAAAAA;
			border-radius:5px;
			color:saddlebrown;
		}
		.loginSubmit{
			width:110px;
			height:40px;
			text-align:center;
			border-radius:5px;
			background:#C0C6CB;
			font:16px "黑体";
		}
	</style>
</head>
<body>
	<form action="${ ctx }/LoginServlet" class="loginForm" method="POST">
		<p>
		<span style="font-size:12px;color:red">${ loginErrMessage }</span>
		</p>
		<p>
		用户名：<br/><input type="text" class="textInput" name="userName"/>
		</p>
		<p>
		密码：<br/><input type="password" class="textInput" name="password"/>
		</p>
		<p>
		<input type="submit" value="登录" class="loginSubmit"/>
		</p>
	</form>
</body>
</html>
