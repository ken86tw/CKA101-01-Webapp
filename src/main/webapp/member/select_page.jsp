<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.member.model.MemberVO"%>
<%@ page import="com.member.model.MemberService"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>會員查詢</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
</head>

<body>
	<%
	MemberService memberSvcForSelect = new MemberService();
	List<MemberVO> memberListForSelect = memberSvcForSelect.getAll();
	%>
	<div class="container">

		<h3 class="page-title">會員資料查詢</h3>

		<%
		Map<String, String> errorMsgs = (Map<String, String>) request.getAttribute("errorMsgs");
		if (errorMsgs != null && !errorMsgs.isEmpty()) {
		%>
		<div class="error-msg">
			<%
			for (String msg : errorMsgs.values()) {
			%>
			<div><%=msg%></div>
			<%
			}
			%>
		</div>
		<%
		}
		%>

		<div class="form-block">
			<form class="inline-form" method="post"
				action="<%=request.getContextPath()%>/member/member.do">

				<div class="form-row">
					<label>會員編號：</label> <input type="text" name="memberId">
				</div>

				<input type="hidden" name="action" value="getOne_For_Display">
				<input type="submit" value="用會員編號查詢">
			</form>
			<br>
			<div>
				<form method="post"
					action="<%=request.getContextPath()%>/member/member.do">
					<b>選擇會員編號:</b>
					<select name="memberId">
						<%
						for (MemberVO memberVO : memberListForSelect) {
						%>
						<option value="<%=memberVO.getMemberId()%>">
							<%=memberVO.getMemberId()%>
						</option>
						<%
						}
						%>
					</select> <input type="hidden" name="action" value="getOne_For_Display">
					<input type="submit" value="送出">
				</form>
			</div>
		</div>



		<div class="form-block">
			<form class="inline-form" method="post"
				action="<%=request.getContextPath()%>/member/member.do">

				<div class="form-row">
					<label>會員信箱：</label> <input type="email" name="memberEmail">
				</div>

				<input type="hidden" name="action" value="getOne_By_Email">
				<input type="submit" value="用會員信箱查詢">
			</form>
		</div>

		<div class="form-block">
			<form class="inline-form" method="post"
				action="<%=request.getContextPath()%>/member/member.do">

				<div class="form-row">
					<label>會員姓名：</label> <input type="text" name="memberName">
					<span class="field-error">${errorMsgs.memberName}</span>
				</div>

				<input type="hidden" name="action" value="getByName"> <input
					type="submit" value="用會員姓名查詢">
			</form>
			<br>
			<div>
				<form method="post"
					action="<%=request.getContextPath()%>/member/member.do">
					<b>選擇會員姓名:</b> <select name="memberName">
						<%
						for (MemberVO memberVO : memberListForSelect) {
						%>
						<option value="<%=memberVO.getMemberName()%>">
							<%=memberVO.getMemberName()%>
						</option>
						<%
						}
						%>
					</select> <input type="hidden" name="action" value="getByName"> <input
						type="submit" value="送出">
				</form>
			</div>

		</div>
		<br>
		<li>
			<form method="post"
				action="<%=request.getContextPath()%>/member/member.do">
				<b>選擇會員狀態:</b> <select name="memberStatus">
					<option value="0">未啟用</option>
					<option value="1">已啟用</option>
					<option value="2">停權</option>
				</select> <input type="hidden" name="action" value="compositeQuery">
				<input type="submit" value="送出">
			</form>
		</li>

		<div class="link-area">
			<a class="btn"
				href="<%=request.getContextPath()%>/member/addMember.jsp">新增會員</a> <a
				class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/listAllMember.jsp">查詢全部會員</a>
		</div>

		<br>

		<!-- 		<h3>複合查詢</h3> -->

		<!-- 		<form method="post" -->
		<%-- 			action="<%=request.getContextPath()%>/member/member.do"> --%>
		<!-- 			會員姓名： <input type="text" name="memberName"> <br> -->
		<!-- 			<br> 會員信箱： <input type="text" name="memberEmail"> <br> -->
		<!-- 			<br> 會員狀態： <select name="memberStatus"> -->
		<!-- 				<option value="">全部</option> -->
		<!-- 				<option value="0">未啟用</option> -->
		<!-- 				<option value="1">已啟用</option> -->
		<!-- 				<option value="2">停權</option> -->
		<!-- 			</select> <br> -->
		<!-- 			<br> <input type="hidden" name="action" value="compositeQuery"> -->
		<!-- 			<input type="submit" value="複合查詢"> -->
		<!-- 		</form> -->

	</div>

</body>
</html>