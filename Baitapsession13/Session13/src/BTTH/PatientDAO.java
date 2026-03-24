package BTTH;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientDAO {

    public void updateStatus(Connection conn, int patientId) throws Exception {
        String sql = "UPDATE Patients SET status = 'Đã xuất viện' WHERE patient_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        ps.executeUpdate();
    }
}