<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.member.model.MemberVO"%>

<%
MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");

if (memberVO == null) {
	response.sendRedirect(request.getContextPath() + "/member/select_page.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>會員修改資料</title>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
</head>

<body>

	<div class="container">

		<h3 class="page-title">會員修改資料</h3>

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

		<div class="form-block">

			<form method="post"
				action="<%=request.getContextPath()%>/member/member.do"
				enctype="multipart/form-data">

				<input type="hidden" name="action" value="selfUpdate"> <input
					type="hidden" name="memberId" value="<%=memberVO.getMemberId()%>">

				<p>
					會員編號：
					<%=memberVO.getMemberId()%>
				</p>

				<p>
					會員信箱：<input type="email" name="memberEmail"
						value="<%=memberVO.getMemberEmail()%>">
				</p>

				<p>
					會員新密碼： <input type="password" name="memberPassword"
						placeholder="不修改請留空">
				</p>

				<p>
					確認新密碼： <input type="password" name="confirmPassword"
						placeholder="不修改請留空">
				</p>

				<p>
					會員姓名： <input type="text" name="memberName"
						value="<%=memberVO.getMemberName()%>">
				</p>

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
					會員性別：
					<%
				Integer gender = memberVO.getMemberGender();
				%>
					<select name="memberGender">
						<option value="2"
							<%=Integer.valueOf(2).equals(gender) ? "selected" : ""%>>不填寫</option>
						<option value="0"
							<%=Integer.valueOf(0).equals(gender) ? "selected" : ""%>>女</option>
						<option value="1"
							<%=Integer.valueOf(1).equals(gender) ? "selected" : ""%>>男</option>
					</select>
				</p>

				<p>
					目前照片： <br> <img class="member-photo"
						src="<%=request.getContextPath()%>/member/member.do?action=getPicture&memberId=<%=memberVO.getMemberId()%>"
						onerror="this.style.display='none'; this.nextElementSibling.style.display='inline';">
					<span style="display: none;">目前沒有照片</span>
				</p>

				<p>
					更換照片： <input type="file" name="memberPicture" accept="image/*">
					<br> <span style="font-size: 13px; color: #777;">圖片大小不可超過
						5MB，不更換請留空</span>
				</p>

				<p>

					<label class="checkbox-label"> <input type="checkbox"
						name="deletePicture" value="true"> 刪除目前照片
					</label>
				</p>


				<input type="submit" value="送出修改">

			</form>

		</div>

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