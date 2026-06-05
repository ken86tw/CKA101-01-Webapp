<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<html>
<head>
<link rel="stylesheet"
	href="<%=request.getContextPath()%>/css/member.css">
<title>註冊會員</title>
<style>
.required-star {
	color: red;
	font-weight: bold;
	margin-right: 4px;
}

.form-hint {
	color: #777777;
	font-size: 13px;
	margin-left: 8px;
}
</style>
</head>
<body>
	<div class="container">
		<h3 class="page-title">註冊會員資料</h3>

		<form method="post"
			action="<%=request.getContextPath()%>/member/member.do"
			enctype="multipart/form-data">

			<span class="required-star">*</span>會員姓名： <input type="text"
				name="memberName" value="${memberVO.memberName}"> <span
				style="color: red;">${errorMsgs.memberName}</span> <br> <br>
			<span class="required-star">*</span>會員信箱： <input type="email"
				name="memberEmail" value="${memberVO.memberEmail}"> <span
				style="color: red;">${errorMsgs.memberEmail}</span> <br> <br>
			<span class="required-star">*</span>會員密碼： <input type="password"
				name="memberPassword" value="${memberVO.memberPassword}"> <span
				style="color: red;">${errorMsgs.memberPassword}</span> <br> <br>
			<span class="required-star">*</span>會員手機： <input type="text"
				name="memberPhone" value="${memberVO.memberPhone}"
				placeholder="例如：0912345678" maxlength="10"> <span
				style="color: red;">${errorMsgs.memberPhone}</span> <br> <br>
			<span class="required-star">*</span>會員地址： <input type="text"
				name="memberAddress" value="${memberVO.memberAddress}"> <span
				style="color: red;">${errorMsgs.memberAddress}</span> <br> <br>
			會員生日： <input type="date" name="memberBirthday"
				value="${memberVO.memberBirthday}"> <span
				style="color: red;">${errorMsgs.memberBirthday}</span> <br> <br>

			<p>
				會員照片： <input type="file" name="memberPicture" accept="image/*">
				<span class="form-hint">請上傳 5MB 以下的圖片</span> <span
					style="color: red;">${errorMsgs.memberPicture}</span>
			</p>

			<br> 會員性別： <select name="memberGender">
				<option value="2" ${memberVO.memberGender == 2 ? "selected" : ""}>不填寫</option>
				<option value="0" ${memberVO.memberGender == 0 ? "selected" : ""}>女</option>
				<option value="1" ${memberVO.memberGender == 1 ? "selected" : ""}>男</option>
			</select> <span style="color: red;">${errorMsgs.memberGender}</span> <br>
			<br> <input type="hidden" name="action" value="insert">
			<input type="submit" value="新增會員">

		</form>

		<br>
		<div class="link-area">
			<a class="btn btn-secondary"
				href="<%=request.getContextPath()%>/member/select_page.jsp">回查詢頁</a>
		</div>
	</div>
</body>
</html>