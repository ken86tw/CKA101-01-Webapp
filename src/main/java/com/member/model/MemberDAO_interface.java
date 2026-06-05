package com.member.model;

import java.util.List;

public interface MemberDAO_interface {
    public void insert(MemberVO memberVO);
    public void update(MemberVO memberVO);
    public void delete(Integer memberId);
    public MemberVO findByPrimaryKey(Integer memberId);
    public MemberVO findByEmail(String memberEmail);
    public List<MemberVO> getAll();
    public List<MemberVO> getByName(String memberName);
    public List<MemberVO> compositeQuery(String memberName, String memberEmail, Integer memberStatus);
    public MemberVO findByVerifyToken(String verifyToken);
    public void activateMember(Integer memberId);
    public void updatePicture(Integer memberId, byte[] memberPicture);
}