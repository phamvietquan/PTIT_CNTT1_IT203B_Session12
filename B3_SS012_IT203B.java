import b1.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class B3_SS012_IT203B {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();

            CallableStatement cstmt = conn.prepareCall("{call GET_SURGERY_FEE(?, ?)}");

            cstmt.setInt(1, 505);

            cstmt.registerOutParameter(2, Types.DECIMAL);

            cstmt.execute();

            double cost = cstmt.getDouble(2);

            System.out.println("Chi phí phẫu thuật: " + cost);

            cstmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}