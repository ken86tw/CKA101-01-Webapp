<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.member.model.MemberVO"%>

<%
MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");
%>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
<meta charset="UTF-8">
<title>修改會員資料</title>
</head>
<body>
	<div class="container">
		<h3 class="page-title">修改會員資料</h3>

		<%
		Map<?, ?> errorMsgs = (Map<?, ?>) request.getAttribute("errorMsgs");

		if (errorMsgs != null && !errorMsgs.isEmpty()) {
		%>

		<div class="error-msg">
			<%
			for (Object msg : errorMsgs.values()) {
			%>
			<div><%=msg%></div>
			<%
			}
			%>
		</div>

		<%
		}
		%>

		<form method="post"
			action="<%=request.getContextPath()%>/member/member.do">

			<input type="hidden" name="action" value="update"> <input
				type="hidden" name="memberId" value="<%=memberVO.getMemberId()%>">

			<p>
				會員編號：
				<%=memberVO.getMemberId()%></p>

			<p>
				會員姓名： <input type="text" name="memberName"
					value="<%=memberVO.getMemberName()%>">
			</p>

			<p>
				會員信箱： <input type="email" name="memberEmail"
					value="<%=memberVO.getMemberEmail()%>">
			</p>

<!-- 			<p> -->
<!-- 				會員密碼： <input type="text" name="memberPassword" -->
<%-- 					value="<%=memberVO.getMemberPassword()%>"> --%>
<!-- 			</p> -->

			<p>
				會員手機： <input type="text" name="memberPhone"
					value="<%=memberVO.getMemberPhone()%>" placeholder="例如：0912345678"
					maxlength="10">
			</p>

			<p>
				會員地址： <input type="text" name="memberAddress"
					value="<%=memberVO.getMemberAddress()%>">
			</p>

			<p>
				會員生日： <input type="date" name="memberBirthday"
					value="<%=memberVO.getMemberBirthday()%>">
			</p>

			<p>
				會員性別： <select name="memberGender">
					<option value="2"
						<%=memberVO.getMemberGender() == 2 ? "selected" : ""%>>不填寫</option>
					<option value="0"
						<%=memberVO.getMemberGender() == 0 ? "selected" : ""%>>女</option>
					<option value="1"
						<%=memberVO.getMemberGender() == 1 ? "selected" : ""%>>男</option>
				</select>
			</p>

			<p>
				會員狀態： <select name="memberStatus">
					<option value="0"
						<%=memberVO.getMemberStatus() == 0 ? "selected" : ""%>>未啟用</option>
					<option value="1"
						<%=memberVO.getMemberStatus() == 1 ? "selected" : ""%>>已啟用</option>
					<option value="2"
						<%=memberVO.getMemberStatus() == 2 ? "selected" : ""%>>停權</option>
				</select>
			</p>

			<input type="submit" value="送出修改">

		</form>

		<br>
		<div class="link-area">

			<form method="post"
				action="<%=request.getContextPath()%>/member/member.do"
				style="display: inline;">
				<input type="hidden" name="memberId"
					value="<%=memberVO.getMemberId()%>"> <input type="hidden"
					name="action" value="getOne_For_Display"> <input
					type="submit" value="回單一會員資料">
			</form>

			<a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/select_page.jsp">回查詢頁</a>
		</div>
	</div>
</body>
</html>