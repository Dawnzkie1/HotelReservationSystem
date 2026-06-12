package my.hotel.main;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.io.File;
import java.util.HashMap;
import javax.swing.JOptionPane;
import my.hotel.main.MainDashboard;
import my.hotel.database.MyConnection;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import my.hotel.Guest.Guest;

public class RegisterForm extends javax.swing.JFrame {

	private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegisterForm.class.getName());
	MyConnection db = new MyConnection();

	public RegisterForm() {
		initComponents();
		font1();
		btnSignin.setEnabled(false);

	}

	@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        panelBorder21 = new my.hotel.swing.PanelBorder2();
        panelBorder22 = new my.hotel.swing.PanelBorder2();
        ivon = new javax.swing.JLabel();
        titleLogin = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSignin = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        cbTerms = new javax.swing.JCheckBox();
        txtID = new my.hotel.swing.UserTXTfield();
        txtPass = new my.hotel.swing.PassTXTfield1();
        txtPass1 = new my.hotel.swing.PassTXTfield1();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtEmail = new my.hotel.swing.emailTXTfield1();
        jLabel4 = new javax.swing.JLabel();
        rMale = new javax.swing.JRadioButton();
        rFemale = new javax.swing.JRadioButton();
        sAge = new javax.swing.JSpinner();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Hotel Reservation System");
        setResizable(false);

        ivon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/logohotel.png"))); // NOI18N

        titleLogin.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        titleLogin.setForeground(new java.awt.Color(255, 255, 255));
        titleLogin.setText("Roomify");

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Create new username");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Create new password");

        btnSignin.setBackground(new java.awt.Color(204, 204, 255));
        btnSignin.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnSignin.setText("Create");
        btnSignin.addActionListener(this::btnSigninActionPerformed);

        btnBack.setBackground(new java.awt.Color(204, 204, 255));
        btnBack.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnBack.setText("Go Sign-in");
        btnBack.addActionListener(this::btnBackActionPerformed);

        cbTerms.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        cbTerms.setForeground(new java.awt.Color(255, 255, 255));
        cbTerms.setText("Terms and Conditions");
        cbTerms.addActionListener(this::cbTermsActionPerformed);

        txtID.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtPass.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtPass1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Confirm new password");

        javax.swing.GroupLayout panelBorder22Layout = new javax.swing.GroupLayout(panelBorder22);
        panelBorder22.setLayout(panelBorder22Layout);
        panelBorder22Layout.setHorizontalGroup(
            panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder22Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder22Layout.createSequentialGroup()
                        .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtID, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtPass1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder22Layout.createSequentialGroup()
                                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(41, 41, 41))
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBorder22Layout.createSequentialGroup()
                                .addComponent(ivon)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(titleLogin))
                            .addComponent(cbTerms)
                            .addGroup(panelBorder22Layout.createSequentialGroup()
                                .addComponent(btnSignin, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1))
                        .addGap(0, 41, Short.MAX_VALUE))))
        );
        panelBorder22Layout.setVerticalGroup(
            panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder22Layout.createSequentialGroup()
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(ivon))
                    .addGroup(panelBorder22Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(titleLogin)))
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPass1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(cbTerms)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSignin)
                    .addComponent(btnBack))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/my/hotel/icons/New Project (2).png"))); // NOI18N

        txtEmail.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Email address");

        buttonGroup1.add(rMale);
        rMale.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        rMale.setForeground(new java.awt.Color(255, 255, 255));
        rMale.setText("Male");

        buttonGroup1.add(rFemale);
        rFemale.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        rFemale.setForeground(new java.awt.Color(255, 255, 255));
        rFemale.setText("Female");
        rFemale.addActionListener(this::rFemaleActionPerformed);

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Age");

        javax.swing.GroupLayout panelBorder21Layout = new javax.swing.GroupLayout(panelBorder21);
        panelBorder21.setLayout(panelBorder21Layout);
        panelBorder21Layout.setHorizontalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder21Layout.createSequentialGroup()
                .addComponent(panelBorder22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelBorder21Layout.createSequentialGroup()
                        .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addGroup(panelBorder21Layout.createSequentialGroup()
                                .addComponent(rMale)
                                .addGap(18, 18, 18)
                                .addComponent(rFemale))
                            .addGroup(panelBorder21Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(sAge, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 89, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel3))
        );
        panelBorder21Layout.setVerticalGroup(
            panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelBorder21Layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rMale)
                    .addComponent(rFemale))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(sAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

	public void font1() {
		try {
			File fontStyle = new File("src/my/hotel/fonts/SacrificeDemo-8Ox1B.ttf");
			Font font = Font.createFont(Font.TRUETYPE_FONT, fontStyle).deriveFont(32f);
			titleLogin.setFont(font);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

    private void btnSigninActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSigninActionPerformed
		String userID = txtID.getText().trim();
		String pass = String.valueOf(txtPass.getPassword()).trim();
		String passConfirm = String.valueOf(txtPass1.getPassword()).trim();
		String email = txtEmail.getText().trim();
		String gender = "";
		int age = (int) sAge.getValue();

		if (userID.isEmpty() || pass.isEmpty() || passConfirm.isEmpty() || email.isEmpty()) {
			JOptionPane.showMessageDialog(null,
					"Please fill in all fields.",
					"Missing Info", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (!pass.equals(passConfirm)) {
			JOptionPane.showMessageDialog(null,
					"Passwords do not match. Please try again.",
					"Password Mismatch", JOptionPane.WARNING_MESSAGE);
			txtPass.setText("");
			txtPass1.setText("");
			return;
		}
		if (age < 16) {
			JOptionPane.showMessageDialog(null,
					"You must be at least 16 years old to create an account.",
					"Age Restriction", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (!rMale.isSelected() && !rFemale.isSelected()) {
			JOptionPane.showMessageDialog(null,
					"Please select your gender.",
					"Missing Info", JOptionPane.WARNING_MESSAGE);
			return;
		}

		if (rMale.isSelected()) {
			gender = rMale.getText();
		}
		else if (rFemale.isSelected()) {
			gender = rFemale.getText();
		}

		try {
			Connection con = db.getConnection();

			PreparedStatement checkUser = con.prepareStatement(
					"SELECT dbUser FROM accounts WHERE dbUser = ?"
			);
			checkUser.setString(1, userID);
			ResultSet rs = checkUser.executeQuery();

			if (rs.next()) {
				JOptionPane.showMessageDialog(null,
						"Username \"" + userID + "\" is already taken. Please choose another.",
						"Username Taken", JOptionPane.WARNING_MESSAGE);
				txtID.setText("");
				return;
			}

			PreparedStatement pst = con.prepareStatement(
					"INSERT INTO `accounts`(`dbUser`, `dbPassowrd`, `dbEmail`, `dbGender`, `dbAge`) "
					+ "VALUES (?, ?, ?, ?, ?)"
			);
			pst.setString(1, userID);
			pst.setString(2, passConfirm);
			pst.setString(3, email);
			pst.setString(4, gender);
			pst.setInt(5, age);
			pst.executeUpdate();

			JOptionPane.showMessageDialog(null,
					"Account created successfully!\nUsername: " + userID + "\nYou can now sign in.",
					"Account Created", JOptionPane.INFORMATION_MESSAGE);

			LoginForm lf = new LoginForm();
			lf.setVisible(true);
			this.dispose();

		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null,
					"Database Error: " + e.getMessage(),
					"Error", JOptionPane.ERROR_MESSAGE);
		}
    }//GEN-LAST:event_btnSigninActionPerformed

    private void cbTermsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbTermsActionPerformed

		if (cbTerms.isSelected()) {
			btnSignin.setEnabled(true);
		}
		else {
			btnSignin.setEnabled(false);
		}

    }//GEN-LAST:event_cbTermsActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
		LoginForm lf = new LoginForm();

		lf.setVisible(true);
		this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void rFemaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rFemaleActionPerformed
		// TODO add your handling code here:
    }//GEN-LAST:event_rFemaleActionPerformed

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
		java.awt.EventQueue.invokeLater(() -> new RegisterForm().setVisible(true));
	}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSignin;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox cbTerms;
    private javax.swing.JLabel ivon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private my.hotel.swing.PanelBorder2 panelBorder21;
    private my.hotel.swing.PanelBorder2 panelBorder22;
    private javax.swing.JRadioButton rFemale;
    private javax.swing.JRadioButton rMale;
    private javax.swing.JSpinner sAge;
    private javax.swing.JLabel titleLogin;
    private my.hotel.swing.emailTXTfield1 txtEmail;
    private my.hotel.swing.UserTXTfield txtID;
    private my.hotel.swing.PassTXTfield1 txtPass;
    private my.hotel.swing.PassTXTfield1 txtPass1;
    // End of variables declaration//GEN-END:variables
}
