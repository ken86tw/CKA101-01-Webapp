package com.member.controller;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.member.model.MailService;
import com.member.model.MemberService;
import com.member.model.MemberVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

//刪刪改改終於不到一千行了QQ
@MultipartConfig(maxFileSize = 1024 * 1024 * 20, maxRequestSize = 1024 * 1024 * 25)
public class MemberServlet extends HttpServlet {

	//目前還沒架設網域，信箱驗證僅在區網達成，要填我的ip
	private static final String BASE_URL = "http://X.X.X.XX:XXXX";
	
	private static final long MAX_PICTURE_SIZE = 1024 * 1024 * 5;

	private static final String SELECT_PAGE = "/member/select_page.jsp";
	private static final String LIST_ONE_PAGE = "/member/listOneMember.jsp";
	private static final String LIST_ALL_PAGE = "/member/listAllMember.jsp";
	private static final String ADD_PAGE = "/member/addMember.jsp";
	private static final String UPDATE_PAGE = "/member/update_member_input.jsp";
	private static final String SELF_UPDATE_PAGE = "/member/update_self_member_input.jsp";
	private static final String VERIFY_PAGE = "/member/verify_result.jsp";

	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");

		if (isBlank(action)) {
			res.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}

		switch (action) {
			case "getPicture":
				getPicture(req, res);
				break;
			case "getOne_For_Display":
				getOneForDisplay(req, res);
				break;
			case "getOne_By_Email":
				getOneByEmail(req, res);
				break;
			case "getByName":
				getByName(req, res);
				break;
			case "compositeQuery":
				compositeQuery(req, res);
				break;
			case "getOne_For_Update":
				getOneForUpdate(req, res, UPDATE_PAGE, LIST_ALL_PAGE, "查無資料");
				break;
			case "getOne_For_Self_Update":
				getOneForUpdate(req, res, SELF_UPDATE_PAGE, SELECT_PAGE, "查無此會員資料");
				break;
			case "update":
				updateByEmployee(req, res);
				break;
			case "selfUpdate":
				selfUpdate(req, res);
				break;
			case "delete":
				delete(req, res);
				break;
			case "insert":
				insert(req, res);
				break;
			case "verify":
				verify(req, res);
				break;
			default:
				res.sendError(HttpServletResponse.SC_NOT_FOUND);
		}
	}

	private void getPicture(HttpServletRequest req, HttpServletResponse res) throws IOException {
		Integer memberId = parseInteger(req.getParameter("memberId"));
		if (memberId == null) {
			return;
		}

		MemberVO memberVO = new MemberService().getOneMember(memberId);
		if (memberVO == null || memberVO.getMemberPicture() == null) {
			return;
		}

		res.setContentType("image/jpeg");
		res.getOutputStream().write(memberVO.getMemberPicture());
	}

	private void getOneForDisplay(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		Integer memberId = requireInteger(req, errorMsgs, "memberId", "請輸入會員編號", "會員編號格式不正確");

		if (hasErrors(errorMsgs, req, res, SELECT_PAGE)) {
			return;
		}

		MemberVO memberVO = new MemberService().getOneMember(memberId);
		if (memberVO == null) {
			errorMsgs.put("memberId", "查無此會員編號資料");
			forward(req, res, SELECT_PAGE);
			return;
		}

		forwardMember(req, res, memberVO, LIST_ONE_PAGE);
	}

	private void getOneByEmail(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		String memberEmail = requireText(req, errorMsgs, "memberEmail", "會員信箱", "請輸入會員信箱");

		if (hasErrors(errorMsgs, req, res, SELECT_PAGE)) {
			return;
		}

		MemberVO memberVO = new MemberService().getOneMemberByEmail(memberEmail);
		if (memberVO == null) {
			errorMsgs.put("notFound", "查無此會員信箱資料");
			forward(req, res, SELECT_PAGE);
			return;
		}

		forwardMember(req, res, memberVO, LIST_ONE_PAGE);
	}

	private void getByName(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		String memberName = requireText(req, errorMsgs, "memberName", "會員姓名", "請輸入會員姓名");

		if (hasErrors(errorMsgs, req, res, SELECT_PAGE)) {
			return;
		}

		List<MemberVO> list = new MemberService().getByName(memberName);
		if (list == null || list.isEmpty()) {
			errorMsgs.put("memberName", "查無符合姓名的會員資料");
			forward(req, res, SELECT_PAGE);
			return;
		}

		forwardList(req, res, list, LIST_ALL_PAGE);
	}

	private void compositeQuery(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		String memberName = trim(req.getParameter("memberName"));
		String memberEmail = trim(req.getParameter("memberEmail"));
		Integer memberStatus = optionalChoice(req, errorMsgs, "memberStatus", "會員狀態格式不正確");

		if (hasErrors(errorMsgs, req, res, SELECT_PAGE)) {
			return;
		}

		List<MemberVO> list = new MemberService().compositeQuery(memberName, memberEmail, memberStatus);
		if (list == null || list.isEmpty()) {
			errorMsgs.put("notFound", "查無符合條件的會員資料");
			forward(req, res, SELECT_PAGE);
			return;
		}

		forwardList(req, res, list, LIST_ALL_PAGE);
	}

	private void getOneForUpdate(HttpServletRequest req, HttpServletResponse res, String successPage,
			String failurePage, String notFoundMsg) throws ServletException, IOException {

		Map<String, String> errorMsgs = createErrors(req);
		Integer memberId = requireInteger(req, errorMsgs, "memberId", "請輸入會員編號", "會員編號格式不正確");

		if (hasErrors(errorMsgs, req, res, failurePage)) {
			return;
		}

		MemberVO memberVO = new MemberService().getOneMember(memberId);
		if (memberVO == null) {
			errorMsgs.put("memberId", notFoundMsg);
			forward(req, res, failurePage);
			return;
		}

		forwardMember(req, res, memberVO, successPage);
	}

	private void updateByEmployee(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		MemberService memberSvc = new MemberService();

		Integer memberId = requireInteger(req, errorMsgs, "memberId", "會員編號請勿空白", "會員編號格式不正確");
		MemberVO oldMemberVO = getOldMember(memberSvc, memberId, errorMsgs);

		String memberName = requireText(req, errorMsgs, "memberName", "會員姓名", "會員姓名請勿空白");
		String memberEmail = requireText(req, errorMsgs, "memberEmail", "會員信箱", "會員信箱請勿空白");
		String memberPhone = requirePhone(req, errorMsgs);
		String memberAddress = requireText(req, errorMsgs, "memberAddress", "會員地址", "會員地址請勿空白");
		Date memberBirthday = optionalDate(req, errorMsgs);
		Integer memberGender = requiredChoice(req, errorMsgs, "memberGender", "請選擇會員性別", "會員性別格式不正確");
		Integer memberStatus = requiredChoice(req, errorMsgs, "memberStatus", "請選擇會員狀態", "會員狀態格式不正確");
		String memberPassword = oldMemberVO == null ? null : oldMemberVO.getMemberPassword();

		MemberVO memberVO = buildMemberVO(memberId, memberName, memberEmail, memberPassword, memberPhone,
				memberAddress, memberBirthday, memberGender, memberStatus, null);

		if (hasFormErrors(errorMsgs, req, res, memberVO, UPDATE_PAGE)) {
			return;
		}

		try {
			memberVO = memberSvc.updateMember(memberId, memberName, memberEmail, memberPassword, memberPhone,
					memberAddress, memberBirthday, memberGender, memberStatus);
			forwardMember(req, res, memberVO, LIST_ONE_PAGE);
		} catch (RuntimeException e) {
			errorMsgs.put("memberEmail", "修改失敗，可能是信箱重複");
			forwardMember(req, res, memberVO, UPDATE_PAGE);
		}
	}

	private void selfUpdate(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		MemberService memberSvc = new MemberService();

		Integer memberId = requireInteger(req, errorMsgs, "memberId", "會員編號請勿空白", "會員編號格式不正確");
		MemberVO oldMemberVO = getOldMember(memberSvc, memberId, errorMsgs);

		if (oldMemberVO == null) {
			forward(req, res, SELECT_PAGE);
			return;
		}

		String memberEmail = requireText(req, errorMsgs, "memberEmail", "會員信箱", "會員信箱請勿空白");
		String memberName = requireText(req, errorMsgs, "memberName", "會員姓名", "會員姓名請勿空白");
		String memberPhone = requirePhone(req, errorMsgs);
		String memberAddress = requireText(req, errorMsgs, "memberAddress", "會員地址", "會員地址請勿空白");
		String memberPassword = resolveSelfPassword(req, errorMsgs, oldMemberVO.getMemberPassword());
		Integer memberStatus = oldMemberVO.getMemberStatus();
		Date memberBirthday = optionalDate(req, errorMsgs);
		Integer memberGender = requiredChoice(req, errorMsgs, "memberGender", "請選擇會員性別", "會員性別格式不正確");

		if (!oldMemberVO.getMemberEmail().equalsIgnoreCase(memberEmail)) {
			memberStatus = 0;
		}

		byte[] memberPicture = oldMemberVO.getMemberPicture();
		boolean pictureChanged = false;

		String deletePicture = trim(req.getParameter("deletePicture"));

		// 勾選刪除照片時，把資料庫的 MEMBER_PICTURE 改成 NULL
		if ("true".equals(deletePicture)) {
			memberPicture = null;
			pictureChanged = true;
		} else {
			try {
				Part picturePart = req.getPart("memberPicture");

				// 沒有選新照片時，保留原本照片
				if (picturePart != null && picturePart.getSize() > 0) {

					if (picturePart.getSize() > MAX_PICTURE_SIZE) {
						errorMsgs.put("memberPicture", "圖片大小不可超過 5MB");
					} else {
						try (InputStream in = picturePart.getInputStream()) {
							memberPicture = in.readAllBytes();
						}
						pictureChanged = true;
					}
				}

			} catch (IllegalStateException e) {
				errorMsgs.put("memberPicture", "圖片太大，請上傳 5MB 以下的圖片");
			}
		}

		MemberVO memberVO = buildMemberVO(memberId, memberName, memberEmail, memberPassword, memberPhone,
				memberAddress, memberBirthday, memberGender, memberStatus, memberPicture);

		if (hasFormErrors(errorMsgs, req, res, memberVO, SELF_UPDATE_PAGE)) {
			return;
		}

		try {
			memberVO = memberSvc.updateMember(memberId, memberName, memberEmail, memberPassword, memberPhone,
					memberAddress, memberBirthday, memberGender, memberStatus, memberPicture, pictureChanged);
			forwardMember(req, res, memberVO, LIST_ONE_PAGE);
		} catch (RuntimeException e) {
			errorMsgs.put("memberEmail", "修改失敗，可能是信箱重複");
			forwardMember(req, res, memberVO, SELF_UPDATE_PAGE);
		}
	}

	private void delete(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);
		Integer memberId = requireInteger(req, errorMsgs, "memberId", "會員編號請勿空白", "會員編號格式不正確");

		if (hasErrors(errorMsgs, req, res, LIST_ALL_PAGE)) {
			return;
		}

		try {
			new MemberService().deleteMember(memberId);
			res.sendRedirect(req.getContextPath() + LIST_ALL_PAGE);
		} catch (RuntimeException e) {
			errorMsgs.put("delete", "刪除失敗，可能此會員已有相關資料");
			forward(req, res, LIST_ALL_PAGE);
		}
	}

	private void insert(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		Map<String, String> errorMsgs = createErrors(req);

		String memberName = requireText(req, errorMsgs, "memberName", "會員姓名", "會員姓名請勿空白");
		String memberEmail = requireText(req, errorMsgs, "memberEmail", "會員信箱", "會員信箱請勿空白");
		String memberPassword = requireText(req, errorMsgs, "memberPassword", "會員密碼", "會員密碼請勿空白");
		String memberPhone = requirePhone(req, errorMsgs);
		String memberAddress = requireText(req, errorMsgs, "memberAddress", "會員地址", "會員地址請勿空白");
		Date memberBirthday = optionalDate(req, errorMsgs);
		Integer memberGender = requiredChoice(req, errorMsgs, "memberGender", "請選擇會員性別", "會員性別格式不正確");
		Integer memberStatus = 0;
		byte[] memberPicture = readPicture(req, errorMsgs);

		MemberVO memberVO = buildMemberVO(null, memberName, memberEmail, memberPassword, memberPhone,
				memberAddress, memberBirthday, memberGender, memberStatus, memberPicture);

		if (hasFormErrors(errorMsgs, req, res, memberVO, ADD_PAGE)) {
			return;
		}

		MemberService memberSvc = new MemberService();
		try {
			memberVO = memberSvc.addMember(memberName, memberEmail, memberPassword, memberPhone, memberAddress,
					memberBirthday, memberGender, memberStatus, memberPicture);
		} catch (RuntimeException e) {
			errorMsgs.put("memberEmail", "新增失敗，可能是信箱重複");
			forwardMember(req, res, memberVO, ADD_PAGE);
			return;
		}

		sendVerificationMail(req, memberEmail, memberName, memberVO.getVerifyToken());

		MemberVO newMemberVO = memberSvc.getOneMemberByEmail(memberEmail);
		forwardMember(req, res, newMemberVO, LIST_ONE_PAGE);
	}

	private void verify(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String token = trim(req.getParameter("token"));

		if (isBlank(token)) {
			forwardMessage(req, res, "驗證連結無效");
			return;
		}

		MemberService memberSvc = new MemberService();
		MemberVO memberVO = memberSvc.getOneByVerifyToken(token);

		if (memberVO == null) {
			forwardMessage(req, res, "驗證連結不存在，或帳號已經驗證過");
			return;
		}

		Timestamp expireTime = memberVO.getVerifyExpireTime();
		if (expireTime != null && expireTime.before(new Timestamp(System.currentTimeMillis()))) {
			forwardMessage(req, res, "驗證連結已過期，請重新註冊或重新寄送驗證信");
			return;
		}

		memberSvc.activateMember(memberVO.getMemberId());
		forwardMessage(req, res, "會員信箱驗證成功，帳號已啟用");
	}

	private Map<String, String> createErrors(HttpServletRequest req) {
		Map<String, String> errorMsgs = new LinkedHashMap<String, String>();
		req.setAttribute("errorMsgs", errorMsgs);
		return errorMsgs;
	}

	private boolean hasErrors(Map<String, String> errorMsgs, HttpServletRequest req, HttpServletResponse res,
			String page) throws ServletException, IOException {
		if (errorMsgs.isEmpty()) {
			return false;
		}
		forward(req, res, page);
		return true;
	}

	private boolean hasFormErrors(Map<String, String> errorMsgs, HttpServletRequest req, HttpServletResponse res,
			MemberVO memberVO, String page) throws ServletException, IOException {
		if (errorMsgs.isEmpty()) {
			return false;
		}
		forwardMember(req, res, memberVO, page);
		return true;
	}

	private void forward(HttpServletRequest req, HttpServletResponse res, String page) throws ServletException, IOException {
		RequestDispatcher view = req.getRequestDispatcher(page);
		view.forward(req, res);
	}

	private void forwardMember(HttpServletRequest req, HttpServletResponse res, MemberVO memberVO, String page)
			throws ServletException, IOException {
		req.setAttribute("memberVO", memberVO);
		forward(req, res, page);
	}

	private void forwardList(HttpServletRequest req, HttpServletResponse res, List<MemberVO> list, String page)
			throws ServletException, IOException {
		req.setAttribute("list", list);
		forward(req, res, page);
	}

	private void forwardMessage(HttpServletRequest req, HttpServletResponse res, String message)
			throws ServletException, IOException {
		req.setAttribute("message", message);
		forward(req, res, VERIFY_PAGE);
	}

	private String requireText(HttpServletRequest req, Map<String, String> errorMsgs, String paramName,
			String fieldName, String emptyMsg) {
		String value = trim(req.getParameter(paramName));
		if (isBlank(value)) {
			errorMsgs.put(paramName, emptyMsg == null ? fieldName + "請勿空白" : emptyMsg);
		}
		return value;
	}

	private String requirePhone(HttpServletRequest req, Map<String, String> errorMsgs) {
		String memberPhone = trim(req.getParameter("memberPhone"));
		if (isBlank(memberPhone)) {
			errorMsgs.put("memberPhone", "會員手機請勿空白");
		} else if (!memberPhone.matches("^09\\d{8}$")) {
			errorMsgs.put("memberPhone", "手機格式錯誤，請輸入 09 開頭的 10 碼手機號碼");
		}
		return memberPhone;
	}

	private Integer requireInteger(HttpServletRequest req, Map<String, String> errorMsgs, String paramName,
			String emptyMsg, String formatMsg) {
		String value = trim(req.getParameter(paramName));
		if (isBlank(value)) {
			errorMsgs.put(paramName, emptyMsg);
			return null;
		}
		Integer result = parseInteger(value);
		if (result == null) {
			errorMsgs.put(paramName, formatMsg);
		}
		return result;
	}

	private Integer requiredChoice(HttpServletRequest req, Map<String, String> errorMsgs, String paramName,
			String emptyMsg, String formatMsg) {
		String value = trim(req.getParameter(paramName));
		if (isBlank(value)) {
			errorMsgs.put(paramName, emptyMsg);
			return null;
		}
		Integer result = parseInteger(value);
		if (!isValidChoice(result)) {
			errorMsgs.put(paramName, formatMsg);
		}
		return result;
	}

	private Integer optionalChoice(HttpServletRequest req, Map<String, String> errorMsgs, String paramName,
			String formatMsg) {
		String value = trim(req.getParameter(paramName));
		if (isBlank(value)) {
			return null;
		}
		Integer result = parseInteger(value);
		if (!isValidChoice(result)) {
			errorMsgs.put(paramName, formatMsg);
		}
		return result;
	}

	private Date optionalDate(HttpServletRequest req, Map<String, String> errorMsgs) {
		String birthdayStr = trim(req.getParameter("memberBirthday"));
		if (isBlank(birthdayStr)) {
			return null;
		}
		try {
			return Date.valueOf(birthdayStr);
		} catch (IllegalArgumentException e) {
			errorMsgs.put("memberBirthday", "會員生日格式不正確");
			return null;
		}
	}

	private byte[] readPicture(HttpServletRequest req, Map<String, String> errorMsgs)
			throws IOException, ServletException {
		try {
			Part picturePart = req.getPart("memberPicture");
			if (picturePart == null || picturePart.getSize() == 0) {
				return null;
			}
			if (picturePart.getSize() > MAX_PICTURE_SIZE) {
				errorMsgs.put("memberPicture", "圖片大小不可超過 5MB");
				return null;
			}
			try (InputStream in = picturePart.getInputStream()) {
				return in.readAllBytes();
			}
		} catch (IllegalStateException e) {
			errorMsgs.put("memberPicture", "圖片太大，請上傳 5MB 以下的圖片");
			return null;
		}
	}

	private MemberVO getOldMember(MemberService memberSvc, Integer memberId, Map<String, String> errorMsgs) {
		if (memberId == null) {
			return null;
		}
		MemberVO oldMemberVO = memberSvc.getOneMember(memberId);
		if (oldMemberVO == null) {
			errorMsgs.put("memberId", "查無此會員資料");
		}
		return oldMemberVO;
	}

	private String resolveSelfPassword(HttpServletRequest req, Map<String, String> errorMsgs, String oldPassword) {
		String memberPassword = trim(req.getParameter("memberPassword"));
		String confirmPassword = trim(req.getParameter("confirmPassword"));

		if (isBlank(memberPassword)) {
			return oldPassword;
		}
		if (isBlank(confirmPassword)) {
			errorMsgs.put("confirmPassword", "請再次輸入新密碼");
		} else if (!memberPassword.equals(confirmPassword)) {
			errorMsgs.put("confirmPassword", "兩次輸入的密碼不一致");
		}
		return memberPassword;
	}

	private MemberVO buildMemberVO(Integer memberId, String memberName, String memberEmail, String memberPassword,
			String memberPhone, String memberAddress, Date memberBirthday, Integer memberGender, Integer memberStatus,
			byte[] memberPicture) {
		MemberVO memberVO = new MemberVO();
		memberVO.setMemberId(memberId);
		memberVO.setMemberName(memberName);
		memberVO.setMemberEmail(memberEmail);
		memberVO.setMemberPassword(memberPassword);
		memberVO.setMemberPhone(memberPhone);
		memberVO.setMemberAddress(memberAddress);
		memberVO.setMemberBirthday(memberBirthday);
		memberVO.setMemberGender(memberGender);
		memberVO.setMemberStatus(memberStatus);
		memberVO.setMemberPicture(memberPicture);
		return memberVO;
	}

	private void sendVerificationMail(HttpServletRequest req, String memberEmail, String memberName, String verifyToken) {
		try {
			String verifyLink = BASE_URL + req.getContextPath() + "/member/member.do?action=verify&token=" + verifyToken;
			System.out.println("會員驗證連結：");
			System.out.println(verifyLink);

			MailService mailService = new MailService();
			mailService.sendVerificationMail(memberEmail, memberName, verifyLink);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("會員新增成功，但驗證信寄送失敗");
		}
	}

	private Integer parseInteger(String value) {
		try {
			return Integer.valueOf(trim(value));
		} catch (Exception e) {
			return null;
		}
	}

	private boolean isValidChoice(Integer value) {
		return value != null && (value == 0 || value == 1 || value == 2);
	}

	private String trim(String value) {
		return value == null ? null : value.trim();
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().length() == 0;
	}
}
