package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import bean.User;
import util.ConnectionProvider;

public class UserDAO {
	//コンストラクタ
	public UserDAO() {
	}

	public User findByUsername(String username) {
		User user = null;
		String sql = "SELECT * FROM users WHERE username = ?";

		try (
				Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			//プレースホルダーに値を設定
			pstmt.setString(1, username);
			//SQL文を実行して結果を取得
			try (ResultSet rs = pstmt.executeQuery()) {
				//結果セットをViewに送るための準備
				if (rs.next()) {
					//結果セットから取得
					user = new User();
					user.setId(rs.getInt("id"));
					user.setUsername(rs.getString("username"));
					user.setPassword(rs.getString("password")); // ハッシュ化済み
					user.setRole(rs.getString("role"));
					user.setEmployeeId(rs.getInt("employee_id"));
				}
			}
			//trywithresourcesにより自動的にクローズ
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
		
	}
		return user;
}


public void deleteInactiveUsers() {
    String sql = "DELETE FROM users WHERE role = 'inactive'";
    try (Connection conn = ConnectionProvider.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.executeUpdate();
    } catch (ClassNotFoundException | SQLException e) {
        e.printStackTrace();
    }
}

}