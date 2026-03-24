package BTTH;
import java.sql.Connection;

public class DischargeService {

    public void dischargePatient(int patientId, double amount) {
        Connection conn = null;

        try {
            conn = DatabaseConnectionManager.getConnection();

            conn.setAutoCommit(false);

            PatientDAO patientDAO = new PatientDAO();
            BedDAO bedDAO = new BedDAO();
            InvoiceDAO invoiceDAO = new InvoiceDAO();

            // 1. Tạo hóa đơn
            invoiceDAO.createInvoice(conn, patientId, amount);

            // 2. Cập nhật trạng thái bệnh nhân
            patientDAO.updateStatus(conn, patientId);


            // 3. Giải phóng giường
            bedDAO.releaseBed(conn, patientId);

            conn.commit();

            System.out.println("Xuất viện thành công!");

        } catch (Exception e) {

            System.out.println("Lỗi: " + e.getMessage());

            try {
                if (conn != null) {
                    conn.rollback();
                    System.out.println("Đã rollback!");
                }
            } catch (Exception rollbackEx) {
                rollbackEx.printStackTrace();
            }

        } finally {
            try {
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}