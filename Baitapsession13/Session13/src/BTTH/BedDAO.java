package BTTH;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class BedDAO {

    public void releaseBed(Connection conn, int patientId) throws Exception {
        String sql = "UPDATE Beds SET patient_id = NULL, status = 'Trống' WHERE patient_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        ps.executeUpdate();
    }
}