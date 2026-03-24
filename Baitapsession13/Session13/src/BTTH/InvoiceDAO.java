package BTTH;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class InvoiceDAO {

    public void createInvoice(Connection conn, int patientId, double amount) throws Exception {
        String sql = "INSERT INTO Invoices(patient_id, amount, created_date) VALUES (?, ?, NOW())";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, patientId);
        ps.setDouble(2, amount);
        ps.executeUpdate();
    }
}
