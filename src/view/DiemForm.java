
package view;
import dao.DiemDAO;
import model.Diem;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DiemForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DiemForm.class.getName());

    /**
     * Creates new form DiemForm
     */
    public DiemForm() {
        initComponents();
        loadTable();
    }
    
private void loadTable() {
    DefaultTableModel model =
            (DefaultTableModel) tblDiem.getModel();

    model.setRowCount(0);

    try {
        DiemDAO dao = new DiemDAO();
        List<Diem> list = dao.getAll();

        for (Diem d : list) {
            model.addRow(new Object[]{
                d.getMaSV(),
                d.getMaMH(),
                d.getHocKy(),
                d.getNamHoc(),
                d.getDiemQT(),
                d.getDiemThi(),
                d.getDiemTongKet()
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải dữ liệu điểm: " + e.getMessage());
    }
}


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTieuDe = new javax.swing.JLabel();
        lblMaSV = new javax.swing.JLabel();
        lblMaMH = new javax.swing.JLabel();
        lblHocKi = new javax.swing.JLabel();
        lblNamHoc = new javax.swing.JLabel();
        lblDiemQuaTrinh = new javax.swing.JLabel();
        lblDiemThi = new javax.swing.JLabel();
        lblDiemTongKet = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtMaMH = new javax.swing.JTextField();
        txtHocKi = new javax.swing.JTextField();
        txtNamHoc = new javax.swing.JTextField();
        txtDiemQuaTrinh = new javax.swing.JTextField();
        txtDiemThi = new javax.swing.JTextField();
        txtDiemTongKet = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDiem = new javax.swing.JTable();
        btnThoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTieuDe.setBackground(new java.awt.Color(255, 0, 0));
        lblTieuDe.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblTieuDe.setText("QUẢN LÝ ĐIỂM SINH VIÊN");

        lblMaSV.setText("Mã SV");

        lblMaMH.setText("Mã Môn Học");

        lblHocKi.setText("Học Kì");

        lblNamHoc.setText("Năm Học");

        lblDiemQuaTrinh.setText("Điểm Quá Trình");

        lblDiemThi.setText("Điểm Thi");

        lblDiemTongKet.setText("Điểm Tổng Kết");

        txtMaSV.addActionListener(this::txtMaSVActionPerformed);

        txtMaMH.addActionListener(this::txtMaMHActionPerformed);

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnTimKiem.setText("Tìm Kiếm");
        btnTimKiem.addActionListener(this::btnTimKiemActionPerformed);

        tblDiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã SV", "Mã MH", "Học Kì", "Năm Học", "Điểm Quá Trình", "Điểm Thi", "Điểm Tổng Kết"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDiem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDiemMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblDiem);

        btnThoat.setText("Thoát");
        btnThoat.addActionListener(this::btnThoatActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(lblTieuDe))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblMaMH)
                                    .addComponent(lblMaSV)
                                    .addComponent(lblHocKi)
                                    .addComponent(lblNamHoc)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addComponent(btnThem)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNamHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHocKi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(106, 106, 106)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblDiemQuaTrinh)
                                    .addComponent(lblDiemThi)
                                    .addComponent(lblDiemTongKet))
                                .addGap(28, 28, 28)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDiemTongKet, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDiemThi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDiemQuaTrinh, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(7, 7, 7)
                                .addComponent(btnSua)
                                .addGap(33, 33, 33)
                                .addComponent(btnXoa)
                                .addGap(28, 28, 28)
                                .addComponent(btnTimKiem)
                                .addGap(27, 27, 27)
                                .addComponent(btnThoat)))))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblTieuDe)
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaSV)
                    .addComponent(lblDiemQuaTrinh)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiemQuaTrinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaMH)
                    .addComponent(lblDiemThi)
                    .addComponent(txtMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiemThi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHocKi)
                    .addComponent(lblDiemTongKet)
                    .addComponent(txtHocKi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiemTongKet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamHoc)
                    .addComponent(txtNamHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnTimKiem)
                    .addComponent(btnThoat))
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaMHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaMHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaMHActionPerformed

    private void txtMaSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSVActionPerformed

    private void tblDiemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDiemMouseClicked
        int row = tblDiem.getSelectedRow();

        if (row >= 0) {
        txtMaSV.setText(String.valueOf(
            tblDiem.getValueAt(row, 0)));

        txtMaMH.setText(String.valueOf(
            tblDiem.getValueAt(row, 1)));

        txtHocKi.setText(String.valueOf(
            tblDiem.getValueAt(row, 2)));

        txtNamHoc.setText(String.valueOf(
            tblDiem.getValueAt(row, 3)));

        txtDiemQuaTrinh.setText(String.valueOf(
            tblDiem.getValueAt(row, 4)));

        txtDiemThi.setText(String.valueOf(
            tblDiem.getValueAt(row, 5)));

        txtDiemTongKet.setText(String.valueOf(
            tblDiem.getValueAt(row, 6)));
}
    }//GEN-LAST:event_tblDiemMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        
        try {
        String maSV = txtMaSV.getText().trim();
        String maMH = txtMaMH.getText().trim();
        String namHoc = txtNamHoc.getText().trim();

        if (maSV.isEmpty() || maMH.isEmpty()
            || namHoc.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

        int hocKy = Integer.parseInt(txtHocKi.getText().trim());

        double diemQT = Double.parseDouble(
            txtDiemQuaTrinh.getText().trim());

        double diemThi = Double.parseDouble(
            txtDiemThi.getText().trim());

        double diemTongKet = Double.parseDouble(
            txtDiemTongKet.getText().trim());

        if (hocKy < 1 || hocKy > 3) {
        JOptionPane.showMessageDialog(this,
                "Học kỳ phải từ 1 đến 3!");
        return;
    }

        if (diemQT < 0 || diemQT > 10 ||
        diemThi < 0 || diemThi > 10 ||
        diemTongKet < 0 || diemTongKet > 10) {
        JOptionPane.showMessageDialog(this,
                "Điểm phải từ 0 đến 10!");
        return;
    }

        Diem d = new Diem(maSV, maMH, hocKy,
            namHoc, diemQT, diemThi, diemTongKet);

        DiemDAO dao = new DiemDAO();

        if (dao.insert(d)) {
        JOptionPane.showMessageDialog(this,
                "Thêm điểm thành công!");
        loadTable();
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Học kỳ và điểm phải nhập đúng định dạng số!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi thêm điểm: " + e.getMessage());
}
 


    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
       
        try {
        String maSV = txtMaSV.getText().trim();
        String maMH = txtMaMH.getText().trim();
        String namHoc = txtNamHoc.getText().trim();

        if (maSV.isEmpty() || maMH.isEmpty()
            || namHoc.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

        int hocKy = Integer.parseInt(txtHocKi.getText().trim());

        double diemQT = Double.parseDouble(
            txtDiemQuaTrinh.getText().trim());

        double diemThi = Double.parseDouble(
            txtDiemThi.getText().trim());

        double diemTongKet = Double.parseDouble(
            txtDiemTongKet.getText().trim());

        if (hocKy < 1 || hocKy > 3) {
        JOptionPane.showMessageDialog(this,
                "Học kỳ phải từ 1 đến 3!");
        return;
    }

        if (diemQT < 0 || diemQT > 10 ||
        diemThi < 0 || diemThi > 10 ||
        diemTongKet < 0 || diemTongKet > 10) {
        JOptionPane.showMessageDialog(this,
                "Điểm phải từ 0 đến 10!");
        return;
    }

    Diem d = new Diem(maSV, maMH, hocKy,
            namHoc, diemQT, diemThi, diemTongKet);

    DiemDAO dao = new DiemDAO();

    if (dao.update(d)) {
        JOptionPane.showMessageDialog(this,
                "Sửa điểm thành công!");
        loadTable();
    } else {
        JOptionPane.showMessageDialog(this,
                "Không tìm thấy điểm cần sửa!");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Học kỳ và điểm phải nhập đúng định dạng số!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi sửa điểm: " + e.getMessage());
}
 
      

    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        
        try {
        String maSV = txtMaSV.getText().trim();
        String maMH = txtMaMH.getText().trim();
        String namHoc = txtNamHoc.getText().trim();

        if (maSV.isEmpty() || maMH.isEmpty()
            || namHoc.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng chọn điểm cần xóa!");
        return;
    }

        int hocKy = Integer.parseInt(txtHocKi.getText().trim());

        int confirm = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn xóa điểm này không?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    DiemDAO dao = new DiemDAO();

    if (dao.delete(maSV, maMH, hocKy, namHoc)) {
        JOptionPane.showMessageDialog(this,
                "Xóa điểm thành công!");

        loadTable();

        txtMaSV.setText("");
        txtMaMH.setText("");
        txtHocKi.setText("");
        txtNamHoc.setText("");
        txtDiemQuaTrinh.setText("");
        txtDiemThi.setText("");
        txtDiemTongKet.setText("");

    } else {
        JOptionPane.showMessageDialog(this,
                "Không tìm thấy điểm cần xóa!");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Học kỳ phải nhập đúng định dạng số!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi xóa điểm: " + e.getMessage());
}

        

    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        
String keyword = JOptionPane.showInputDialog(this,
        "Nhập mã sinh viên hoặc mã môn học cần tìm:");

if (keyword == null) {
    return;
}

keyword = keyword.trim();

if (keyword.isEmpty()) {
    JOptionPane.showMessageDialog(this,
            "Vui lòng nhập từ khóa tìm kiếm!");
    return;
}

try {
    DiemDAO dao = new DiemDAO();
    List<Diem> list = dao.search(keyword);

    DefaultTableModel model =
            (DefaultTableModel) tblDiem.getModel();

    model.setRowCount(0);

    for (Diem d : list) {
        model.addRow(new Object[]{
            d.getMaSV(),
            d.getMaMH(),
            d.getHocKy(),
            d.getNamHoc(),
            d.getDiemQT(),
            d.getDiemThi(),
            d.getDiemTongKet()
        });
    }

    if (list.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Không tìm thấy kết quả!");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi tìm kiếm: " + e.getMessage());
}

    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThoatActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnThoatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DiemForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDiemQuaTrinh;
    private javax.swing.JLabel lblDiemThi;
    private javax.swing.JLabel lblDiemTongKet;
    private javax.swing.JLabel lblHocKi;
    private javax.swing.JLabel lblMaMH;
    private javax.swing.JLabel lblMaSV;
    private javax.swing.JLabel lblNamHoc;
    private javax.swing.JLabel lblTieuDe;
    private javax.swing.JTable tblDiem;
    private javax.swing.JTextField txtDiemQuaTrinh;
    private javax.swing.JTextField txtDiemThi;
    private javax.swing.JTextField txtDiemTongKet;
    private javax.swing.JTextField txtHocKi;
    private javax.swing.JTextField txtMaMH;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtNamHoc;
    // End of variables declaration//GEN-END:variables
}
