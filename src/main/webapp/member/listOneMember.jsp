<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.member.model.MemberVO"%>

<html>
<head>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
<title>單一會員資料</title>
</head>
<body>
	<div class="container">
		<%
		MemberVO memberVO = (MemberVO) request.getAttribute("memberVO");
		%>
		<h3 class="page-title">會員資料頁面</h3>
		<div class="table-wrap">
			<table border="1" class="detail-table">
				<tr>
					<th>會員編號</th>
					<th>會員照片</th>
					<th>會員姓名</th>
					<th>會員信箱</th>
					<th>會員電話</th>
					<th>會員地址</th>
					<th>會員生日</th>
					<th>會員性別</th>
					<th>會員狀態</th>
					<th>建立時間</th>
				</tr>

				<tr>
					<td>${memberVO.memberId}</td>
					<td class="detail-photo-cell"><img class="detail-photo"
						src="<%=request.getContextPath()%>/member/member.do?action=getPicture&memberId=<%=memberVO.getMemberId()%>"
						onerror="this.style.display='none'; this.nextElementSibling.style.display='inline';">
						<span style="display: none;">尚未上傳照片</span></td>
					<td>${memberVO.memberName}</td>
					<td>${memberVO.memberEmail}</td>
					<td>${memberVO.memberPhone}</td>
					<td>${memberVO.memberAddress}</td>
					<td>${memberVO.memberBirthday}</td>
					<td>
						<%
						Integer gender = memberVO.getMemberGender();

						if (gender == 2) {
							out.print("不填寫");
						} else if (gender == 1) {
							out.print("男");
						} else if (gender == 0) {
							out.print("女");
						} else {
							out.print("未知");
						}
						%>
					</td>
					<td>
						<%
						Integer status = memberVO.getMemberStatus();

						if (status == 0) {
							out.print("未啟用");
						} else if (status == 1) {
							out.print("已啟用");
						} else if (status == 2) {
							out.print("停權");
						} else if (status == null) {
							out.print("未知");
						}
						%>
					</td>
					<td class="created-time"><%=memberVO.getCreatedTime() == null ? "" : memberVO.getCreatedTime().toString().substring(0, 19)%></td>
				</tr>
			</table>
		</div>
		<br>

		<div class="link-area">

			<form method="post"
				action="<%=request.getContextPath()%>/member/member.do"
				style="display: inline;">
				<input type="hidden" name="memberId"
					value="<%=memberVO.getMemberId()%>"> <input type="hidden"
					name="action" value="getOne_For_Self_Update"> <input
					type="submit" value="會員修改">
			</form>

			<form method="post"
				action="<%=request.getContextPath()%>/member/member.do"
				style="display: inline;">
				<input type="hidden" name="memberId"
					value="<%=memberVO.getMemberId()%>"> <input type="hidden"
					name="action" value="getOne_For_Update"> <input
					type="submit" value="員工修改">
			</form>

			<br> <br> <a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/select_page.jsp">回查詢頁</a>
			<a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/listAllMember.jsp">查詢全部會員</a>

		</div>

	</div>
</body>
</html>