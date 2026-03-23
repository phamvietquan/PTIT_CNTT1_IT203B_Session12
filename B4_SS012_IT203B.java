import b1.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class B4_SS012_IT203B {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            List<TestResult> list = new ArrayList<>();
            list.add(new TestResult("A"));
            list.add(new TestResult("B"));
            list.add(new TestResult("C"));

            String sql = "INSERT INTO Results(data) VALUES(?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            for (TestResult tr : list) {
                ps.setString(1, tr.getData());
                ps.executeUpdate();
            }

            ps.close();
            conn.close();

            System.out.println("Insert thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}