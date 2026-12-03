package formularios;

import DAO.CompromissoDao;
import DAO.ContatoDao;
import DAO.LocalDao;
import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class CadastroCompromisso extends javax.swing.JPanel {

    public CadastroCompromisso() {
        initComponents();
        carregarCombos();
        consultarCompromissos();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jLabelTitulo = new javax.swing.JLabel();
        jLabelContato = new javax.swing.JLabel();
        jLabelLocal = new javax.swing.JLabel();
        jLabelData = new javax.swing.JLabel();
        jLabelHora = new javax.swing.JLabel();
        jLabelObservacao = new javax.swing.JLabel();
        jComboBoxContato = new javax.swing.JComboBox<>();
        jComboBoxLocal = new javax.swing.JComboBox<>();
        jTextFieldData = new javax.swing.JTextField();
        jTextFieldHora = new javax.swing.JTextField();
        jTextFieldObservacao = new javax.swing.JTextField();
        jButtonGravar = new javax.swing.JButton();
        jButtonConsultar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableCompromissos = new javax.swing.JTable();

        jLabelTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20));
        jLabelTitulo.setText("Cadastro de Compromissos");
        jLabelContato.setText("Contato:");
        jLabelLocal.setText("Local:");
        jLabelData.setText("Data (AAAA-MM-DD):");
        jLabelHora.setText("Hora (HH:MM:SS):");
        jLabelObservacao.setText("Observação:");

        jButtonGravar.setText("Gravar");
        jButtonGravar.addActionListener(evt -> gravarCompromisso());
        jButtonConsultar.setText("Consultar");
        jButtonConsultar.addActionListener(evt -> consultarCompromissos());

        jTableCompromissos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID", "Contato", "Local", "Data", "Hora", "Observação"}
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1.setViewportView(jTableCompromissos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
                    .addComponent(jLabelTitulo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelContato)
                            .addComponent(jComboBoxContato, 0, 300, Short.MAX_VALUE)
                            .addComponent(jLabelData)
                            .addComponent(jTextFieldData))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelLocal)
                            .addComponent(jComboBoxLocal, 0, 300, Short.MAX_VALUE)
                            .addComponent(jLabelHora)
                            .addComponent(jTextFieldHora)))
                    .addComponent(jLabelObservacao)
                    .addComponent(jTextFieldObservacao)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonGravar)
                        .addGap(10, 10, 10)
                        .addComponent(jButtonConsultar)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addComponent(jLabelTitulo)
            .addGap(15, 15, 15)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabelContato).addComponent(jLabelLocal))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jComboBoxContato, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(jComboBoxLocal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabelData).addComponent(jLabelHora))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jTextFieldData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(jTextFieldHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addComponent(jLabelObservacao)
            .addComponent(jTextFieldObservacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(12, 12, 12)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jButtonGravar).addComponent(jButtonConsultar))
            .addGap(15, 15, 15)
            .addComponent(jScrollPane1, 0, 250, Short.MAX_VALUE)
            .addGap(20, 20, 20)
        );
    }

    private void carregarCombos() {
        List<Contato> contatos = new ContatoDao().consultar();
        DefaultComboBoxModel<Contato> modeloContato = new DefaultComboBoxModel<>();
        for (Contato contato : contatos) {
            modeloContato.addElement(contato);
        }
        jComboBoxContato.setModel(modeloContato);
        jComboBoxContato.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            javax.swing.JLabel label = new javax.swing.JLabel();
            label.setOpaque(true);
            label.setText(value == null ? "" : value.getNome());
            if (isSelected) {
                label.setBackground(list.getSelectionBackground());
                label.setForeground(list.getSelectionForeground());
            } else {
                label.setBackground(list.getBackground());
                label.setForeground(list.getForeground());
            }
            return label;
        });

        List<Local> locais = new LocalDao().consultar();
        DefaultComboBoxModel<Local> modeloLocal = new DefaultComboBoxModel<>();
        for (Local local : locais) {
            modeloLocal.addElement(local);
        }
        jComboBoxLocal.setModel(modeloLocal);
        jComboBoxLocal.setRenderer((list, value, index, isSelected, cellHasFocus) -> {
            javax.swing.JLabel label = new javax.swing.JLabel();
            label.setOpaque(true);
            label.setText(value == null ? "" : value.getNome());
            if (isSelected) {
                label.setBackground(list.getSelectionBackground());
                label.setForeground(list.getSelectionForeground());
            } else {
                label.setBackground(list.getBackground());
                label.setForeground(list.getForeground());
            }
            return label;
        });
    }

    private void gravarCompromisso() {
        Contato contato = (Contato) jComboBoxContato.getSelectedItem();
        Local local = (Local) jComboBoxLocal.getSelectedItem();

        if (contato == null || local == null || jTextFieldData.getText().trim().isEmpty()
                || jTextFieldHora.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha contato, local, data e hora.");
            return;
        }

        Compromisso cp = new Compromisso();
        cp.setContato(contato);
        cp.setLocal(local);
        cp.setData(jTextFieldData.getText().trim());
        cp.setHora(jTextFieldHora.getText().trim());
        cp.setObservacao(jTextFieldObservacao.getText().trim());

        if (new CompromissoDao().inserir(cp) != null) {
            JOptionPane.showMessageDialog(this, "Compromisso cadastrado com sucesso!");
            jTextFieldData.setText("");
            jTextFieldHora.setText("");
            jTextFieldObservacao.setText("");
            consultarCompromissos();
        }
    }

    private void consultarCompromissos() {
        DefaultTableModel modelo = (DefaultTableModel) jTableCompromissos.getModel();
        modelo.setRowCount(0);
        List<Compromisso> compromissos = new CompromissoDao().consultar();

        for (Compromisso cp : compromissos) {
            modelo.addRow(new Object[]{
                cp.getId(),
                cp.getContato() == null ? "" : cp.getContato().getNome(),
                cp.getLocal() == null ? "" : cp.getLocal().getNome(),
                cp.getData(),
                cp.getHora(),
                cp.getObservacao()
            });
        }
    }

    private javax.swing.JButton jButtonGravar;
    private javax.swing.JButton jButtonConsultar;
    private javax.swing.JComboBox<Contato> jComboBoxContato;
    private javax.swing.JComboBox<Local> jComboBoxLocal;
    private javax.swing.JLabel jLabelTitulo;
    private javax.swing.JLabel jLabelContato;
    private javax.swing.JLabel jLabelLocal;
    private javax.swing.JLabel jLabelData;
    private javax.swing.JLabel jLabelHora;
    private javax.swing.JLabel jLabelObservacao;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableCompromissos;
    private javax.swing.JTextField jTextFieldData;
    private javax.swing.JTextField jTextFieldHora;
    private javax.swing.JTextField jTextFieldObservacao;
}
