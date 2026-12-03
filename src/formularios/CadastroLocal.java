package formularios;

import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class CadastroLocal extends javax.swing.JPanel {

    public CadastroLocal() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabelTitulo = new JLabel();
        jLabelNome = new JLabel();
        jLabelEndereco = new JLabel();
        jLabelResponsavel = new JLabel();
        jLabelCelular = new JLabel();
        jLabelEmail = new JLabel();

        jTextFieldNome = new JTextField();
        jTextFieldEndereco = new JTextField();
        jTextFieldResponsavel = new JTextField();
        jTextFieldCelular = new JTextField();
        jTextFieldEmail = new JTextField();

        jButtonGravar = new JButton();
        jButtonConsultar = new JButton();

        jScrollPane1 = new JScrollPane();
        jTable1 = new JTable();

        jLabelTitulo.setFont(new java.awt.Font("Segoe UI", 0, 24));
        jLabelTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitulo.setText("Cadastro de Local");

        jLabelNome.setText("Informe o nome");
        jLabelEndereco.setText("Informe o endereço");
        jLabelResponsavel.setText("Informe o responsável");
        jLabelCelular.setText("Informe o celular");
        jLabelEmail.setText("Informe o e-mail");

        jButtonGravar.setText("Gravar");
        jButtonConsultar.setText("Consultar");

        jTable1.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {
                "Id", "Nome", "Endereço",
                "Responsável", "Celular", "E-mail"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addComponent(jLabelTitulo, GroupLayout.DEFAULT_SIZE, 760, Short.MAX_VALUE)
            .addComponent(jLabelNome)
            .addComponent(jTextFieldNome)
            .addComponent(jLabelEndereco)
            .addComponent(jTextFieldEndereco)
            .addComponent(jLabelResponsavel)
            .addComponent(jTextFieldResponsavel)
            .addComponent(jLabelCelular)
            .addComponent(jTextFieldCelular)
            .addComponent(jLabelEmail)
            .addComponent(jTextFieldEmail)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jButtonGravar)
                .addComponent(jButtonConsultar)
            )
            .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 760, Short.MAX_VALUE)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
            .addComponent(jLabelTitulo, GroupLayout.PREFERRED_SIZE, 46, GroupLayout.PREFERRED_SIZE)
            .addComponent(jLabelNome)
            .addComponent(jTextFieldNome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addComponent(jLabelEndereco)
            .addComponent(jTextFieldEndereco, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addComponent(jLabelResponsavel)
            .addComponent(jTextFieldResponsavel, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addComponent(jLabelCelular)
            .addComponent(jTextFieldCelular, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addComponent(jLabelEmail)
            .addComponent(jTextFieldEmail, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
            .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(jButtonGravar)
                .addComponent(jButtonConsultar)
            )
            .addComponent(jScrollPane1, GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
        );
    }

    private JLabel jLabelTitulo;
    private JLabel jLabelNome;
    private JLabel jLabelEndereco;
    private JLabel jLabelResponsavel;
    private JLabel jLabelCelular;
    private JLabel jLabelEmail;

    private JTextField jTextFieldNome;
    private JTextField jTextFieldEndereco;
    private JTextField jTextFieldResponsavel;
    private JTextField jTextFieldCelular;
    private JTextField jTextFieldEmail;

    private JButton jButtonGravar;
    private JButton jButtonConsultar;

    private JScrollPane jScrollPane1;
    private JTable jTable1;
}
