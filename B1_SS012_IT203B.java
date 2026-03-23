package b1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class B1_SS012_IT203B {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            String code = "doc01";
            String pass = "123";

            String sql = "SELECT * FROM Doctors WHERE code = ? AND pass = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, code);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Đăng nhập thành công!");
            } else {
                System.out.println("Sai tài khoản hoặc mật khẩu!");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}