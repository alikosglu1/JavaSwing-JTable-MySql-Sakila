
import java.sql.*;
import java.util.ArrayList;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;


public class NewJFrame extends javax.swing.JFrame {
    
   DefaultTableModel model;

   
    public NewJFrame() {
        initComponents();
        populateTable();
 
    }
    
    public void populateTable(){
        
        model=(DefaultTableModel) tablo1.getModel();
        model.setRowCount(0);
        try {
            ArrayList<Actor> act=getActor();
            for(Actor i:act){
                Object[] row ={
                    i.getId(),i.getName(),i.getSurname(),i.getDate()
                };
                
                model.addRow(row);
            }
        } catch (SQLException ex) {
            
        }
    }
    
    
    public  ArrayList<Actor> getActor() throws SQLException{
        Connection conn=null;
        DbHelper db=new DbHelper();
        Statement stm=null;
        ResultSet rs;
        ArrayList<Actor> act=null;
        
        try {
            conn=db.getConnection();
            stm=conn.createStatement();
            rs=stm.executeQuery("select * from actor");
            act= new ArrayList<Actor>();
            while(rs.next()){
                act.add(new Actor(rs.getInt("actor_id"),rs.getString("first_name"),rs.getString("last_name"),rs.getString("last_update")));
            
            }
            
            
            
        } catch (SQLException e) {
            db.showErrorMessage(e);
        } finally {
            stm.close();
            conn.close();
        }
        return act;
    }
    
    
    
    
    
    
    
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablo1 = new javax.swing.JTable();
        textAra = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnRemove = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        txtSurname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tablo1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "id", "name", "surname", "date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablo1);
        if (tablo1.getColumnModel().getColumnCount() > 0) {
            tablo1.getColumnModel().getColumn(0).setResizable(false);
            tablo1.getColumnModel().getColumn(1).setResizable(false);
            tablo1.getColumnModel().getColumn(2).setResizable(false);
            tablo1.getColumnModel().getColumn(3).setResizable(false);
        }

        textAra.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                textAraKeyReleased(evt);
            }
        });

        jLabel1.setText("Arama : ");

        jLabel2.setText("İSİM : ");

        jLabel4.setText("SOYİSİM : ");

        btnAdd.setBackground(new java.awt.Color(0, 204, 0));
        btnAdd.setText("EKLE");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnRemove.setBackground(new java.awt.Color(255, 0, 51));
        btnRemove.setText("SİL");
        btnRemove.addActionListener(this::btnRemoveActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(51, 153, 255));
        btnUpdate.setText("GÜNCELLE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        jLabel3.setText("ID :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(56, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(textAra, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtName, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE)
                            .addComponent(txtSurname)
                            .addComponent(txtId))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRemove, javax.swing.GroupLayout.DEFAULT_SIZE, 96, Short.MAX_VALUE))))
                .addGap(64, 64, 64))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(textAra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemove)
                    .addComponent(txtSurname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void textAraKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_textAraKeyReleased
        String ara=textAra.getText(); 
        TableRowSorter<DefaultTableModel> trs=new TableRowSorter<DefaultTableModel>(model);
        
        tablo1.setRowSorter(trs); 
        trs.setRowFilter(RowFilter.regexFilter(ara)); 
        
    }//GEN-LAST:event_textAraKeyReleased

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        
        Connection conn=null;
        DbHelper db=new DbHelper();
        PreparedStatement stm=null;
        try{
            conn=db.getConnection();
            String sql="insert into actor (first_name,last_name) values(?,?)";
            stm=conn.prepareStatement(sql);
            stm.setString(1,txtName.getText());
            stm.setString(2,txtSurname.getText());
            
            int result=stm.executeUpdate(); 
            populateTable();
        }catch (SQLException e){
            db.showErrorMessage(e);
        }
        finally{
            try {
                stm.close();
                conn.close();
            } catch (SQLException ex) {
                
            }
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        
        Connection conn=null;
        DbHelper db=new DbHelper();
        PreparedStatement stm=null;
        
        
        try{
            conn=db.getConnection();
            int selectedRow=tablo1.getSelectedRow();
            if(selectedRow!=-1){
                int id=(int) tablo1.getValueAt(selectedRow, 0);
                String sql="delete from actor where actor_id=?";
            }
            String sql="delete from actor where first_name=? and last_name=?";
            stm=conn.prepareStatement(sql);
            stm.setString(1,txtName.getText());
            stm.setString(2,txtSurname.getText());
           
            
            int result=stm.executeUpdate(); 
             
            populateTable();
        }catch (SQLException e){
            db.showErrorMessage(e);
        }
        
        finally{
            try {
                stm.close();
                conn.close();
            } catch (SQLException ex) {
                
            }
        }
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        Connection conn=null;
        DbHelper db=new DbHelper();
        PreparedStatement stm=null;
        try{
            conn=db.getConnection();
            String sql="update actor set first_name=?,last_name=? where actor_id=?";
            
            stm=conn.prepareStatement(sql);
            stm.setString(1,txtName.getText());
            stm.setString(2,txtSurname.getText());
            stm.setInt(3,Integer.parseInt(txtId.getText()));
            
            int result=stm.executeUpdate(); 
            populateTable(); 
        }catch (SQLException e){
            db.showErrorMessage(e);
        }
        finally{
            try {
                if(stm!=null)
                stm.close();
                if(conn!=null)
                conn.close();
            } catch (SQLException ex) {
                
            }
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new NewJFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnRemove;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablo1;
    private javax.swing.JTextField textAra;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSurname;
    // End of variables declaration//GEN-END:variables
}
