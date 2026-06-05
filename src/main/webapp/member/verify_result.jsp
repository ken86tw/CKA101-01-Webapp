<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html>
<head>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
<title>會員驗證結果</title>
</head>
<body>
	<div class="container">
		<h3 class="page-title">會員驗證結果</h3>

		<p style="color: blue;">${message}</p>

		<br> <a
			href="<%=request.getContextPath()%>/member/select_page.jsp">回會員查詢頁</a>
		<br> <a
			href="<%=request.getContextPath()%>/member/listAllMember.jsp">查看全部會員</a>
	</div>
</body>
</html>