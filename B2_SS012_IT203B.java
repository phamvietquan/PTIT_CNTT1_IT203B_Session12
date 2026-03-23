import b1.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class B2_SS012_IT203B {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            double temperature = 37.5;
            int heartRate = 80;
            int patientId = 1;

            String sql = "UPDATE Vitals SET temperature = ?, heart_rate = ? WHERE p_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setDouble(1, temperature);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Update thành công!");
            } else {
                System.out.println("Không tìm thấy bệnh nhân!");
            }

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
