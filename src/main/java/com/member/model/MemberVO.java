package com.member.model;

import java.sql.Date;
import java.sql.Timestamp;

public class MemberVO implements java.io.Serializable {
    private Integer memberId;
    private String memberName;
    private String memberEmail;
    private String memberPassword;
    private String memberPhone;
    private String memberAddress;
    private Date memberBirthday;
    private Integer memberGender;
    private byte[] memberPicture;
    private Integer memberStatus;
    private Timestamp createdTime;
    private String resetToken;
    private Timestamp resetExpireTime;
    private String verifyToken;
    private java.sql.Timestamp verifyExpireTime;

    public Integer getMemberId() {
        return memberId;
    }

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getMemberEmail() {
        return memberEmail;
    }

    public void setMemberEmail(String memberEmail) {
        this.memberEmail = memberEmail;
    }

    public String getMemberPassword() {
        return memberPassword;
    }

    public void setMemberPassword(String memberPassword) {
        this.memberPassword = memberPassword;
    }

    public String getMemberPhone() {
        return memberPhone;
    }

    public void setMemberPhone(String memberPhone) {
        this.memberPhone = memberPhone;
    }

    public String getMemberAddress() {
        return memberAddress;
    }

    public void setMemberAddress(String memberAddress) {
        this.memberAddress = memberAddress;
    }

    public Date getMemberBirthday() {
        return memberBirthday;
    }

    public void setMemberBirthday(Date memberBirthday) {
        this.memberBirthday = memberBirthday;
    }

    public Integer getMemberGender() {
        return memberGender;
    }

    public void setMemberGender(Integer memberGender) {
        this.memberGender = memberGender;
    }

    public byte[] getMemberPicture() {
        return memberPicture;
    }

    public void setMemberPicture(byte[] memberPicture) {
        this.memberPicture = memberPicture;
    }

    public Integer getMemberStatus() {
        return memberStatus;
    }

    public void setMemberStatus(Integer memberStatus) {
        this.memberStatus = memberStatus;
    }

    public Timestamp getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(Timestamp createdTime) {
        this.createdTime = createdTime;
    }

    public String getResetToken() {
        return resetToken;
    }

    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }

    public Timestamp getResetExpireTime() {
        return resetExpireTime;
    }

    public void setResetExpireTime(Timestamp resetExpireTime) {
        this.resetExpireTime = resetExpireTime;
    }
    
    public String getVerifyToken() {
        return verifyToken;
    }

    public void setVerifyToken(String verifyToken) {
        this.verifyToken = verifyToken;
    }

    public Timestamp getVerifyExpireTime() {
        return verifyExpireTime;
    }

    public void setVerifyExpireTime(Timestamp verifyExpireTime) {
        this.verifyExpireTime = verifyExpireTime;
    }
    
}