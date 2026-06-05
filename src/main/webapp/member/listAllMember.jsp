<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.member.model.*"%>

<%
List<MemberVO> list = (List<MemberVO>) request.getAttribute("list");
String keepQuery = request.getParameter("keepQuery");

if (list != null) {
	session.setAttribute("memberQueryList", list);
} else if ("true".equals(keepQuery)) {
	list = (List<MemberVO>) session.getAttribute("memberQueryList");
}

if (list == null) {
	MemberService memberSvc = new MemberService();
	list = memberSvc.getAll();
	session.setAttribute("memberQueryList", list);
}

pageContext.setAttribute("list", list);

/* 分頁設定 */
int rowsPerPage = 5;
int rowNumber = list.size();

int pageNumber = (rowNumber + rowsPerPage - 1) / rowsPerPage;
if (pageNumber == 0) {
	pageNumber = 1;
}

int whichPage = 1;
try {
	String whichPageStr = request.getParameter("whichPage");
	if (whichPageStr != null && whichPageStr.trim().length() != 0) {
		whichPage = Integer.parseInt(whichPageStr);
	}
} catch (Exception e) {
	whichPage = 1;
}

if (whichPage < 1) {
	whichPage = 1;
}

if (whichPage > pageNumber) {
	whichPage = pageNumber;
}

int pageIndex = (whichPage - 1) * rowsPerPage;
int lastIndex = pageIndex + rowsPerPage;

if (lastIndex > rowNumber) {
	lastIndex = rowNumber;
}
%>

<html>
<head>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
<title>所有會員資料</title>

</head>
<body>
	<div class="container">
		<h3 class="page-title">所有會員資料</h3>

		<p>
			共查到
			<%=rowNumber%>
			筆，目前第
			<%=whichPage%>
			/
			<%=pageNumber%>
			頁
		</p>

		<div class="table-wrap">

			<table border="1" class="member-table">
				<tr>
					<th>查看詳細</th>
					<th>員工修改</th>
					<!-- 					<th>會員修改</th> -->
					<th>刪除</th>
					<th>會員照片</th>
					<th>會員編號</th>
					<th>會員姓名</th>
					<th>會員信箱</th>
					<th>會員電話</th>
					<!-- 					<th>會員地址</th> -->
					<th>會員生日</th>
					<th>會員性別</th>
					<th>會員狀態</th>
					<th>建立時間</th>
				</tr>

				<%
				for (int i = pageIndex; i < lastIndex; i++) {
					MemberVO memberVO = list.get(i);
				%>

				<tr>
					<td class="action-cell">
						<form method="post"
							action="<%=request.getContextPath()%>/member/member.do">
							<input type="hidden" name="memberId"
								value="<%=memberVO.getMemberId()%>"> <input
								type="hidden" name="action" value="getOne_For_Display">
							<input type="submit" value="查看詳細">
						</form>
					</td>

					<td class="action-cell">
						<form method="post"
							action="<%=request.getContextPath()%>/member/member.do">
							<input type="hidden" name="memberId"
								value="<%=memberVO.getMemberId()%>"> <input
								type="hidden" name="action" value="getOne_For_Update"> <input
								type="submit" value="員工修改">
						</form>
					</td>

<!-- 					<td class="action-cell"> -->
<!-- 						<form method="post" -->
<%-- 							action="<%=request.getContextPath()%>/member/member.do"> --%>
<!-- 							<input type="hidden" name="memberId" -->
<%-- 								value="<%=memberVO.getMemberId()%>"> <input --%>
<!-- 								type="hidden" name="action" value="getOne_For_Self_Update"> -->
<!-- 							<input type="submit" value="會員修改"> -->
<!-- 						</form> -->
<!-- 					</td> -->

					<td class="action-cell">
						<form method="post"
							action="<%=request.getContextPath()%>/member/member.do"
							onsubmit="return confirm('確定要刪除這位會員嗎？');">
							<input type="hidden" name="memberId"
								value="<%=memberVO.getMemberId()%>"> <input
								type="hidden" name="action" value="delete"> <input
								type="submit" value="刪除" class="btn-danger">
						</form>
					</td>

					<td class="photo-cell"><img class="member-photo"
						src="<%=request.getContextPath()%>/member/member.do?action=getPicture&memberId=<%=memberVO.getMemberId()%>"
						onerror="this.style.display='none'; this.nextElementSibling.style.display='inline';">
						<span style="display: none;">無照片</span></td>

					<td><%=memberVO.getMemberId()%></td>
					<td><%=memberVO.getMemberName()%></td>
					<td><%=memberVO.getMemberEmail()%></td>
					<td><%=memberVO.getMemberPhone()%></td>
					<%-- 					<td><%=memberVO.getMemberAddress()%></td> --%>
					<td><%=memberVO.getMemberBirthday()%></td>

					<td>
						<%
						Integer gender = memberVO.getMemberGender();

						if (gender == null) {
							out.print("未知");
						} else if (gender == 2) {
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

						if (status == null) {
							out.print("未知");
						} else if (status == 0) {
							out.print("未啟用");
						} else if (status == 1) {
							out.print("已啟用");
						} else if (status == 2) {
							out.print("停權");
						} else {
							out.print("未知");
						}
						%>
					</td>

					<td class="created-time"><%=memberVO.getCreatedTime() == null ? "" : memberVO.getCreatedTime().toString().substring(0, 19)%>
					</td>
				</tr>

				<%
				}
				%>
			</table>

			<br>

			<%
			if (whichPage > 1) {
			%>
			<a href="listAllMember.jsp?whichPage=1&keepQuery=true">第一頁</a> <a
				href="listAllMember.jsp?whichPage=<%=whichPage - 1%>&keepQuery=true">上一頁</a>
			<%
			} else {
			%>
			第一頁 上一頁
			<%
			}
			%>

			第
			<%=whichPage%>
			頁 / 共
			<%=pageNumber%>
			頁

			<%
			if (whichPage < pageNumber) {
			%>
			<a
				href="listAllMember.jsp?whichPage=<%=whichPage + 1%>&keepQuery=true">下一頁</a>
			<a href="listAllMember.jsp?whichPage=<%=pageNumber%>&keepQuery=true">最後一頁</a>
			<%
			} else {
			%>
			下一頁 最後一頁
			<%
			}
			%>

			<br> <br>

			<form method="get" action="listAllMember.jsp">
				<select name="whichPage">
					<%
					for (int i = 1; i <= pageNumber; i++) {
					%>
					<option value="<%=i%>" <%=i == whichPage ? "selected" : ""%>>
						跳至第
						<%=i%> 頁
					</option>
					<%
					}
					%>
				</select> <input type="hidden" name="keepQuery" value="true"> <input
					type="submit" value="確定">
			</form>

		</div>

		<br>

		<div class="link-area">
			<a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/select_page.jsp">回查詢頁</a>
		</div>
	</div>
</body>
</html>