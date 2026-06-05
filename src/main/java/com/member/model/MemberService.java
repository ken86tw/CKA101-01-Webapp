package com.member.model;

import java.sql.Date;
import java.util.List;

public class MemberService {

	private MemberDAO_interface dao;

	public MemberService() {
		dao = new MemberJDBCDAO();
	}

	public MemberVO addMember(String memberName, String memberEmail, String memberPassword, String memberPhone,
			String memberAddress, Date memberBirthday, Integer memberGender, Integer memberStatus,
			byte[] memberPicture) {

		MemberVO memberVO = new MemberVO();

		memberVO.setMemberName(memberName);
		memberVO.setMemberEmail(memberEmail);
		memberVO.setMemberPassword(memberPassword);
		memberVO.setMemberPhone(memberPhone);
		memberVO.setMemberAddress(memberAddress);
		memberVO.setMemberBirthday(memberBirthday);
		memberVO.setMemberGender(memberGender);
		memberVO.setMemberStatus(memberStatus);
		memberVO.setMemberPicture(memberPicture);
		String verifyToken = java.util.UUID.randomUUID().toString();

//        java.sql.Timestamp verifyExpireTime =
//                new java.sql.Timestamp(System.currentTimeMillis() + 24 * 60 * 60 * 1000);
		java.sql.Timestamp verifyExpireTime = new java.sql.Timestamp(System.currentTimeMillis() + 10 * 60 * 1000);

		memberVO.setVerifyToken(verifyToken);
		memberVO.setVerifyExpireTime(verifyExpireTime);

		dao.insert(memberVO);

		return memberVO;
	}

	public MemberVO updateMember(Integer memberId, String memberName, String memberEmail, String memberPassword,
			String memberPhone, String memberAddress, Date memberBirthday, Integer memberGender, Integer memberStatus) {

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

		dao.update(memberVO);

		return dao.findByPrimaryKey(memberId);
	}

	// 修改會員資料，並依照 pictureChanged 判斷是否要更新會員照片
	public MemberVO updateMember(Integer memberId, String memberName, String memberEmail, String memberPassword,
			String memberPhone, String memberAddress, Date memberBirthday, Integer memberGender, Integer memberStatus,
			byte[] memberPicture, boolean pictureChanged) {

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

		// 先更新一般會員資料
		dao.update(memberVO);

		// 只有使用者有更換照片或刪除照片時，才更新 MEMBER_PICTURE
		if (pictureChanged) {
			dao.updatePicture(memberId, memberPicture);
		}

		return dao.findByPrimaryKey(memberId);
	}

	public void deleteMember(Integer memberId) {
		dao.delete(memberId);
	}

	public MemberVO getOneMember(Integer memberId) {
		return dao.findByPrimaryKey(memberId);
	}

	public MemberVO getOneMemberByEmail(String memberEmail) {
		return dao.findByEmail(memberEmail);
	}

	public MemberVO getOneByVerifyToken(String verifyToken) {
		return dao.findByVerifyToken(verifyToken);
	}

	public void activateMember(Integer memberId) {
		dao.activateMember(memberId);
	}

	public List<MemberVO> getAll() {
		return dao.getAll();
	}
	
	public List<MemberVO> getByName(String memberName) {
	    return dao.getByName(memberName);
	}
	
	public List<MemberVO> compositeQuery(String memberName, String memberEmail, Integer memberStatus) {
	    return dao.compositeQuery(memberName, memberEmail, memberStatus);
	}
//    public static void main(String[] args) {
//
//        MemberService memberSvc = new MemberService();
//
//        // 查詢單一會員
//        MemberVO memberVO = memberSvc.getOneMember(1);
//
//        if (memberVO != null) {
//            System.out.println(memberVO.getMemberId());
//            System.out.println(memberVO.getMemberName());
//            System.out.println(memberVO.getMemberEmail());
//            System.out.println(memberVO.getMemberPhone());
//        } else {
//            System.out.println("查無資料");
//        }
//
//        System.out.println("---------------------");
//
//        // 查詢全部會員
//        List<MemberVO> list = memberSvc.getAll();
//
//        for (MemberVO member : list) {
//            System.out.print(member.getMemberId() + ", ");
//            System.out.print(member.getMemberName() + ", ");
//            System.out.print(member.getMemberEmail() + ", ");
//            System.out.println(member.getMemberPhone());
//        }
//    }
}