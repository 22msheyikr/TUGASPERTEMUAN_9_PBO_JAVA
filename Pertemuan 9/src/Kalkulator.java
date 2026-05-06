import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Kalkulator extends javax.swing.JFrame {
    double angka1 = 0, angka2 = 0, hasil = 0;
    String operator = "";
    public Kalkulator() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        isianTF = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        TUJUNBT = new javax.swing.JButton();
        DELAPANBT = new javax.swing.JButton();
        SEMBILANBT = new javax.swing.JButton();
        EMPATBT = new javax.swing.JButton();
        LIMABT = new javax.swing.JButton();
        ENAMBT = new javax.swing.JButton();
        SATUBT = new javax.swing.JButton();
        DUABT = new javax.swing.JButton();
        TIGABT = new javax.swing.JButton();
        titik = new javax.swing.JButton();
        nol = new javax.swing.JButton();
        CBT = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        SAMABT = new javax.swing.JButton();
        BAGIBT = new javax.swing.JButton();
        KURANGBT = new javax.swing.JButton();
        PERBT = new javax.swing.JButton();
        KALIBT = new javax.swing.JButton();
        TAMBAHBT = new javax.swing.JButton();
        EBT = new javax.swing.JButton();
        BBT = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 204, 204));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(isianTF, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(isianTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));
        jPanel2.setForeground(new java.awt.Color(0, 0, 0));

        TUJUNBT.setBackground(new java.awt.Color(255, 102, 102));
        TUJUNBT.setText("7");
        TUJUNBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TUJUNBTActionPerformed(evt);
            }
        });

        DELAPANBT.setBackground(new java.awt.Color(255, 102, 102));
        DELAPANBT.setText("8");
        DELAPANBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELAPANBTActionPerformed(evt);
            }
        });

        SEMBILANBT.setBackground(new java.awt.Color(255, 102, 102));
        SEMBILANBT.setText("9");
        SEMBILANBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEMBILANBTActionPerformed(evt);
            }
        });

        EMPATBT.setBackground(new java.awt.Color(255, 102, 102));
        EMPATBT.setText("4");
        EMPATBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EMPATBTActionPerformed(evt);
            }
        });

        LIMABT.setBackground(new java.awt.Color(255, 102, 102));
        LIMABT.setText("5");
        LIMABT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LIMABTActionPerformed(evt);
            }
        });

        ENAMBT.setBackground(new java.awt.Color(255, 102, 102));
        ENAMBT.setText("6");
        ENAMBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ENAMBTActionPerformed(evt);
            }
        });

        SATUBT.setBackground(new java.awt.Color(255, 102, 102));
        SATUBT.setText("1");
        SATUBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SATUBTActionPerformed(evt);
            }
        });

        DUABT.setBackground(new java.awt.Color(255, 102, 102));
        DUABT.setText("2");
        DUABT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DUABTActionPerformed(evt);
            }
        });

        TIGABT.setBackground(new java.awt.Color(255, 102, 102));
        TIGABT.setText("3");
        TIGABT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TIGABTActionPerformed(evt);
            }
        });

        titik.setBackground(new java.awt.Color(255, 102, 102));
        titik.setText(",");
        titik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                titikActionPerformed(evt);
            }
        });

        nol.setBackground(new java.awt.Color(255, 102, 102));
        nol.setText("0");
        nol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nolActionPerformed(evt);
            }
        });

        CBT.setBackground(new java.awt.Color(255, 102, 102));
        CBT.setText("C");
        CBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(TUJUNBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(DELAPANBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(SEMBILANBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(EMPATBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(LIMABT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(ENAMBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(SATUBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(DUABT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(TIGABT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(titik, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(nol, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(CBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TUJUNBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DELAPANBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SEMBILANBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EMPATBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LIMABT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ENAMBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SATUBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DUABT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TIGABT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titik, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nol, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));

        SAMABT.setBackground(new java.awt.Color(255, 102, 102));
        SAMABT.setText("=");
        SAMABT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SAMABTActionPerformed(evt);
            }
        });

        BAGIBT.setBackground(new java.awt.Color(255, 102, 102));
        BAGIBT.setText("/");
        BAGIBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BAGIBTActionPerformed(evt);
            }
        });

        KURANGBT.setBackground(new java.awt.Color(255, 102, 102));
        KURANGBT.setText("-");
        KURANGBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KURANGBTActionPerformed(evt);
            }
        });

        PERBT.setBackground(new java.awt.Color(255, 102, 102));
        PERBT.setText("%");
        PERBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PERBTActionPerformed(evt);
            }
        });

        KALIBT.setBackground(new java.awt.Color(255, 102, 102));
        KALIBT.setText("x");
        KALIBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KALIBTActionPerformed(evt);
            }
        });

        TAMBAHBT.setBackground(new java.awt.Color(255, 102, 102));
        TAMBAHBT.setText("+");
        TAMBAHBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TAMBAHBTActionPerformed(evt);
            }
        });

        EBT.setBackground(new java.awt.Color(255, 102, 102));
        EBT.setText("E");
        EBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EBTActionPerformed(evt);
            }
        });

        BBT.setBackground(new java.awt.Color(255, 102, 102));
        BBT.setText("B");
        BBT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BBTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(TAMBAHBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(KURANGBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(KALIBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(BAGIBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(SAMABT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(PERBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(BBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(EBT, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TAMBAHBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(KURANGBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(KALIBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BAGIBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SAMABT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PERBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EBT, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TUJUNBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TUJUNBTActionPerformed
        isianTF.setText(isianTF.getText() + "7");
    }//GEN-LAST:event_TUJUNBTActionPerformed

    private void DELAPANBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELAPANBTActionPerformed
        isianTF.setText(isianTF.getText() + "8");
    }//GEN-LAST:event_DELAPANBTActionPerformed

    private void SEMBILANBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEMBILANBTActionPerformed
        isianTF.setText(isianTF.getText() + "9");
        
    }//GEN-LAST:event_SEMBILANBTActionPerformed

    private void EMPATBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EMPATBTActionPerformed
        isianTF.setText(isianTF.getText() + "4");
        
    }//GEN-LAST:event_EMPATBTActionPerformed

    private void LIMABTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LIMABTActionPerformed
        isianTF.setText(isianTF.getText() + "5");
    }//GEN-LAST:event_LIMABTActionPerformed

    private void ENAMBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ENAMBTActionPerformed
        isianTF.setText(isianTF.getText() + "6");
    }//GEN-LAST:event_ENAMBTActionPerformed

    private void SATUBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SATUBTActionPerformed
        isianTF.setText(isianTF.getText() + "1");
    }//GEN-LAST:event_SATUBTActionPerformed

    private void DUABTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DUABTActionPerformed
        isianTF.setText(isianTF.getText() + "2");
    }//GEN-LAST:event_DUABTActionPerformed

    private void TIGABTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TIGABTActionPerformed
        isianTF.setText(isianTF.getText() + "3");
    }//GEN-LAST:event_TIGABTActionPerformed

    private void titikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_titikActionPerformed
        isianTF.setText(isianTF.getText() + ",");
    }//GEN-LAST:event_titikActionPerformed

    private void nolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nolActionPerformed
        isianTF.setText(isianTF.getText() + "0");
    }//GEN-LAST:event_nolActionPerformed

    private void CBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBTActionPerformed
        isianTF.setText("");
    }//GEN-LAST:event_CBTActionPerformed

    private void KALIBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KALIBTActionPerformed
        angka1 = Double.parseDouble(isianTF.getText());
        operator = "*";
        isianTF.setText("");
    }//GEN-LAST:event_KALIBTActionPerformed

    private void BAGIBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAGIBTActionPerformed
        angka1 = Double.parseDouble(isianTF.getText());
        operator = "/";
        isianTF.setText("");
    }//GEN-LAST:event_BAGIBTActionPerformed

    private void TAMBAHBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TAMBAHBTActionPerformed
        angka1 = Double.parseDouble(isianTF.getText());
        operator = "+";
        isianTF.setText("");
    }//GEN-LAST:event_TAMBAHBTActionPerformed

    private void KURANGBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KURANGBTActionPerformed
        angka1 = Double.parseDouble(isianTF.getText());
        operator = "-";
        isianTF.setText("");
    }//GEN-LAST:event_KURANGBTActionPerformed

    private void SAMABTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SAMABTActionPerformed
        angka2 = Double.parseDouble(isianTF.getText());
        switch (operator) {
            case "+": hasil = angka1 + angka2; break;
            case "-": hasil = angka1 - angka2; break;
            case "*": hasil = angka1 * angka2; break;
            case "/": hasil = angka1 / angka2; break;
            case "%": hasil = angka1 % angka2; break;
        }
        isianTF.setText(String.valueOf(hasil));
    }//GEN-LAST:event_SAMABTActionPerformed

    private void PERBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PERBTActionPerformed
        angka1 = Double.parseDouble(isianTF.getText());
        operator = "%";
        isianTF.setText("");
    }//GEN-LAST:event_PERBTActionPerformed

    private void BBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BBTActionPerformed
        String text = isianTF.getText();
        if (!text.isEmpty()) {
            isianTF.setText(text.substring(0, text.length() - 1));
        }
    }//GEN-LAST:event_BBTActionPerformed

    private void EBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EBTActionPerformed
        System.exit(0);
    }//GEN-LAST:event_EBTActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Kalkulator().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BAGIBT;
    private javax.swing.JButton BBT;
    private javax.swing.JButton CBT;
    private javax.swing.JButton DELAPANBT;
    private javax.swing.JButton DUABT;
    private javax.swing.JButton EBT;
    private javax.swing.JButton EMPATBT;
    private javax.swing.JButton ENAMBT;
    private javax.swing.JButton KALIBT;
    private javax.swing.JButton KURANGBT;
    private javax.swing.JButton LIMABT;
    private javax.swing.JButton PERBT;
    private javax.swing.JButton SAMABT;
    private javax.swing.JButton SATUBT;
    private javax.swing.JButton SEMBILANBT;
    private javax.swing.JButton TAMBAHBT;
    private javax.swing.JButton TIGABT;
    private javax.swing.JButton TUJUNBT;
    private javax.swing.JTextField isianTF;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JButton nol;
    private javax.swing.JButton titik;
    // End of variables declaration//GEN-END:variables
}
