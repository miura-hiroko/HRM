package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.Member;
import util.ConnectionProvider;

public class MemberDAO {
	//コンストラクタ
	public MemberDAO() {
	}

	// ① 社員検索（IDまたは名前）
	public Member findByKeyword(String keyword) {
		Member member = null;
		String sql = "SELECT * FROM members WHERE CAST(employee_id AS CHAR) LIKE ? OR name LIKE ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, "%" + keyword + "%");
			pstmt.setString(2, "%" + keyword + "%");
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				member = new Member();
				member.setId(rs.getInt("id"));
				member.setEmployeeId(rs.getInt("employee_id"));
				member.setName(rs.getString("name"));
				member.setDepartment(rs.getString("department"));
				member.setHireDate(rs.getDate("hire_date"));
				member.setRetireDate(rs.getDate("retire_date"));
				member.setAddress(rs.getString("address"));
				member.setEmail(rs.getString("email"));
				member.setPhone(rs.getString("phone"));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {

		}
		return member;
	}

	// ② 社員情報の更新（名前・部署・住所など）
	public void updateMember(int id, String name, String department, String address) {
		String sql = "UPDATE members SET name = ?, department = ?, address = ? WHERE id = ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, name);
			stmt.setString(2, department);
			stmt.setString(3, address);
			stmt.setInt(4, id);
			stmt.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// ③ 退社処理（退職日を更新）
	public void retireMember(int id, String retireDate) {
		String sql = "UPDATE members SET retire_date = ? WHERE id = ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, retireDate); // retireDateは "YYYY-MM-DD" 形式
			pstmt.setInt(2, id);
			pstmt.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	//④ 一覧表示 list<member>をかえす
	public List<Member> findAll() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members ORDER BY id";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				Member m = new Member();
				m.setId(rs.getInt("id"));
				m.setEmployeeId(rs.getInt("employee_id"));
				m.setName(rs.getString("name"));
				m.setDepartment(rs.getString("department"));
				m.setHireDate(rs.getDate("hire_date"));
				m.setRetireDate(rs.getDate("retire_date"));
				m.setAddress(rs.getString("address"));
				m.setEmail(rs.getString("email"));
				m.setPhone(rs.getString("phone"));
				list.add(m);
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//部署でしぼりこみ
	public List<Member> findByDepartment(String dept) {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE department = ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, dept);
			ResultSet rs = stmt.executeQuery();

			while (rs.next()) {
				Member m = new Member();
				// 各フィールドをセット（省略可）
				list.add(m);
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//退職してない社員だけ取得
	public List<Member> findActiveMembers() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE retire_date IS NULL ORDER BY hire_date DESC";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				Member m = new Member();
				// 各フィールドをセット
				 m.setId(rs.getInt("id"));
		            m.setEmployeeId(rs.getInt("employee_id"));
		            m.setName(rs.getString("name"));
		            m.setDepartment(rs.getString("department"));
		            m.setHireDate(rs.getDate("hire_date"));
		            m.setRetireDate(rs.getDate("retire_date"));
		            m.setAddress(rs.getString("address"));
		            m.setEmail(rs.getString("email"));
		            m.setPhone(rs.getString("phone"));
		            list.add(m);

				list.add(m);
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//退職者一覧
	public List<Member> findRetiredMembers() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE retire_date IS NOT NULL ORDER BY retire_date DESC";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {

			while (rs.next()) {
				Member m = new Member();
				m.setId(rs.getInt("id"));
				m.setEmployeeId(rs.getInt("employee_id"));
				m.setName(rs.getString("name"));
				m.setDepartment(rs.getString("department"));
				m.setHireDate(rs.getDate("hire_date"));
				m.setRetireDate(rs.getDate("retire_date"));
				m.setAddress(rs.getString("address"));
				m.setEmail(rs.getString("email"));
				m.setPhone(rs.getString("phone"));
				list.add(m);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	//⑤新規登録
	public void insertMember(int employeeId, String name, String department, String hireDate,
			String address, String email, String phone) {
		String sql = "INSERT INTO members (employee_id, name, department, hire_date, address, email, phone) " +
				"VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql)) {

			stmt.setInt(1, employeeId);
			stmt.setString(2, name);
			stmt.setString(3, department);
			stmt.setString(4, hireDate);
			stmt.setString(5, address);
			stmt.setString(6, email);
			stmt.setString(7, phone);

			stmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
