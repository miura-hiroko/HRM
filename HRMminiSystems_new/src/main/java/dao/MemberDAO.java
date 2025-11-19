package dao;

import java.sql.Connection;
import java.sql.Date;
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

	//キーワード検索（ID または　名前）社員検索 
	public List<Member> findListByKeyword(String keyword) {
		List<Member> list=new ArrayList<>();
		//CAST データ型変換　CONCAT文字列を足し合わせて 一意のキーとして使える 新しい文字列を作る
		String sql = "SELECT * FROM members WHERE CONCAT(employee_id,'') LIKE ? OR name LIKE ?";
		
		try (Connection conn = ConnectionProvider.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setString(1, "%" + keyword + "%");
			pstmt.setString(2, "%" + keyword + "%");
			ResultSet rs = pstmt.executeQuery();
			while (rs.next()) {
				 list.add(mapResultSetToMember(rs));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	
	}
	
	// 社員情報の更新（名前・部署・住所など）
	public void updateMember(int id, String name, String department, String address,String email,String phone) {
		String sql = "UPDATE members SET name = ?, department = ?, address = ? ,email = ?, phone = ? WHERE id = ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, name);
			pstmt.setString(2, department);
			pstmt.setString(3, address);
			pstmt.setString(4, email);
			pstmt.setString(5, phone);
			pstmt.setInt(6, id);
			pstmt.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	// 退社日登録
	public void retireMember(int id, String retireDate) {

		String sql = "UPDATE members SET retire_date = ? WHERE id = ?";
		
		//String retireDateStr = request.getParameter("retire_date");
		//Date retireDate = Date.valueOf(retireDateStr); // DB登録用
		
		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setDate(1, Date.valueOf(retireDate)); // yyyy-MM-dd形式をDateに変換
			pstmt.setInt(2, id);
			pstmt.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	//　一覧表示 list<member>をかえす
	public List<Member> findAll() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members ORDER BY id";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement stmt = conn.prepareStatement(sql);
				ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				list.add(mapResultSetToMember(rs));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//部署でしぼりこみ　いまはつかっていない
	public List<Member> findByDepartment(String dept) {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE department = ?";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, dept);
			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				list.add(mapResultSetToMember(rs));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	//退職してない社員だけ取得　在職者一覧
	public List<Member> findActiveMembers() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE retire_date IS NULL ORDER BY hire_date DESC";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				 list.add(mapResultSetToMember(rs));
		
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
//日付指定
	public List<Member> findActiveMembersAfter(String date) {
	    List<Member> list = new ArrayList<>();
	    String sql = "SELECT * FROM members WHERE hire_date >= ? AND (retire_date IS NULL OR retire_date > ?) ORDER BY hire_date";

	    try (Connection conn = ConnectionProvider.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setString(1, date);
	        pstmt.setString(2, date);
	        try (ResultSet rs = pstmt.executeQuery()) {
	            while (rs.next()) {
	                list.add(mapResultSetToMember(rs));
	            }
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
	//日付指定まで在職している一覧
	public List<Member> findActiveMembersOnDate(String date) {
	    List<Member> list = new ArrayList<>();
	    String sql = "SELECT * FROM members WHERE hire_date <= ? AND (retire_date IS NULL OR retire_date > ?) ORDER BY hire_date";

	    try (Connection conn = ConnectionProvider.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setString(1, date);
	        pstmt.setString(2, date);
	        try (ResultSet rs = pstmt.executeQuery()) {
	            while (rs.next()) {
	                list.add(mapResultSetToMember(rs));
	            }
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
	//退職者一覧
	public List<Member> findRetiredMembers() {
		List<Member> list = new ArrayList<>();
		String sql = "SELECT * FROM members WHERE retire_date IS NOT NULL ORDER BY retire_date DESC";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {

			while (rs.next()) {
				list.add(mapResultSetToMember(rs));
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public List<Member> findRetiredMembersAfter(String date) {
	    List<Member> list = new ArrayList<>();
	    String sql = "SELECT * FROM members WHERE retire_date IS NOT NULL AND retire_date >= ? ORDER BY retire_date DESC";

	    try (Connection conn = ConnectionProvider.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setString(1, date);
	        try (ResultSet rs = pstmt.executeQuery()) {
	            while (rs.next()) {
	                list.add(mapResultSetToMember(rs));
	            }
	        }
	    } catch (ClassNotFoundException e) {
	        e.printStackTrace();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	
	//新規登録
	public int insertMember(int employeeId, String name, String department, String hireDate,
			String address, String email, String phone) throws SQLException {
		String sql = "INSERT INTO members (employee_id, name, department, hire_date, address, email, phone) " +
				"VALUES (?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = ConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, employeeId);
			pstmt.setString(2, name);
			pstmt.setString(3, department);
			pstmt.setDate(4,Date.valueOf(hireDate));//hire_dateもDATE型
			pstmt.setString(5, address);
			pstmt.setString(6, email);
			pstmt.setString(7, phone);

			return pstmt.executeUpdate();//成功なら１、失敗なら０
		} catch (Exception e) {
			e.printStackTrace();
			return 0;//エラー時は０を返す
		}
	}
	
	 // 共通：ResultSetをMemberに変換
    private Member mapResultSetToMember(ResultSet rs) throws SQLException {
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
        return m;
    }
    //新入社員リスト日付指定～以降
    public List<Member> findJoinersAfter(String date) {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members WHERE hire_date >= ? ORDER BY hire_date DESC";

        try (Connection conn = ConnectionProvider.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
        	//文字列から　java.sql.Dateに変換
        	Date sqlDate=Date.valueOf(date);
        	
        	//SQLに安全に
            pstmt.setDate(1, sqlDate); // 例: "2025-10-01"
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToMember(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    //日付指定して一覧だせる　　
    public List<Member> findByDate(String date) {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members WHERE hire_date <= ? AND (retire_date IS NULL OR retire_date >= ?)";
        try (Connection conn = ConnectionProvider.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
        	//date java.sql.Dateに変換
        	Date sqldate = Date.valueOf(date);
        	//1番目と2番目の？に同じdateをセット
        	
            pstmt.setDate(1, sqldate);
            pstmt.setDate(2, sqldate);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                // Memberオブジェクトを生成してlistに追加
            	 list.add(mapResultSetToMember(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    //日付指定汎用？
    //public List<Member> findJoinersByDate(String date) {
     //   String sql = "SELECT * FROM members WHERE DATE(registration_date) = ? AND status = 'active'";
     
        // 略 いまから
    
    //名前から一覧を出す　いまはつかっていない
    public List<Member> findByName(String name) {
        List<Member> list = new ArrayList<>();
        try (Connection conn = ConnectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM members WHERE name = ?")) 
        {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Member m = new Member(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("department"),
                    rs.getString("address")
                );
                list.add(m);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
        	e.printStackTrace();
        }
        return list;
    }

    //IDから一覧をだす　社員情報取得
    public Member findById(int id) {
        Member m = null;
        try (Connection conn = ConnectionProvider.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM members WHERE id = ?")) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                m = new Member();
                m.setId(rs.getInt("id"));
                m.setEmployeeId(rs.getInt("employee_id"));
                m.setName(rs.getString("name"));
                m.setDepartment(rs.getString("department"));
                m.setHireDate(rs.getDate("hire_date"));
                m.setRetireDate(rs.getDate("retire_date"));
                m.setAddress(rs.getString("address"));
                m.setEmail(rs.getString("email"));
                m.setPhone(rs.getString("phone"));
            }
        } catch (ClassNotFoundException e) {
			e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
		}
        return m;
    }
    
    //社員コードから名前をだす　ログイン後使用
	public String findNameByEmployeeId(int employeeId) {
		 String name = null;
		    String sql = "SELECT name FROM members WHERE employee_id = ?";

		    try (Connection conn = ConnectionProvider.getConnection();
		         PreparedStatement pstmt = conn.prepareStatement(sql)) {

		        pstmt.setInt(1, employeeId);
		        ResultSet rs = pstmt.executeQuery();
		        if (rs.next()) {
		            name = rs.getString("name");
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return name;
		}
		//社員番号の重複不可
	public boolean existsByEmployeeId(int employee_id) {
	    String sql = "SELECT COUNT(*) FROM members WHERE employee_id = ?";
	    try (Connection conn = ConnectionProvider.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        pstmt.setInt(1, employee_id);
	        ResultSet rs = pstmt.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

}
