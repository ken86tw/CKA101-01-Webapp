package com.member.model;

import java.sql.*;
import java.util.*;

public class MemberJDBCDAO implements MemberDAO_interface {

	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/HOTEL_DEMO?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "123456";

	private static final String INSERT_STMT = "INSERT INTO MEMBERS "
			+ "(MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, MEMBER_ADDRESS, "
			+ "MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_PICTURE, MEMBER_STATUS, VERIFY_TOKEN, VERIFY_EXPIRE_TIME) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

	private static final String UPDATE = "UPDATE MEMBERS SET "
			+ "MEMBER_NAME=?, MEMBER_EMAIL=?, MEMBER_PASSWORD=?, MEMBER_PHONE=?, MEMBER_ADDRESS=?, "
			+ "MEMBER_BIRTHDAY=?, MEMBER_GENDER=?, MEMBER_STATUS=? " + "WHERE MEMBER_ID=?";

	private static final String UPDATE_PICTURE = "UPDATE MEMBERS SET MEMBER_PICTURE=? WHERE MEMBER_ID=?";

	private static final String DELETE = "DELETE FROM MEMBERS WHERE MEMBER_ID=?";

	private static final String GET_ALL_STMT = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, "
			+ "MEMBER_ADDRESS, MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_STATUS, CREATED_TIME, "
			+ "RESET_TOKEN, RESET_EXPIRE_TIME, VERIFY_TOKEN, VERIFY_EXPIRE_TIME " + "FROM MEMBERS ORDER BY MEMBER_ID";

	private static final String GET_BY_NAME_STMT = "SELECT * FROM MEMBERS WHERE MEMBER_NAME LIKE ? ORDER BY MEMBER_ID";

	private static final String GET_ONE_STMT = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, "
			+ "MEMBER_ADDRESS, MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_PICTURE, MEMBER_STATUS, CREATED_TIME, "
			+ "RESET_TOKEN, RESET_EXPIRE_TIME, VERIFY_TOKEN, VERIFY_EXPIRE_TIME " + "FROM MEMBERS WHERE MEMBER_ID = ?";

	private static final String GET_ONE_BY_EMAIL_STMT = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, "
			+ "MEMBER_ADDRESS, MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_STATUS, CREATED_TIME, "
			+ "RESET_TOKEN, RESET_EXPIRE_TIME, VERIFY_TOKEN, VERIFY_EXPIRE_TIME "
			+ "FROM MEMBERS WHERE MEMBER_EMAIL = ?";

	private static final String GET_ONE_BY_VERIFY_TOKEN = "SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, "
			+ "MEMBER_ADDRESS, MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_STATUS, CREATED_TIME, "
			+ "RESET_TOKEN, RESET_EXPIRE_TIME, VERIFY_TOKEN, VERIFY_EXPIRE_TIME "
			+ "FROM MEMBERS WHERE VERIFY_TOKEN = ?";

	private static final String ACTIVATE_MEMBER = "UPDATE MEMBERS SET MEMBER_STATUS = 1, VERIFY_TOKEN = NULL, VERIFY_EXPIRE_TIME = NULL "
			+ "WHERE MEMBER_ID = ?";

	@Override
	public MemberVO findByPrimaryKey(Integer memberId) {

		MemberVO memberVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_STMT);

			pstmt.setInt(1, memberId);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberPicture(rs.getBytes("MEMBER_PICTURE"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return memberVO;
	}

	@Override
	public MemberVO findByEmail(String memberEmail) {

		MemberVO memberVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_BY_EMAIL_STMT);

			pstmt.setString(1, memberEmail);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return memberVO;
	}

	@Override
	public List<MemberVO> getAll() {

		List<MemberVO> list = new ArrayList<MemberVO>();
		MemberVO memberVO = null;

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ALL_STMT);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));

				list.add(memberVO);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return list;
	}

	@Override
	public List<MemberVO> getByName(String memberName) {
		List<MemberVO> list = new ArrayList<MemberVO>();
		MemberVO memberVO = null;

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_BY_NAME_STMT);

			pstmt.setString(1, "%" + memberName + "%");

			rs = pstmt.executeQuery();

			while (rs.next()) {
				memberVO = new MemberVO();

				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberPicture(rs.getBytes("MEMBER_PICTURE"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));

				list.add(memberVO);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return list;
	}

	@Override
	public List<MemberVO> compositeQuery(String memberName, String memberEmail, Integer memberStatus) {

		List<MemberVO> list = new ArrayList<MemberVO>();

		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);

			StringBuilder sql = new StringBuilder(
					"SELECT MEMBER_ID, MEMBER_NAME, MEMBER_EMAIL, MEMBER_PASSWORD, MEMBER_PHONE, "
							+ "MEMBER_ADDRESS, MEMBER_BIRTHDAY, MEMBER_GENDER, MEMBER_STATUS, CREATED_TIME, "
							+ "RESET_TOKEN, RESET_EXPIRE_TIME, VERIFY_TOKEN, VERIFY_EXPIRE_TIME "
							+ "FROM MEMBERS WHERE 1=1 ");

			List<Object> params = new ArrayList<Object>();

			if (memberName != null && memberName.trim().length() != 0) {
				sql.append("AND MEMBER_NAME LIKE ? ");
				params.add("%" + memberName.trim() + "%");
			}

			if (memberEmail != null && memberEmail.trim().length() != 0) {
				sql.append("AND MEMBER_EMAIL LIKE ? ");
				params.add("%" + memberEmail.trim() + "%");
			}

			if (memberStatus != null) {
				sql.append("AND MEMBER_STATUS = ? ");
				params.add(memberStatus);
			}

			sql.append("ORDER BY MEMBER_ID");

			pstmt = con.prepareStatement(sql.toString());

			for (int i = 0; i < params.size(); i++) {
				pstmt.setObject(i + 1, params.get(i));
			}

			rs = pstmt.executeQuery();

			while (rs.next()) {
				MemberVO memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));

				list.add(memberVO);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return list;
	}

	@Override
	public void activateMember(Integer memberId) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(ACTIVATE_MEMBER);

			pstmt.setInt(1, memberId);

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public MemberVO findByVerifyToken(String verifyToken) {

		MemberVO memberVO = null;
		Connection con = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(GET_ONE_BY_VERIFY_TOKEN);

			pstmt.setString(1, verifyToken);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				memberVO = new MemberVO();
				memberVO.setMemberId(rs.getInt("MEMBER_ID"));
				memberVO.setMemberName(rs.getString("MEMBER_NAME"));
				memberVO.setMemberEmail(rs.getString("MEMBER_EMAIL"));
				memberVO.setMemberPassword(rs.getString("MEMBER_PASSWORD"));
				memberVO.setMemberPhone(rs.getString("MEMBER_PHONE"));
				memberVO.setMemberAddress(rs.getString("MEMBER_ADDRESS"));
				memberVO.setMemberBirthday(rs.getDate("MEMBER_BIRTHDAY"));
				memberVO.setMemberGender(rs.getInt("MEMBER_GENDER"));
				memberVO.setMemberStatus(rs.getInt("MEMBER_STATUS"));
				memberVO.setCreatedTime(rs.getTimestamp("CREATED_TIME"));
				memberVO.setResetToken(rs.getString("RESET_TOKEN"));
				memberVO.setResetExpireTime(rs.getTimestamp("RESET_EXPIRE_TIME"));
				memberVO.setVerifyToken(rs.getString("VERIFY_TOKEN"));
				memberVO.setVerifyExpireTime(rs.getTimestamp("VERIFY_EXPIRE_TIME"));
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return memberVO;
	}

	@Override
	public void insert(MemberVO memberVO) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(INSERT_STMT);

			pstmt.setString(1, memberVO.getMemberName());
			pstmt.setString(2, memberVO.getMemberEmail());
			pstmt.setString(3, memberVO.getMemberPassword());
			pstmt.setString(4, memberVO.getMemberPhone());
			pstmt.setString(5, memberVO.getMemberAddress());
			pstmt.setDate(6, memberVO.getMemberBirthday());
			pstmt.setInt(7, memberVO.getMemberGender());
			if (memberVO.getMemberPicture() == null) {
				pstmt.setNull(8, java.sql.Types.BLOB);
			} else {
				pstmt.setBytes(8, memberVO.getMemberPicture());
			}

			pstmt.setInt(9, memberVO.getMemberStatus());
			pstmt.setString(10, memberVO.getVerifyToken());
			pstmt.setTimestamp(11, memberVO.getVerifyExpireTime());

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	@Override
	public void update(MemberVO memberVO) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(UPDATE);

			pstmt.setString(1, memberVO.getMemberName());
			pstmt.setString(2, memberVO.getMemberEmail());
			pstmt.setString(3, memberVO.getMemberPassword());
			pstmt.setString(4, memberVO.getMemberPhone());
			pstmt.setString(5, memberVO.getMemberAddress());
			pstmt.setDate(6, memberVO.getMemberBirthday());
			pstmt.setInt(7, memberVO.getMemberGender());
			pstmt.setInt(8, memberVO.getMemberStatus());
			pstmt.setInt(9, memberVO.getMemberId());

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}


	@Override
	public void updatePicture(Integer memberId, byte[] memberPicture) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(UPDATE_PICTURE);

			if (memberPicture == null) {
				pstmt.setNull(1, java.sql.Types.BLOB);
			} else {
				pstmt.setBytes(1, memberPicture);
			}

			pstmt.setInt(2, memberId);

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}


	@Override
	public void delete(Integer memberId) {

		Connection con = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, userid, passwd);
			pstmt = con.prepareStatement(DELETE);

			pstmt.setInt(1, memberId);

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured. " + se.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException se) {
					se.printStackTrace(System.err);
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
					e.printStackTrace(System.err);
				}
			}
		}
	}

	public static void main(String[] args) {

		MemberJDBCDAO dao = new MemberJDBCDAO();

		// 新增
		MemberVO memberVO1 = new MemberVO();
		memberVO1.setMemberName("測試會員");
		memberVO1.setMemberEmail("test" + System.currentTimeMillis() + "@example.com");
		memberVO1.setMemberPassword("123456");
		memberVO1.setMemberPhone("0999999999");
		memberVO1.setMemberAddress("台北市測試區");
		memberVO1.setMemberBirthday(java.sql.Date.valueOf("2000-01-01"));
		memberVO1.setMemberGender(1);
		memberVO1.setMemberStatus(1);

		dao.insert(memberVO1);

		System.out.println("新增成功");

		System.out.println("查詢全部會員：");

		List<MemberVO> list = dao.getAll();

		for (MemberVO member : list) {
			System.out.print(member.getMemberId() + ", ");
			System.out.print(member.getMemberName() + ", ");
			System.out.print(member.getMemberEmail() + ", ");
			System.out.print(member.getMemberPhone() + ", ");
			System.out.print(member.getMemberAddress() + ", ");
			System.out.print(member.getMemberBirthday() + ", ");
			System.out.print(member.getMemberGender() + ", ");
			System.out.print(member.getMemberStatus() + ", ");
			System.out.println(member.getCreatedTime());
		}

		System.out.println("---------------------");

		System.out.println("查詢單一會員：");

		MemberVO memberVO = dao.findByPrimaryKey(1);

		if (memberVO != null) {
			System.out.println(memberVO.getMemberId());
			System.out.println(memberVO.getMemberName());
			System.out.println(memberVO.getMemberEmail());
			System.out.println(memberVO.getMemberPhone());
		} else {
			System.out.println("查無資料");
		}
	}
}