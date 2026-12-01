
package view;
import dao.MonHocDAO;
import model.MonHoc;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class MonHocForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MonHocForm.class.getName());

    /**
     * Creates new form MonHocForm
     */
    public MonHocForm() {
        initComponents();
        loadTable();
    }
    
private void loadTable() {

    DefaultTableModel model =
            (DefaultTableModel) tblMonHoc.getModel();

    model.setRowCount(0);

    try {
        MonHocDAO dao = new MonHocDAO();
        List<MonHoc> list = dao.getAll();

        for (MonHoc mh : list) {
            model.addRow(new Object[]{
                mh.getMaMH(),
                mh.getTenMH(),
                mh.getSoTinChi(),
                mh.getMoTa()
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Lỗi tải dữ liệu môn học: " + e.getMessage());
    }
}



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMaMH = new javax.swing.JLabel();
        lblSoTinChi = new javax.swing.JLabel();
        lblTenMH = new javax.swing.JLabel();
        lblMoTa = new javax.swing.JLabel();
        txtMaMH = new javax.swing.JTextField();
        txtSoTinChi = new javax.swing.JTextField();
        txtTenMH = new javax.swing.JTextField();
        txtMoTa = new javax.swing.JTextField();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMonHoc = new javax.swing.JTable();
        btnThoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Quản Lý Môn Học");

        lblMaMH.setText("Mã Môn Học");

        lblSoTinChi.setText("Số Tín Chỉ");

        lblTenMH.setText("Tên Môn Học");

        lblMoTa.setText("Mô Tả");

        txtSoTinChi.addActionListener(this::txtSoTinChiActionPerformed);

        txtTenMH.addActionListener(this::txtTenMHActionPerformed);

        txtMoTa.addActionListener(this::txtMoTaActionPerformed);

        btnThem.setText("Thêm");
        btnThem.addActionListener(this::btnThemActionPerformed);

        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnXoa.setText("Xóa");
        btnXoa.addActionListener(this::btnXoaActionPerformed);

        btnTimKiem.setText("Tìm Kiếm");
        btnTimKiem.addActionListener(this::btnTimKiemActionPerformed);

        tblMonHoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã Môn Học", "Tên Môn Học", "Số Tín Chỉ", "Mô Tả"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMonHoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMonHocMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMonHoc);

        btnThoat.setText("Thoát");
        btnThoat.addActionListener(this::btnThoatActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(lblSoTinChi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtSoTinChi, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(lblMaMH)
                                .addGap(27, 27, 27)
                                .addComponent(txtMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(64, 64, 64)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(lblTenMH)
                                .addGap(18, 18, 18))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblMoTa)
                                .addGap(56, 56, 56)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTenMH, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(13, 13, 13)
                                .addComponent(btnThem)
                                .addGap(18, 18, 18)
                                .addComponent(btnSua)
                                .addGap(28, 28, 28)
                                .addComponent(btnXoa)
                                .addGap(27, 27, 27)
                                .addComponent(btnTimKiem)
                                .addGap(18, 18, 18)
                                .addComponent(btnThoat))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaMH)
                    .addComponent(txtMaMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTenMH)
                    .addComponent(txtTenMH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblSoTinChi)
                            .addComponent(txtSoTinChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMoTa)
                            .addComponent(txtMoTa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(78, 78, 78)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnTimKiem)
                    .addComponent(btnThoat))
                .addGap(41, 41, 41)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        
try {
    String maMH = txtMaMH.getText().trim();
    String tenMH = txtTenMH.getText().trim();
    String soTinChiText = txtSoTinChi.getText().trim();
    String moTa = txtMoTa.getText().trim();

    // Kiểm tra thông tin
    if (maMH.isEmpty() || tenMH.isEmpty()
            || soTinChiText.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

    // Kiểm tra số tín chỉ
    int soTinChi = Integer.parseInt(soTinChiText);

    if (soTinChi < 1 || soTinChi > 10) {
        JOptionPane.showMessageDialog(this,
                "Số tín chỉ phải từ 1 đến 10!");
        return;
    }

    // Tạo đối tượng môn học
    MonHoc mh = new MonHoc(
            maMH, tenMH, soTinChi, moTa
    );

    MonHocDAO dao = new MonHocDAO();

    if (dao.update(mh)) {
        JOptionPane.showMessageDialog(this,
                "Sửa môn học thành công!");

        loadTable();

    } else {
        JOptionPane.showMessageDialog(this,
                "Không tìm thấy môn học cần sửa!");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Số tín chỉ phải là số nguyên!");

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi sửa môn học: " + e.getMessage());
}

    }//GEN-LAST:event_btnSuaActionPerformed

    private void txtSoTinChiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSoTinChiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSoTinChiActionPerformed

    private void txtTenMHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenMHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenMHActionPerformed

    private void txtMoTaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMoTaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMoTaActionPerformed

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
        
        try {
        String maMH = txtMaMH.getText().trim();
        String tenMH = txtTenMH.getText().trim();
        String soTinChiText = txtSoTinChi.getText().trim();
        String moTa = txtMoTa.getText().trim();

    // Kiểm tra thông tin
        if (maMH.isEmpty() || tenMH.isEmpty()
            || soTinChiText.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập đầy đủ mã môn, tên môn và số tín chỉ!");
        return;
    }

    // Kiểm tra số tín chỉ
        int soTinChi = Integer.parseInt(soTinChiText);

        if (soTinChi < 1 || soTinChi > 10) {
        JOptionPane.showMessageDialog(this,
                "Số tín chỉ phải từ 1 đến 10!");
        return;
    }

    // Tạo đối tượng môn học
    MonHoc mh = new MonHoc(
            maMH, tenMH, soTinChi, moTa
    );

    // Gọi DAO để thêm vào SQL Server
    MonHocDAO dao = new MonHocDAO();

    if (dao.insert(mh)) {
        JOptionPane.showMessageDialog(this,
                "Thêm môn học thành công!");

        loadTable();

        // Xóa trắng các ô nhập
        txtMaMH.setText("");
        txtTenMH.setText("");
        txtSoTinChi.setText("");
        txtMoTa.setText("");

    } else {
        JOptionPane.showMessageDialog(this,
                "Thêm môn học thất bại!");
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this,
            "Số tín chỉ phải là số nguyên!");

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi thêm môn học: " + e.getMessage());
}

    }//GEN-LAST:event_btnThemActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        
        try {
        String maMH = txtMaMH.getText().trim();

    // Kiểm tra mã môn học
        if (maMH.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập mã môn học cần xóa!");
        return;
    }

    // Xác nhận trước khi xóa
        int chon = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa môn học " + maMH + "?",
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION
    );

        if (chon == JOptionPane.YES_OPTION) {

        MonHocDAO dao = new MonHocDAO();

        if (dao.delete(maMH)) {
            JOptionPane.showMessageDialog(this,
                    "Xóa môn học thành công!");

            loadTable();

            // Xóa trắng các ô nhập
            txtMaMH.setText("");
            txtTenMH.setText("");
            txtSoTinChi.setText("");
            txtMoTa.setText("");

        } else {
            JOptionPane.showMessageDialog(this,
                    "Không tìm thấy môn học cần xóa!");
        }
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi xóa môn học: " + e.getMessage());
}

    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        
try {
    String keyword = JOptionPane.showInputDialog(
            this,
            "Nhập mã môn học hoặc tên môn học cần tìm:"
    );

    // Nếu nhấn Cancel
    if (keyword == null) {
        return;
    }

    keyword = keyword.trim();

    // Kiểm tra dữ liệu nhập
    if (keyword.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Vui lòng nhập thông tin cần tìm!");
        return;
    }

    // Gọi DAO để tìm kiếm
    MonHocDAO dao = new MonHocDAO();
    List<MonHoc> list = dao.search(keyword);

    // Xóa dữ liệu cũ trên bảng
    DefaultTableModel model =
            (DefaultTableModel) tblMonHoc.getModel();
    model.setRowCount(0);

    // Hiển thị kết quả tìm kiếm
    for (MonHoc mh : list) {
        model.addRow(new Object[]{
            mh.getMaMH(),
            mh.getTenMH(),
            mh.getSoTinChi(),
            mh.getMoTa()
        });
    }

    if (list.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "Không tìm thấy môn học!");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
            "Lỗi tìm kiếm: " + e.getMessage());
}

    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void tblMonHocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMonHocMouseClicked
        
int row = tblMonHoc.getSelectedRow();

if (row >= 0) {

    // Lấy mã môn học
    txtMaMH.setText(String.valueOf(
            tblMonHoc.getValueAt(row, 0)));

    // Lấy tên môn học
    txtTenMH.setText(String.valueOf(
            tblMonHoc.getValueAt(row, 1)));

    // Lấy số tín chỉ
    txtSoTinChi.setText(String.valueOf(
            tblMonHoc.getValueAt(row, 2)));

    // Lấy mô tả
    Object moTa = tblMonHoc.getValueAt(row, 3);

    txtMoTa.setText(
            moTa == null ? "" : moTa.toString()
    );
}

    }//GEN-LAST:event_tblMonHocMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new MonHocForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMaMH;
    private javax.swing.JLabel lblMoTa;
    private javax.swing.JLabel lblSoTinChi;
    private javax.swing.JLabel lblTenMH;
    private javax.swing.JTable tblMonHoc;
    private javax.swing.JTextField txtMaMH;
    private javax.swing.JTextField txtMoTa;
    private javax.swing.JTextField txtSoTinChi;
    private javax.swing.JTextField txtTenMH;
    // End of variables declaration//GEN-END:variables
}
