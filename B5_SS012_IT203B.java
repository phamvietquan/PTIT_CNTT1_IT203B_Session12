import b1.DBConnection;

import java.sql.*;
import java.util.Scanner;

public class B5_SS012_IT203B{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Danh sách bệnh nhân");
            System.out.println("2. Thêm bệnh nhân");
            System.out.println("3. Cập nhật bệnh án");
            System.out.println("4. Xuất viện & tính phí");
            System.out.println("5. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> listPatients();
                case 2 -> addPatient();
                case 3 -> updatePatient();
                case 4 -> discharge();
                case 5 -> {
                    System.out.println("Thoát...");
                    return;
                }
            }
        }
    }

    static void listPatients() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Patients";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("department")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addPatient() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Tên: ");
            String name = sc.nextLine();

            System.out.print("Tuổi: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Khoa: ");
            String dept = sc.nextLine();

            System.out.print("Số ngày: ");
            int days = sc.nextInt();

            String sql = "INSERT INTO Patients(name, age, department, days) VALUES(?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name); // ✔ xử lý được L'Oreal
            ps.setInt(2, age);
            ps.setString(3, dept);
            ps.setInt(4, days);

            ps.executeUpdate();

            System.out.println("Thêm thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updatePatient() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Nhập ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Tên mới: ");
            String name = sc.nextLine();

            String sql = "UPDATE Patients SET name = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Cập nhật thành công!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void discharge() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Nhập ID: ");
            int id = sc.nextInt();

            String sql = "SELECT days FROM Patients WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int days = rs.getInt("days");

                CallableStatement cs = conn.prepareCall("{call CALCULATE_DISCHARGE_FEE(?, ?)}");

                cs.setInt(1, days);
                cs.registerOutParameter(2, Types.DOUBLE);

                cs.execute();

                double fee = cs.getDouble(2);

                System.out.println("Tổng viện phí: " + fee);
            } else {
                System.out.println("Không tìm thấy!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}