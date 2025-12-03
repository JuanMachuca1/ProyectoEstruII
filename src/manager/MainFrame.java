package manager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.DefaultListModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFileChooser;


public class MainFrame extends javax.swing.JFrame {
   
    Random random = new Random();

    public MainFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MenuSecundario = new javax.swing.JFrame();
        MenuSecundarioPanel = new javax.swing.JPanel();
        MenuSecundario_Campos = new javax.swing.JButton();
        MenuSecundario_Registros = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        MenuSecundario_Indices = new javax.swing.JButton();
        MenuSecundario_Utilidades = new javax.swing.JButton();
        MenuSecundario_Salir = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        jPanel20 = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        MenuCampos = new javax.swing.JFrame();
        jPanel2 = new javax.swing.JPanel();
        Campos_CerrarArchivo = new javax.swing.JButton();
        Campos_SalvarArchivo = new javax.swing.JButton();
        Campos_ListarCampos = new javax.swing.JButton();
        Campos_Borrar = new javax.swing.JButton();
        Campos_Crear = new javax.swing.JButton();
        Campos_Modificar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        MenuCrearCampos = new javax.swing.JDialog();
        jP_CrearCampo = new javax.swing.JPanel();
        JL_5 = new javax.swing.JLabel();
        JL_8 = new javax.swing.JLabel();
        JL_9 = new javax.swing.JLabel();
        Crear_Longitud = new javax.swing.JSpinner();
        JL_7 = new javax.swing.JLabel();
        Crear_CrearCampo = new javax.swing.JButton();
        Crear_Salir = new javax.swing.JButton();
        Crear_LlavePrimaria = new javax.swing.JRadioButton();
        Crear_LlaveSecundaria = new javax.swing.JRadioButton();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        Crear_CB_Datos = new javax.swing.JComboBox<>();
        Crear_Nombre = new javax.swing.JTextField();
        MenuModificarCampos = new javax.swing.JDialog();
        jPanel24 = new javax.swing.JPanel();
        JL_14 = new javax.swing.JLabel();
        JL_11 = new javax.swing.JLabel();
        JL_16 = new javax.swing.JLabel();
        Modificar_Campo = new javax.swing.JComboBox<>();
        Modificar_Salir = new javax.swing.JButton();
        Modificar_BTNModificar = new javax.swing.JButton();
        JL_15 = new javax.swing.JLabel();
        Modificar_CB_Campo = new javax.swing.JComboBox<>();
        Modificar_Nombre = new javax.swing.JTextField();
        Modificar_Longitud = new javax.swing.JSpinner();
        Modificar_LlavePrimaria = new javax.swing.JRadioButton();
        Modificar_LlaveSecundaria = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jPanel25 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        jPanel27 = new javax.swing.JPanel();
        jPanel28 = new javax.swing.JPanel();
        MenuBorrarCampos = new javax.swing.JDialog();
        jPanel8 = new javax.swing.JPanel();
        JL_18 = new javax.swing.JLabel();
        Borrar_CB_Campo = new javax.swing.JComboBox<>();
        Borrar_BorrarCampo = new javax.swing.JButton();
        Borrar_Salir = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jPanel30 = new javax.swing.JPanel();
        jPanel31 = new javax.swing.JPanel();
        jPanel32 = new javax.swing.JPanel();
        MenuListarCampos = new javax.swing.JDialog();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Listar_ListadoCampos = new javax.swing.JTextArea();
        JL_22 = new javax.swing.JLabel();
        Listar_Salir = new javax.swing.JButton();
        jPanel33 = new javax.swing.JPanel();
        jPanel34 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        jPanel36 = new javax.swing.JPanel();
        MenuRegistros = new javax.swing.JFrame();
        PanelMenuRegistros = new javax.swing.JPanel();
        Registros_Crear = new javax.swing.JButton();
        Registros_Buscar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Modificar_Registros = new javax.swing.JButton();
        Registros_Borrar = new javax.swing.JButton();
        Registros_Listar = new javax.swing.JButton();
        Registros_Cruzar = new javax.swing.JButton();
        Registros_Salir = new javax.swing.JButton();
        jPanel37 = new javax.swing.JPanel();
        jPanel38 = new javax.swing.JPanel();
        jPanel39 = new javax.swing.JPanel();
        jPanel40 = new javax.swing.JPanel();
        MenuCrearRegistro = new javax.swing.JDialog();
        jPanel50 = new javax.swing.JPanel();
        jPanel51 = new javax.swing.JPanel();
        jPanel52 = new javax.swing.JPanel();
        jPanel53 = new javax.swing.JPanel();
        jPanel54 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        CR_Tabla = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        CR_Agregar1 = new javax.swing.JButton();
        CR_Salir1 = new javax.swing.JButton();
        MenuListarRegistro = new javax.swing.JDialog();
        jPanel17 = new javax.swing.JPanel();
        jPanel41 = new javax.swing.JPanel();
        jPanel42 = new javax.swing.JPanel();
        jPanel43 = new javax.swing.JPanel();
        jPanel44 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        LR_Tabla = new javax.swing.JTable();
        LR_Salir = new javax.swing.JButton();
        MenuBuscarRegistro = new javax.swing.JDialog();
        jPanel45 = new javax.swing.JPanel();
        jPanel46 = new javax.swing.JPanel();
        jPanel47 = new javax.swing.JPanel();
        jPanel48 = new javax.swing.JPanel();
        jPanel49 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        BR_Tabla = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        BR_Buscar = new javax.swing.JButton();
        BR_Salir = new javax.swing.JButton();
        BR_TextField = new javax.swing.JTextField();
        BR_Registros = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        MenuModificarRegistro = new javax.swing.JDialog();
        jPanel65 = new javax.swing.JPanel();
        jPanel66 = new javax.swing.JPanel();
        jPanel67 = new javax.swing.JPanel();
        jPanel68 = new javax.swing.JPanel();
        jPanel69 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        MR_Tabla = new javax.swing.JTable();
        jLabel20 = new javax.swing.JLabel();
        MR_Modificar = new javax.swing.JButton();
        MR_Salir = new javax.swing.JButton();
        MR_Textfield = new javax.swing.JTextField();
        MR_Registros = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        MR_Buscar = new javax.swing.JButton();
        MenuBorrarRegistro = new javax.swing.JDialog();
        jPanel70 = new javax.swing.JPanel();
        jPanel71 = new javax.swing.JPanel();
        jPanel72 = new javax.swing.JPanel();
        jPanel73 = new javax.swing.JPanel();
        jPanel74 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        ER_Tabla = new javax.swing.JTable();
        jLabel23 = new javax.swing.JLabel();
        ER_Eliminar = new javax.swing.JButton();
        ER_Salir = new javax.swing.JButton();
        ER_Textfield = new javax.swing.JTextField();
        ER_Registros = new javax.swing.JComboBox<>();
        jLabel24 = new javax.swing.JLabel();
        ER_Buscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TA_ArchivoAbierto = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Exit = new javax.swing.JButton();
        CreateFile = new javax.swing.JButton();
        Open = new javax.swing.JButton();
        Test = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();

        MenuSecundarioPanel.setBackground(new java.awt.Color(255, 255, 255));
        MenuSecundarioPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        MenuSecundario_Campos.setBackground(new java.awt.Color(0, 0, 0));
        MenuSecundario_Campos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuSecundario_Campos.setForeground(new java.awt.Color(255, 255, 255));
        MenuSecundario_Campos.setText("Campos");
        MenuSecundario_Campos.setBorder(null);
        MenuSecundario_Campos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuSecundario_Campos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MenuSecundario_CamposMouseClicked(evt);
            }
        });
        MenuSecundarioPanel.add(MenuSecundario_Campos, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, 365, 34));

        MenuSecundario_Registros.setBackground(new java.awt.Color(0, 0, 0));
        MenuSecundario_Registros.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuSecundario_Registros.setForeground(new java.awt.Color(255, 255, 255));
        MenuSecundario_Registros.setText("Registros");
        MenuSecundario_Registros.setBorder(null);
        MenuSecundario_Registros.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuSecundario_Registros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MenuSecundario_RegistrosMouseClicked(evt);
            }
        });
        MenuSecundarioPanel.add(MenuSecundario_Registros, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 150, 365, 34));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Menu Secundario");
        MenuSecundarioPanel.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 50, 370, -1));

        MenuSecundario_Indices.setBackground(new java.awt.Color(0, 0, 0));
        MenuSecundario_Indices.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuSecundario_Indices.setForeground(new java.awt.Color(255, 255, 255));
        MenuSecundario_Indices.setText("Indices");
        MenuSecundario_Indices.setBorder(null);
        MenuSecundario_Indices.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuSecundarioPanel.add(MenuSecundario_Indices, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 200, 365, 34));

        MenuSecundario_Utilidades.setBackground(new java.awt.Color(0, 0, 0));
        MenuSecundario_Utilidades.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuSecundario_Utilidades.setForeground(new java.awt.Color(255, 255, 255));
        MenuSecundario_Utilidades.setText("Utilidades");
        MenuSecundario_Utilidades.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuSecundarioPanel.add(MenuSecundario_Utilidades, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 365, 34));

        MenuSecundario_Salir.setBackground(new java.awt.Color(255, 51, 51));
        MenuSecundario_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuSecundario_Salir.setForeground(new java.awt.Color(255, 255, 255));
        MenuSecundario_Salir.setText("Salir");
        MenuSecundario_Salir.setBorder(null);
        MenuSecundario_Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MenuSecundario_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MenuSecundario_SalirActionPerformed(evt);
            }
        });
        MenuSecundarioPanel.add(MenuSecundario_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 300, 170, 34));

        jPanel19.setBackground(new java.awt.Color(102, 0, 102));

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        MenuSecundarioPanel.add(jPanel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 0, 80, 420));

        jPanel20.setBackground(new java.awt.Color(102, 0, 102));

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 80, Short.MAX_VALUE)
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        MenuSecundarioPanel.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel21.setBackground(new java.awt.Color(102, 0, 102));

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        MenuSecundarioPanel.add(jPanel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 380, 530, 40));

        jPanel22.setBackground(new java.awt.Color(102, 0, 102));

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        MenuSecundarioPanel.add(jPanel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, -1));

        javax.swing.GroupLayout MenuSecundarioLayout = new javax.swing.GroupLayout(MenuSecundario.getContentPane());
        MenuSecundario.getContentPane().setLayout(MenuSecundarioLayout);
        MenuSecundarioLayout.setHorizontalGroup(
            MenuSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MenuSecundarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuSecundarioLayout.setVerticalGroup(
            MenuSecundarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MenuSecundarioPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        MenuCampos.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        MenuCampos.setTitle("Menú Campos");

        jPanel2.setBackground(new java.awt.Color(255, 255, 153));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Campos_CerrarArchivo.setBackground(new java.awt.Color(255, 0, 0));
        Campos_CerrarArchivo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        Campos_CerrarArchivo.setForeground(new java.awt.Color(255, 255, 255));
        Campos_CerrarArchivo.setText("Cerrar Archivo");
        Campos_CerrarArchivo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_CerrarArchivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_CerrarArchivoActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_CerrarArchivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 370, -1, -1));

        Campos_SalvarArchivo.setBackground(new java.awt.Color(0, 0, 0));
        Campos_SalvarArchivo.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        Campos_SalvarArchivo.setForeground(new java.awt.Color(255, 255, 255));
        Campos_SalvarArchivo.setText("Guardar Archivo");
        Campos_SalvarArchivo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_SalvarArchivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_SalvarArchivoActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_SalvarArchivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 370, -1, -1));

        Campos_ListarCampos.setBackground(new java.awt.Color(0, 0, 0));
        Campos_ListarCampos.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Campos_ListarCampos.setForeground(new java.awt.Color(255, 255, 255));
        Campos_ListarCampos.setText("Listar Campos");
        Campos_ListarCampos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_ListarCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_ListarCamposActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_ListarCampos, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 310, 360, 34));

        Campos_Borrar.setBackground(new java.awt.Color(0, 0, 0));
        Campos_Borrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Campos_Borrar.setForeground(new java.awt.Color(255, 255, 255));
        Campos_Borrar.setText("Borrar Campos");
        Campos_Borrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_Borrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_BorrarActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_Borrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 240, 360, 34));

        Campos_Crear.setBackground(new java.awt.Color(0, 0, 0));
        Campos_Crear.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Campos_Crear.setForeground(new java.awt.Color(255, 255, 255));
        Campos_Crear.setText("Crear Campos");
        Campos_Crear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_Crear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_CrearActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_Crear, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 120, 360, 34));

        Campos_Modificar.setBackground(new java.awt.Color(0, 0, 0));
        Campos_Modificar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Campos_Modificar.setForeground(new java.awt.Color(255, 255, 255));
        Campos_Modificar.setText("Modificar Campos");
        Campos_Modificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Campos_Modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Campos_ModificarActionPerformed(evt);
            }
        });
        jPanel2.add(Campos_Modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, 360, 34));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Menu De Campos");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, 370, 31));

        jPanel4.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 0, 60, 470));

        jPanel5.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 471, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, -1));

        jPanel7.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 590, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 43, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, 590, -1));

        jPanel10.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 590, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 43, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        javax.swing.GroupLayout MenuCamposLayout = new javax.swing.GroupLayout(MenuCampos.getContentPane());
        MenuCampos.getContentPane().setLayout(MenuCamposLayout);
        MenuCamposLayout.setHorizontalGroup(
            MenuCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuCamposLayout.setVerticalGroup(
            MenuCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 470, Short.MAX_VALUE)
        );

        MenuCrearCampos.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        MenuCrearCampos.setTitle("Crear Campo");

        jP_CrearCampo.setBackground(new java.awt.Color(255, 255, 153));
        jP_CrearCampo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JL_5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        JL_5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_5.setText("Crear Campo");
        jP_CrearCampo.add(JL_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 40, 200, -1));

        JL_8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_8.setText("Tipo de dato del campo");
        jP_CrearCampo.add(JL_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, -1, -1));

        JL_9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_9.setText("Longitud del Campo");
        jP_CrearCampo.add(JL_9, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 250, -1, -1));

        Crear_Longitud.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Crear_Longitud.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        Crear_Longitud.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Crear_Longitud.setRequestFocusEnabled(false);
        jP_CrearCampo.add(Crear_Longitud, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 280, 111, 34));

        JL_7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_7.setText("Nombre del campo");
        jP_CrearCampo.add(JL_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 90, -1, -1));

        Crear_CrearCampo.setBackground(new java.awt.Color(0, 0, 0));
        Crear_CrearCampo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Crear_CrearCampo.setForeground(new java.awt.Color(255, 255, 255));
        Crear_CrearCampo.setText("Crear");
        Crear_CrearCampo.setBorder(null);
        Crear_CrearCampo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Crear_CrearCampo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Crear_CrearCampoActionPerformed(evt);
            }
        });
        jP_CrearCampo.add(Crear_CrearCampo, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 350, 110, 38));

        Crear_Salir.setBackground(new java.awt.Color(255, 0, 0));
        Crear_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Crear_Salir.setForeground(new java.awt.Color(255, 255, 255));
        Crear_Salir.setText("Salir");
        Crear_Salir.setBorder(null);
        Crear_Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Crear_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Crear_SalirActionPerformed(evt);
            }
        });
        jP_CrearCampo.add(Crear_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 350, 100, 40));

        Crear_LlavePrimaria.setBackground(new java.awt.Color(255, 255, 255));
        Crear_LlavePrimaria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Crear_LlavePrimaria.setText("Llave Primaria");
        jP_CrearCampo.add(Crear_LlavePrimaria, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 290, -1, -1));

        Crear_LlaveSecundaria.setBackground(new java.awt.Color(255, 255, 255));
        Crear_LlaveSecundaria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Crear_LlaveSecundaria.setText("Llave Secundaria");
        jP_CrearCampo.add(Crear_LlaveSecundaria, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 290, -1, -1));

        jPanel11.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 460, Short.MAX_VALUE)
        );

        jP_CrearCampo.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 0, 50, 460));

        jPanel12.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 451, Short.MAX_VALUE)
        );

        jP_CrearCampo.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 50, -1));

        jPanel15.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 490, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 46, Short.MAX_VALUE)
        );

        jP_CrearCampo.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 410, 490, -1));

        jPanel23.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 490, Short.MAX_VALUE)
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jP_CrearCampo.add(jPanel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, -1, 30));

        Crear_CB_Datos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Int", "Byte", "Short", "Double", "Float", "Long", "Char", "String", "Boolean" }));
        jP_CrearCampo.add(Crear_CB_Datos, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 240, 30));
        jP_CrearCampo.add(Crear_Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 360, -1));

        javax.swing.GroupLayout MenuCrearCamposLayout = new javax.swing.GroupLayout(MenuCrearCampos.getContentPane());
        MenuCrearCampos.getContentPane().setLayout(MenuCrearCamposLayout);
        MenuCrearCamposLayout.setHorizontalGroup(
            MenuCrearCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jP_CrearCampo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuCrearCamposLayout.setVerticalGroup(
            MenuCrearCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jP_CrearCampo, javax.swing.GroupLayout.PREFERRED_SIZE, 440, Short.MAX_VALUE)
        );

        MenuModificarCampos.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        MenuModificarCampos.setTitle("Modificar Campo");
        MenuModificarCampos.getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel24.setBackground(new java.awt.Color(255, 255, 153));
        jPanel24.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JL_14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_14.setText("Nombre del Campo");
        jPanel24.add(JL_14, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 190, -1, -1));

        JL_11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        JL_11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_11.setText("Modificar Campos");
        jPanel24.add(JL_11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 590, -1));

        JL_16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_16.setText("Longitud del Campo");
        jPanel24.add(JL_16, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 330, -1, -1));

        Modificar_Campo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_Campo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Modificar_Campo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Modificar_CampoItemStateChanged(evt);
            }
        });
        jPanel24.add(Modificar_Campo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 150, 320, -1));

        Modificar_Salir.setBackground(new java.awt.Color(255, 0, 0));
        Modificar_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Modificar_Salir.setForeground(new java.awt.Color(255, 255, 255));
        Modificar_Salir.setText("Salir");
        Modificar_Salir.setBorder(null);
        Modificar_Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Modificar_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Modificar_SalirActionPerformed(evt);
            }
        });
        jPanel24.add(Modificar_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 420, 120, 40));

        Modificar_BTNModificar.setBackground(new java.awt.Color(0, 0, 0));
        Modificar_BTNModificar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Modificar_BTNModificar.setForeground(new java.awt.Color(255, 255, 255));
        Modificar_BTNModificar.setText("Modificar");
        Modificar_BTNModificar.setBorder(null);
        Modificar_BTNModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Modificar_BTNModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Modificar_BTNModificarActionPerformed(evt);
            }
        });
        jPanel24.add(Modificar_BTNModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 420, 110, 40));

        JL_15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        JL_15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_15.setText("Tipo de dato del campo");
        jPanel24.add(JL_15, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 260, -1, -1));

        Modificar_CB_Campo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_CB_Campo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Int", "Byte", "Short", "Double", "Float", "Long", "Char", "String", "Boolean" }));
        Modificar_CB_Campo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        jPanel24.add(Modificar_CB_Campo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 290, 320, -1));

        Modificar_Nombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_Nombre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        jPanel24.add(Modificar_Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 220, 320, -1));

        Modificar_Longitud.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_Longitud.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        jPanel24.add(Modificar_Longitud, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 370, 130, 30));

        Modificar_LlavePrimaria.setBackground(new java.awt.Color(255, 255, 255));
        Modificar_LlavePrimaria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_LlavePrimaria.setText("Llave Primaria");
        jPanel24.add(Modificar_LlavePrimaria, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 370, -1, -1));

        Modificar_LlaveSecundaria.setBackground(new java.awt.Color(255, 255, 255));
        Modificar_LlaveSecundaria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Modificar_LlaveSecundaria.setText("Llave Secundaria");
        jPanel24.add(Modificar_LlaveSecundaria, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 370, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Campo a Modificar");
        jPanel24.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 333, -1));

        jPanel9.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 61, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );

        jPanel24.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(524, -6, -1, 530));

        jPanel25.setBackground(new java.awt.Color(51, 51, 51));

        jPanel26.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 61, Short.MAX_VALUE)
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 61, Short.MAX_VALUE)
            .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel25Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
            .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel25Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jPanel24.add(jPanel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 520));

        jPanel27.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel27Layout = new javax.swing.GroupLayout(jPanel27);
        jPanel27.setLayout(jPanel27Layout);
        jPanel27Layout.setHorizontalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );
        jPanel27Layout.setVerticalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel24.add(jPanel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 480, 470, 50));

        jPanel28.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel24.add(jPanel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        MenuModificarCampos.getContentPane().add(jPanel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 580, 520));

        MenuBorrarCampos.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        MenuBorrarCampos.setTitle("Borrar Campo");

        jPanel8.setBackground(new java.awt.Color(255, 255, 153));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        JL_18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        JL_18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL_18.setText("Borrar Campos");
        jPanel8.add(JL_18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 490, -1));

        Borrar_CB_Campo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Borrar_CB_Campo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Borrar_CB_Campo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                Borrar_CB_CampoItemStateChanged(evt);
            }
        });
        jPanel8.add(Borrar_CB_Campo, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 120, 310, 34));

        Borrar_BorrarCampo.setBackground(new java.awt.Color(0, 0, 0));
        Borrar_BorrarCampo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Borrar_BorrarCampo.setForeground(new java.awt.Color(255, 255, 255));
        Borrar_BorrarCampo.setText("Borrar");
        Borrar_BorrarCampo.setBorder(null);
        Borrar_BorrarCampo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Borrar_BorrarCampo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Borrar_BorrarCampoActionPerformed(evt);
            }
        });
        jPanel8.add(Borrar_BorrarCampo, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 180, 90, 34));

        Borrar_Salir.setBackground(new java.awt.Color(255, 0, 0));
        Borrar_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Borrar_Salir.setForeground(new java.awt.Color(255, 255, 255));
        Borrar_Salir.setText("Salir");
        Borrar_Salir.setBorder(null);
        Borrar_Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Borrar_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Borrar_SalirActionPerformed(evt);
            }
        });
        jPanel8.add(Borrar_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 180, 90, 34));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Campo a Borrar");
        jPanel8.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, 380, -1));

        jPanel29.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel29Layout = new javax.swing.GroupLayout(jPanel29);
        jPanel29.setLayout(jPanel29Layout);
        jPanel29Layout.setHorizontalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 70, Short.MAX_VALUE)
        );
        jPanel29Layout.setVerticalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 290, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 70, 290));

        jPanel30.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 290, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel31.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel31Layout = new javax.swing.GroupLayout(jPanel31);
        jPanel31.setLayout(jPanel31Layout);
        jPanel31Layout.setHorizontalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );
        jPanel31Layout.setVerticalGroup(
            jPanel31Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 240, 420, 50));

        jPanel32.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel32Layout = new javax.swing.GroupLayout(jPanel32);
        jPanel32.setLayout(jPanel32Layout);
        jPanel32Layout.setHorizontalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );
        jPanel32Layout.setVerticalGroup(
            jPanel32Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, -1, 40));

        javax.swing.GroupLayout MenuBorrarCamposLayout = new javax.swing.GroupLayout(MenuBorrarCampos.getContentPane());
        MenuBorrarCampos.getContentPane().setLayout(MenuBorrarCamposLayout);
        MenuBorrarCamposLayout.setHorizontalGroup(
            MenuBorrarCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 484, Short.MAX_VALUE)
        );
        MenuBorrarCamposLayout.setVerticalGroup(
            MenuBorrarCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 269, Short.MAX_VALUE)
        );

        MenuListarCampos.setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        MenuListarCampos.setTitle("Listar Campos");

        jPanel6.setBackground(new java.awt.Color(255, 255, 153));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Listar_ListadoCampos.setBackground(new java.awt.Color(255, 255, 255));
        Listar_ListadoCampos.setColumns(20);
        Listar_ListadoCampos.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        Listar_ListadoCampos.setRows(5);
        Listar_ListadoCampos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        Listar_ListadoCampos.setEnabled(false);
        jScrollPane2.setViewportView(Listar_ListadoCampos);

        jPanel6.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, 420, 330));

        JL_22.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        JL_22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JL_22.setText("Listado de Campos");
        jPanel6.add(JL_22, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 60, 173, -1));

        Listar_Salir.setBackground(new java.awt.Color(255, 0, 0));
        Listar_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Listar_Salir.setForeground(new java.awt.Color(255, 255, 255));
        Listar_Salir.setText("Salir");
        Listar_Salir.setBorder(null);
        Listar_Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Listar_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Listar_SalirActionPerformed(evt);
            }
        });
        jPanel6.add(Listar_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 450, 260, 34));

        jPanel33.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel33Layout = new javax.swing.GroupLayout(jPanel33);
        jPanel33.setLayout(jPanel33Layout);
        jPanel33Layout.setHorizontalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel33Layout.setVerticalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, -10, 50, 550));

        jPanel34.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel34Layout = new javax.swing.GroupLayout(jPanel34);
        jPanel34.setLayout(jPanel34Layout);
        jPanel34Layout.setHorizontalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel34Layout.setVerticalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, -1, 560));

        jPanel35.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel35Layout = new javax.swing.GroupLayout(jPanel35);
        jPanel35.setLayout(jPanel35Layout);
        jPanel35Layout.setHorizontalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel35Layout.setVerticalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 500, 600, 50));

        jPanel36.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel36Layout = new javax.swing.GroupLayout(jPanel36);
        jPanel36.setLayout(jPanel36Layout);
        jPanel36Layout.setHorizontalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel36Layout.setVerticalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel6.add(jPanel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout MenuListarCamposLayout = new javax.swing.GroupLayout(MenuListarCampos.getContentPane());
        MenuListarCampos.getContentPane().setLayout(MenuListarCamposLayout);
        MenuListarCamposLayout.setHorizontalGroup(
            MenuListarCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuListarCamposLayout.setVerticalGroup(
            MenuListarCamposLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        MenuRegistros.setTitle("Menu Registros");

        PanelMenuRegistros.setBackground(new java.awt.Color(204, 153, 255));
        PanelMenuRegistros.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Registros_Crear.setBackground(new java.awt.Color(0, 0, 0));
        Registros_Crear.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Crear.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Crear.setText("Crear Registro");
        Registros_Crear.setBorder(null);
        Registros_Crear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Registros_Crear, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 110, 365, 34));

        Registros_Buscar.setBackground(new java.awt.Color(0, 0, 0));
        Registros_Buscar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Buscar.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Buscar.setText("Buscar Registro");
        Registros_Buscar.setBorder(null);
        Registros_Buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Registros_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 160, 365, 34));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Menu Registros");
        PanelMenuRegistros.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 451, -1));

        Modificar_Registros.setBackground(new java.awt.Color(0, 0, 0));
        Modificar_Registros.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Modificar_Registros.setForeground(new java.awt.Color(255, 255, 255));
        Modificar_Registros.setText("Modificar Registro");
        Modificar_Registros.setBorder(null);
        Modificar_Registros.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Modificar_Registros, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 210, 365, 34));

        Registros_Borrar.setBackground(new java.awt.Color(0, 0, 0));
        Registros_Borrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Borrar.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Borrar.setText("Borrar Registro");
        Registros_Borrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Registros_Borrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 260, 365, 34));

        Registros_Listar.setBackground(new java.awt.Color(0, 0, 0));
        Registros_Listar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Listar.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Listar.setText("Listar Registros");
        Registros_Listar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Registros_Listar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 365, 34));

        Registros_Cruzar.setBackground(new java.awt.Color(0, 0, 0));
        Registros_Cruzar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Cruzar.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Cruzar.setText("Cruzar Archivos");
        Registros_Cruzar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PanelMenuRegistros.add(Registros_Cruzar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 360, 365, 34));

        Registros_Salir.setBackground(new java.awt.Color(255, 0, 0));
        Registros_Salir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Registros_Salir.setForeground(new java.awt.Color(255, 255, 255));
        Registros_Salir.setText("Salir");
        Registros_Salir.setBorder(null);
        Registros_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Registros_SalirActionPerformed(evt);
            }
        });
        PanelMenuRegistros.add(Registros_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, 170, 34));

        jPanel37.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel37Layout = new javax.swing.GroupLayout(jPanel37);
        jPanel37.setLayout(jPanel37Layout);
        jPanel37Layout.setHorizontalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 84, Short.MAX_VALUE)
        );
        jPanel37Layout.setVerticalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );

        PanelMenuRegistros.add(jPanel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(679, -1, -1, 510));

        jPanel38.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 84, Short.MAX_VALUE)
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );

        PanelMenuRegistros.add(jPanel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel39.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel39Layout = new javax.swing.GroupLayout(jPanel39);
        jPanel39.setLayout(jPanel39Layout);
        jPanel39Layout.setHorizontalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel39Layout.setVerticalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        PanelMenuRegistros.add(jPanel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 460, 600, 50));

        jPanel40.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel40Layout = new javax.swing.GroupLayout(jPanel40);
        jPanel40.setLayout(jPanel40Layout);
        jPanel40Layout.setHorizontalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        jPanel40Layout.setVerticalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        PanelMenuRegistros.add(jPanel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, -1));

        javax.swing.GroupLayout MenuRegistrosLayout = new javax.swing.GroupLayout(MenuRegistros.getContentPane());
        MenuRegistros.getContentPane().setLayout(MenuRegistrosLayout);
        MenuRegistrosLayout.setHorizontalGroup(
            MenuRegistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelMenuRegistros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuRegistrosLayout.setVerticalGroup(
            MenuRegistrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelMenuRegistros, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel50.setBackground(new java.awt.Color(204, 153, 255));
        jPanel50.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel51.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel51Layout = new javax.swing.GroupLayout(jPanel51);
        jPanel51.setLayout(jPanel51Layout);
        jPanel51Layout.setHorizontalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel51Layout.setVerticalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel50.add(jPanel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 470));

        jPanel52.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel52Layout = new javax.swing.GroupLayout(jPanel52);
        jPanel52.setLayout(jPanel52Layout);
        jPanel52Layout.setHorizontalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel52Layout.setVerticalGroup(
            jPanel52Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel50.add(jPanel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 40, 470));

        jPanel53.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel53Layout = new javax.swing.GroupLayout(jPanel53);
        jPanel53.setLayout(jPanel53Layout);
        jPanel53Layout.setHorizontalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel53Layout.setVerticalGroup(
            jPanel53Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel50.add(jPanel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 430, 800, 40));

        jPanel54.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel54Layout = new javax.swing.GroupLayout(jPanel54);
        jPanel54.setLayout(jPanel54Layout);
        jPanel54Layout.setHorizontalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel54Layout.setVerticalGroup(
            jPanel54Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel50.add(jPanel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel12.setBackground(new java.awt.Color(102, 102, 102));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Crear Registro");
        jPanel50.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 210, 40));

        CR_Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane5.setViewportView(CR_Tabla);

        jPanel50.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 650, 230));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel13.setText("Ingresar los datos en esta tabla");
        jPanel50.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 630, -1));

        CR_Agregar1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        CR_Agregar1.setText("Agregar");
        CR_Agregar1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel50.add(CR_Agregar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 380, 90, 40));

        CR_Salir1.setBackground(new java.awt.Color(255, 0, 0));
        CR_Salir1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        CR_Salir1.setForeground(new java.awt.Color(255, 255, 255));
        CR_Salir1.setText("Salir");
        CR_Salir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CR_Salir1ActionPerformed(evt);
            }
        });
        jPanel50.add(CR_Salir1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 380, 90, 40));

        javax.swing.GroupLayout MenuCrearRegistroLayout = new javax.swing.GroupLayout(MenuCrearRegistro.getContentPane());
        MenuCrearRegistro.getContentPane().setLayout(MenuCrearRegistroLayout);
        MenuCrearRegistroLayout.setHorizontalGroup(
            MenuCrearRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel50, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuCrearRegistroLayout.setVerticalGroup(
            MenuCrearRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jPanel17.setBackground(new java.awt.Color(204, 153, 255));
        jPanel17.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel41.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel41Layout = new javax.swing.GroupLayout(jPanel41);
        jPanel41.setLayout(jPanel41Layout);
        jPanel41Layout.setHorizontalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel41Layout.setVerticalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel17.add(jPanel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 470));

        jPanel42.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel42Layout = new javax.swing.GroupLayout(jPanel42);
        jPanel42.setLayout(jPanel42Layout);
        jPanel42Layout.setHorizontalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel42Layout.setVerticalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel17.add(jPanel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 40, 470));

        jPanel43.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel43Layout = new javax.swing.GroupLayout(jPanel43);
        jPanel43.setLayout(jPanel43Layout);
        jPanel43Layout.setHorizontalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel43Layout.setVerticalGroup(
            jPanel43Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel17.add(jPanel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 430, 800, 40));

        jPanel44.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel44Layout = new javax.swing.GroupLayout(jPanel44);
        jPanel44.setLayout(jPanel44Layout);
        jPanel44Layout.setHorizontalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel44Layout.setVerticalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel17.add(jPanel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel8.setBackground(new java.awt.Color(102, 102, 102));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Listar Registros");
        jPanel17.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 210, 40));

        LR_Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(LR_Tabla);

        jPanel17.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 650, 230));

        LR_Salir.setBackground(new java.awt.Color(255, 0, 0));
        LR_Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LR_Salir.setForeground(new java.awt.Color(255, 255, 255));
        LR_Salir.setText("Salir");
        LR_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LR_SalirActionPerformed(evt);
            }
        });
        jPanel17.add(LR_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 380, 90, 40));

        javax.swing.GroupLayout MenuListarRegistroLayout = new javax.swing.GroupLayout(MenuListarRegistro.getContentPane());
        MenuListarRegistro.getContentPane().setLayout(MenuListarRegistroLayout);
        MenuListarRegistroLayout.setHorizontalGroup(
            MenuListarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuListarRegistroLayout.setVerticalGroup(
            MenuListarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jPanel45.setBackground(new java.awt.Color(204, 153, 255));
        jPanel45.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel46.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel46Layout = new javax.swing.GroupLayout(jPanel46);
        jPanel46.setLayout(jPanel46Layout);
        jPanel46Layout.setHorizontalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel46Layout.setVerticalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel45.add(jPanel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 470));

        jPanel47.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel47Layout = new javax.swing.GroupLayout(jPanel47);
        jPanel47.setLayout(jPanel47Layout);
        jPanel47Layout.setHorizontalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel47Layout.setVerticalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel45.add(jPanel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 40, 470));

        jPanel48.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel48Layout = new javax.swing.GroupLayout(jPanel48);
        jPanel48.setLayout(jPanel48Layout);
        jPanel48Layout.setHorizontalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel48Layout.setVerticalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel45.add(jPanel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 800, 40));

        jPanel49.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel49Layout = new javax.swing.GroupLayout(jPanel49);
        jPanel49.setLayout(jPanel49Layout);
        jPanel49Layout.setHorizontalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel49Layout.setVerticalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel45.add(jPanel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel10.setBackground(new java.awt.Color(102, 102, 102));
        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Buscar Registro");
        jPanel45.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 210, 40));

        BR_Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(BR_Tabla);

        jPanel45.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, 650, 230));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel11.setText("Registros");
        jPanel45.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 160, 20));

        BR_Buscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BR_Buscar.setText("Buscar");
        BR_Buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel45.add(BR_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 130, 90, 30));

        BR_Salir.setBackground(new java.awt.Color(255, 0, 0));
        BR_Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BR_Salir.setForeground(new java.awt.Color(255, 255, 255));
        BR_Salir.setText("Salir");
        BR_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BR_SalirActionPerformed(evt);
            }
        });
        jPanel45.add(BR_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 420, 90, 30));
        jPanel45.add(BR_TextField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 270, -1));

        jPanel45.add(BR_Registros, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 160, -1));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel18.setText("Ingresar los datos en este text field");
        jPanel45.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 100, 210, 20));

        javax.swing.GroupLayout MenuBuscarRegistroLayout = new javax.swing.GroupLayout(MenuBuscarRegistro.getContentPane());
        MenuBuscarRegistro.getContentPane().setLayout(MenuBuscarRegistroLayout);
        MenuBuscarRegistroLayout.setHorizontalGroup(
            MenuBuscarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuBuscarRegistroLayout.setVerticalGroup(
            MenuBuscarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel65.setBackground(new java.awt.Color(204, 153, 255));
        jPanel65.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel66.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel66Layout = new javax.swing.GroupLayout(jPanel66);
        jPanel66.setLayout(jPanel66Layout);
        jPanel66Layout.setHorizontalGroup(
            jPanel66Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel66Layout.setVerticalGroup(
            jPanel66Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel65.add(jPanel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 470));

        jPanel67.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel67Layout = new javax.swing.GroupLayout(jPanel67);
        jPanel67.setLayout(jPanel67Layout);
        jPanel67Layout.setHorizontalGroup(
            jPanel67Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel67Layout.setVerticalGroup(
            jPanel67Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel65.add(jPanel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 40, 470));

        jPanel68.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel68Layout = new javax.swing.GroupLayout(jPanel68);
        jPanel68.setLayout(jPanel68Layout);
        jPanel68Layout.setHorizontalGroup(
            jPanel68Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel68Layout.setVerticalGroup(
            jPanel68Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel65.add(jPanel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 800, 40));

        jPanel69.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel69Layout = new javax.swing.GroupLayout(jPanel69);
        jPanel69.setLayout(jPanel69Layout);
        jPanel69Layout.setHorizontalGroup(
            jPanel69Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel69Layout.setVerticalGroup(
            jPanel69Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel65.add(jPanel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel19.setBackground(new java.awt.Color(102, 102, 102));
        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Modificar Registro");
        jPanel65.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 230, 40));

        MR_Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane8.setViewportView(MR_Tabla);

        jPanel65.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, 650, 230));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel20.setText("Registros");
        jPanel65.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 160, 20));

        MR_Modificar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        MR_Modificar.setText("Modificar");
        MR_Modificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel65.add(MR_Modificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, 90, 30));

        MR_Salir.setBackground(new java.awt.Color(255, 0, 0));
        MR_Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        MR_Salir.setForeground(new java.awt.Color(255, 255, 255));
        MR_Salir.setText("Salir");
        MR_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MR_SalirActionPerformed(evt);
            }
        });
        jPanel65.add(MR_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 420, 90, 30));
        jPanel65.add(MR_Textfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 280, -1));

        jPanel65.add(MR_Registros, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 160, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel21.setText("Ingresar los datos en este text field");
        jPanel65.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 100, 210, 20));

        MR_Buscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        MR_Buscar.setText("Buscar");
        MR_Buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel65.add(MR_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 130, 90, 30));

        javax.swing.GroupLayout MenuModificarRegistroLayout = new javax.swing.GroupLayout(MenuModificarRegistro.getContentPane());
        MenuModificarRegistro.getContentPane().setLayout(MenuModificarRegistroLayout);
        MenuModificarRegistroLayout.setHorizontalGroup(
            MenuModificarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel65, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuModificarRegistroLayout.setVerticalGroup(
            MenuModificarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel65, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel70.setBackground(new java.awt.Color(204, 153, 255));
        jPanel70.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel71.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel71Layout = new javax.swing.GroupLayout(jPanel71);
        jPanel71.setLayout(jPanel71Layout);
        jPanel71Layout.setHorizontalGroup(
            jPanel71Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel71Layout.setVerticalGroup(
            jPanel71Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel70.add(jPanel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 40, 470));

        jPanel72.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel72Layout = new javax.swing.GroupLayout(jPanel72);
        jPanel72.setLayout(jPanel72Layout);
        jPanel72Layout.setHorizontalGroup(
            jPanel72Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );
        jPanel72Layout.setVerticalGroup(
            jPanel72Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 470, Short.MAX_VALUE)
        );

        jPanel70.add(jPanel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 40, 470));

        jPanel73.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel73Layout = new javax.swing.GroupLayout(jPanel73);
        jPanel73.setLayout(jPanel73Layout);
        jPanel73Layout.setHorizontalGroup(
            jPanel73Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel73Layout.setVerticalGroup(
            jPanel73Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel70.add(jPanel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 800, 40));

        jPanel74.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout jPanel74Layout = new javax.swing.GroupLayout(jPanel74);
        jPanel74.setLayout(jPanel74Layout);
        jPanel74Layout.setHorizontalGroup(
            jPanel74Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel74Layout.setVerticalGroup(
            jPanel74Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel70.add(jPanel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jLabel22.setBackground(new java.awt.Color(102, 102, 102));
        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Eliminar Registro");
        jPanel70.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 230, 40));

        ER_Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane9.setViewportView(ER_Tabla);

        jPanel70.add(jScrollPane9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, 650, 230));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel23.setText("Registros");
        jPanel70.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 160, 20));

        ER_Eliminar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ER_Eliminar.setText("Borrar");
        ER_Eliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel70.add(ER_Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 420, 90, 30));

        ER_Salir.setBackground(new java.awt.Color(255, 0, 0));
        ER_Salir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ER_Salir.setForeground(new java.awt.Color(255, 255, 255));
        ER_Salir.setText("Salir");
        ER_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ER_SalirActionPerformed(evt);
            }
        });
        jPanel70.add(ER_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 420, 90, 30));
        jPanel70.add(ER_Textfield, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 280, -1));

        jPanel70.add(ER_Registros, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 160, -1));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel24.setText("Ingresar los datos en este text field");
        jPanel70.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 100, 210, 20));

        ER_Buscar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ER_Buscar.setText("Buscar");
        ER_Buscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel70.add(ER_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 130, 90, 30));

        javax.swing.GroupLayout MenuBorrarRegistroLayout = new javax.swing.GroupLayout(MenuBorrarRegistro.getContentPane());
        MenuBorrarRegistro.getContentPane().setLayout(MenuBorrarRegistroLayout);
        MenuBorrarRegistroLayout.setHorizontalGroup(
            MenuBorrarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel70, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        MenuBorrarRegistroLayout.setVerticalGroup(
            MenuBorrarRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel70, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        TA_ArchivoAbierto.setColumns(20);
        TA_ArchivoAbierto.setRows(5);
        TA_ArchivoAbierto.setEnabled(false);
        jScrollPane1.setViewportView(TA_ArchivoAbierto);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("File Manager Project");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 60, 300, 50));

        Exit.setBackground(new java.awt.Color(255, 0, 0));
        Exit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Exit.setForeground(new java.awt.Color(255, 255, 255));
        Exit.setText("Salir de Programa");
        Exit.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Exit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExitActionPerformed(evt);
            }
        });
        jPanel1.add(Exit, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, 140, 30));

        CreateFile.setText("Crear Archivo");
        CreateFile.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        CreateFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CreateFileActionPerformed(evt);
            }
        });
        jPanel1.add(CreateFile, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 130, 200, 30));

        Open.setText("Abrir Archivo");
        Open.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Open.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OpenActionPerformed(evt);
            }
        });
        jPanel1.add(Open, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 240, 200, 30));

        Test.setText("Crear Archivo de Prueba");
        Test.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel1.add(Test, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 200, 30));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 510, 30));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 0, -1, -1));

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 420, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 30, 420));

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 0, -1, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 564, 414));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CreateFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CreateFileActionPerformed
        try {
            Boolean existe = false;
            JFileChooser directorio = new JFileChooser();
            directorio.setApproveButtonText("Guardar");
            int seleccion = directorio.showOpenDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                File archivo = new File(directorio.getSelectedFile() + ".txt");
                BufferedWriter salida = new BufferedWriter(new FileWriter(archivo));
                salida.close();
                // Cargando el archivo a uno binario
                int ID;
                MA.cargarArchivo();
                for (int i = 0; i < MA.getLista_archivos().size(); i++) {
                    if (MA.getLista_archivos().get(i).getArchivo().getName().equals(archivo.getName())) {
                        existe = true;
                    } // Fin If
                } // Fin For
                if (existe == false) {
                    ID = MA.GenerarId();
                    archivo_actual = new Archivo(archivo, ID);
                    GuardarArchivo = archivo.getName();
                    MA.AddArchivo(archivo_actual);
                    MA.escribirArchivo();
                    archivo_actual = null;
                    JOptionPane.showMessageDialog(null, "Se ha creado su archivo exitosamente");
                } else {
                    JOptionPane.showMessageDialog(null, "No se puede crear el archivo porque ya existe");
                } // Fin If
            } // Fin If
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_CreateFileActionPerformed

    private void ExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExitActionPerformed
        System.exit(0);
    }//GEN-LAST:event_ExitActionPerformed

    private void OpenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OpenActionPerformed
        try {
            File archivo_abrir = null;
            FileReader fr = null;
            BufferedReader br = null;
            TA_ArchivoAbierto.setText("");
            JFileChooser filechooser = new JFileChooser();
            FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivo de Texto", "txt");
            FileNameExtensionFilter filtro2 = new FileNameExtensionFilter("Imagenes", "jpg", "png", "bmp");
            filechooser.setFileFilter(filtro);
            filechooser.addChoosableFileFilter(filtro2);
            int seleccion = filechooser.showOpenDialog(null);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                archivo_abrir = filechooser.getSelectedFile();
                GuardarArchivo = archivo_abrir.getName();
                boolean valid = false;
                MA.cargarArchivo();
                for (int i = 0; i < MA.getLista_archivos().size(); i++) {
                    if (MA.getLista_archivos().get(i).getArchivo().equals(archivo_abrir)) {
                        valid = true;
                        archivo_actual = MA.getLista_archivos().get(i);
                        formatear_CBbox_Modificar();
                        formatear_CBbox_borrar();
                        listar_campos();
                        for (int j = 0; j < archivo_actual.getCampos().size(); j++) {
                            campos_actuales.add(archivo_actual.getCampos().get(j));
                        } // Fin For
                        break;
                    } // Fin If
                } // Fin For
                if (!valid) {
                    // Cargar el archivo a uno binario
                    int ID;
                    MA.cargarArchivo();
                    ID = MA.GenerarId();
                    archivo_actual = new Archivo(archivo_abrir, ID);
                    GuardarArchivo = null;
                    MA.AddArchivo(archivo_actual);
                    MA.escribirArchivo();
                    formatear_CBbox_Modificar();
                    formatear_CBbox_borrar();
                    listar_campos();
                    GuardarArchivo = archivo_actual.getArchivo().getName();
                } // Fin If
                fr = new FileReader(archivo_abrir);
                br = new BufferedReader(fr);
                String linea;
                TA_ArchivoAbierto.append("");
                while ((linea = br.readLine()) != null) {
                    TA_ArchivoAbierto.append(linea);
                    TA_ArchivoAbierto.append("\n");
                } // Fin While
                try {
                    br.close();
                    fr.close();
                } catch (Exception e) {
                    e.printStackTrace();
                } // Fin Try Catch
                guardado = false;
                this.setVisible(false);
                MenuSecundario.pack();
                MenuSecundario.setLocationRelativeTo(null);
                MenuSecundario.setVisible(true);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se puede abrir el archivo porque no existe");
        } // Fin Try Catch
    }//GEN-LAST:event_OpenActionPerformed

    private void MenuSecundario_CamposMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MenuSecundario_CamposMouseClicked
        if (archivo_actual.getCant_Registros() >= 1) {
            JOptionPane.showMessageDialog(this, "No es posible modificar los campos de este archivo.");
        } else {
            this.setVisible(false);
            MenuSecundario.setVisible(false);
            MenuCampos.pack();
            MenuCampos.setLocationRelativeTo(this);
            MenuCampos.setVisible(true);
        } // Fin If
    }//GEN-LAST:event_MenuSecundario_CamposMouseClicked

    private void MenuSecundario_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MenuSecundario_SalirActionPerformed
        MenuSecundario.dispose();
        this.setVisible(true);
    }//GEN-LAST:event_MenuSecundario_SalirActionPerformed

    private void Campos_ListarCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_ListarCamposActionPerformed
        try {
            MenuCampos.setVisible(false);
            MenuListarCampos.setModal(true);
            MenuListarCampos.pack();
            MenuListarCampos.setLocationRelativeTo(this);
            MenuListarCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Campos_ListarCamposActionPerformed

    private void Campos_BorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_BorrarActionPerformed
        try {
            MenuCampos.setVisible(false);
            MenuBorrarCampos.setModal(true);
            MenuBorrarCampos.pack();
            MenuBorrarCampos.setLocationRelativeTo(this);
            MenuBorrarCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Campos_BorrarActionPerformed

    private void Campos_CrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_CrearActionPerformed
        try {
            Crear_Nombre.setText("");
            Crear_CB_Datos.setSelectedIndex(0);
            Crear_Longitud.setValue(1);
            Crear_LlavePrimaria.setSelected(false);
            Crear_LlaveSecundaria.setSelected(false);
            for (int i = 0; i < campos_actuales.size(); i++) {
                if (campos_actuales.get(i).isLlavePrimaria()) {
                    Crear_LlavePrimaria.setEnabled(false);
                } // Fin If
            } // Fin For
            for (int i = 0; i < campos_actuales.size(); i++) {
                if (campos_actuales.get(i).isLlave_secundaria()) {
                    Crear_LlaveSecundaria.setEnabled(false);
                } // Fin If
            } // Fin For
            MenuCampos.setVisible(false);
            MenuCrearCampos.setModal(true);
            MenuCrearCampos.pack();
            MenuCrearCampos.setLocationRelativeTo(this);
            MenuCrearCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Campos_CrearActionPerformed

    private void Campos_ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_ModificarActionPerformed
        try {
            Modificar_Campo.setSelectedIndex(0);
            Modificar_Nombre.setText("");
            Modificar_CB_Campo.setSelectedIndex(0);
            Modificar_Longitud.setValue(1);
            Modificar_LlavePrimaria.setSelected(false);
            Modificar_LlaveSecundaria.setSelected(false);
            Modificar_LlavePrimaria.setEnabled(false);
            MenuCampos.setVisible(false);
            MenuModificarCampos.setModal(true);
            MenuModificarCampos.pack();
            MenuModificarCampos.setLocationRelativeTo(this);
            MenuModificarCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Campos_ModificarActionPerformed

    private void Crear_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Crear_SalirActionPerformed
        try {
            Crear_LlavePrimaria.setEnabled(true);
            Crear_LlaveSecundaria.setEnabled(true);
            MenuCrearCampos.setVisible(false);
            MenuCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Crear_SalirActionPerformed

    private void Modificar_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Modificar_SalirActionPerformed
        try {
            Modificar_LlaveSecundaria.setEnabled(true);
            MenuModificarCampos.setVisible(false);
            MenuCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Modificar_SalirActionPerformed

    private void Borrar_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Borrar_SalirActionPerformed
        try {
            MenuBorrarCampos.setVisible(false);
            MenuCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Borrar_SalirActionPerformed

    private void Listar_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Listar_SalirActionPerformed
        try {
            MenuListarCampos.setVisible(false);
            MenuCampos.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Listar_SalirActionPerformed

    private void MenuSecundario_RegistrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MenuSecundario_RegistrosMouseClicked
        int existe_llave_Secundaria = 0;
        for (int i = 0; i < archivo_actual.getCampos().size(); i++) {
            if (archivo_actual.getCampos().get(i).isLlave_secundaria()) {
                existe_llave_Secundaria++;
                break;
            } // Fin If
        } // Fin For
        if (archivo_actual.getCampos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No existen campos.");
        } else if (existe_llave_Secundaria == 0) {
            JOptionPane.showMessageDialog(this, "No se encontraron llaves secundarias..");
            return;
        } else if (!archivo_actual.getCampos().isEmpty()) {
            //this.setVisible(false);
        } // Fin If
    }//GEN-LAST:event_MenuSecundario_RegistrosMouseClicked

    private void Registros_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Registros_SalirActionPerformed
        MenuRegistros.dispose();
        MenuSecundario.pack();
        MenuSecundario.setLocationRelativeTo(this);
        MenuSecundario.setVisible(true);
    }//GEN-LAST:event_Registros_SalirActionPerformed

    private void CR_Salir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CR_Salir1ActionPerformed
        MenuRegistros.pack();
        MenuRegistros.setLocationRelativeTo(this);
        MenuCrearRegistro.setVisible(false);
        MenuRegistros.setVisible(true);
    }//GEN-LAST:event_CR_Salir1ActionPerformed

    private void LR_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LR_SalirActionPerformed
        MenuRegistros.pack();
        MenuRegistros.setLocationRelativeTo(this);
        MenuListarRegistro.setVisible(false);
        MenuRegistros.setVisible(true);
    }//GEN-LAST:event_LR_SalirActionPerformed

    private void BR_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BR_SalirActionPerformed
        MenuRegistros.pack();
        MenuRegistros.setLocationRelativeTo(null);
        MenuBuscarRegistro.setVisible(false);
        MenuRegistros.setVisible(true);
    }//GEN-LAST:event_BR_SalirActionPerformed

    private void MR_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MR_SalirActionPerformed
        MenuRegistros.pack();
        MenuRegistros.setLocationRelativeTo(null);
        MenuModificarRegistro.setVisible(false);
        MenuRegistros.setVisible(true);
    }//GEN-LAST:event_MR_SalirActionPerformed

    private void ER_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ER_SalirActionPerformed
        MenuRegistros.pack();
        MenuRegistros.setLocationRelativeTo(null);
        MenuBorrarRegistro.setVisible(false);
        MenuRegistros.setVisible(true);
    }//GEN-LAST:event_ER_SalirActionPerformed

    private void Crear_CrearCampoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Crear_CrearCampoActionPerformed
        try {
            guardado = true;
            boolean existe = false;
            String nombre = Crear_Nombre.getText();
            // Validacion del campo para ver si el nombre ya existe
            for (int i = 0; i < campos_actuales.size(); i++) {
                if (campos_actuales.get(i).getNombre().equals(nombre)) {
                    existe = true;
                } // Fin If
            }// Fin For
            String tipo_de_dato;
            int longitud;
            tipo_de_dato = (String) Crear_CB_Datos.getSelectedItem();
            longitud = Integer.parseInt(Crear_Longitud.getValue().toString());
            boolean llave_primaria = false;
            boolean llave_secundaria = false;
            if (Crear_LlavePrimaria.isSelected() == true && Crear_LlaveSecundaria.isSelected() == true) {
                llave_primaria = true;
                llave_secundaria = true;
            } else if (Crear_LlavePrimaria.isSelected() == false && Crear_LlaveSecundaria.isSelected() == true) {
                llave_primaria = false;
                llave_secundaria = true;
            } else if (Crear_LlavePrimaria.isSelected() == true && Crear_LlaveSecundaria.isSelected() == false) {
                llave_primaria = true;
                llave_secundaria = false;
            } // Fin If
            int ID_campo, ID_archivo;
            ID_campo = GenerarIDCampo();
            ID_archivo = archivo_actual.getID();
            Campos campo_nuevo = new Campos(ID_campo, ID_archivo, nombre, tipo_de_dato, longitud, llave_primaria, llave_secundaria);
            if (campos_actuales.isEmpty()) {
                if (nombre.equals("")) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un nombre para el campo");
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                } else if (llave_primaria == false) {
                    JOptionPane.showMessageDialog(null, "El primer campo ingresado debe ser una llave primaria");
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                } else if (llave_primaria == true && llave_secundaria == true) {
                    JOptionPane.showMessageDialog(null, "No se puede seleccionar que sea llave primaria y secundaria a la vez");
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                } else if (longitud < 1) {
                    JOptionPane.showMessageDialog(null, "La longitud del campo no puede ser negativa");
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                } else {
                    campo_actual = campo_nuevo;
                    campos_actuales.add(campo_nuevo);
                    añadir_campo_txt(campo_nuevo);
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    for (int i = 0; i < campos_actuales.size(); i++) {
                        if (campos_actuales.get(i).isLlavePrimaria()) {
                            Crear_LlavePrimaria.setEnabled(false);
                        } // Fin If
                    } // Fin For
                    for (int i = 0; i < campos_actuales.size(); i++) {
                        if (campos_actuales.get(i).isLlave_secundaria()) {
                            Crear_LlaveSecundaria.setEnabled(false);
                        } // Fin If
                    } // Fin For
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                    secreo = true;
                } // Fin If
            } else {
                if (existe == false) {
                    if (nombre.equals("")) {
                        JOptionPane.showMessageDialog(null, "Debe ingresar un nombre para el campo");
                        Crear_Nombre.setText("");
                        Crear_CB_Datos.setSelectedIndex(0);
                        Crear_Longitud.setValue(1);
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlavePrimaria()) {
                                Crear_LlavePrimaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlave_secundaria()) {
                                Crear_LlaveSecundaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        Crear_LlavePrimaria.setSelected(false);
                        Crear_LlaveSecundaria.setSelected(false);
                    } else if (llave_primaria == true && llave_secundaria == true) {
                        JOptionPane.showMessageDialog(null, "No se puede seleccionar que sea llave primaria y secundaria a la vez");
                        Crear_Nombre.setText("");
                        Crear_CB_Datos.setSelectedIndex(0);
                        Crear_Longitud.setValue(1);
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlavePrimaria()) {
                                Crear_LlavePrimaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlave_secundaria()) {
                                Crear_LlaveSecundaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        Crear_LlavePrimaria.setSelected(false);
                        Crear_LlaveSecundaria.setSelected(false);
                    } else if (longitud < 1) {
                        JOptionPane.showMessageDialog(null, "La longitud del campo no puede ser negativa");
                        Crear_Nombre.setText("");
                        Crear_CB_Datos.setSelectedIndex(0);
                        Crear_Longitud.setValue(1);
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlavePrimaria()) {
                                Crear_LlavePrimaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlave_secundaria()) {
                                Crear_LlaveSecundaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        Crear_LlavePrimaria.setSelected(false);
                        Crear_LlaveSecundaria.setSelected(false);
                    } else {
                        campo_actual = campo_nuevo;
                        campos_actuales.add(campo_nuevo);
                        añadir_campo_txt(campo_nuevo);
                        Crear_Nombre.setText("");
                        Crear_CB_Datos.setSelectedIndex(0);
                        Crear_Longitud.setValue(1);
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlavePrimaria()) {
                                Crear_LlavePrimaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        for (int i = 0; i < campos_actuales.size(); i++) {
                            if (campos_actuales.get(i).isLlave_secundaria()) {
                                Crear_LlaveSecundaria.setEnabled(false);
                            } // Fin If
                        } // Fin For
                        Crear_LlavePrimaria.setSelected(false);
                        Crear_LlaveSecundaria.setSelected(false);
                        secreo = true;
                    } // Fin If
                } else {
                    JOptionPane.showMessageDialog(null, "No se puede crear el campo porque ya existe un campo con el mismo nombre");
                    Crear_Nombre.setText("");
                    Crear_CB_Datos.setSelectedIndex(0);
                    Crear_Longitud.setValue(1);
                    for (int i = 0; i < campos_actuales.size(); i++) {
                        if (campos_actuales.get(i).isLlavePrimaria()) {
                            Crear_LlavePrimaria.setEnabled(false);
                        } // Fin If
                    } // Fin For
                    for (int i = 0; i < campos_actuales.size(); i++) {
                        if (campos_actuales.get(i).isLlave_secundaria()) {
                            Crear_LlaveSecundaria.setEnabled(false);
                        } // Fin If
                    } // Fin For
                    Crear_LlavePrimaria.setSelected(false);
                    Crear_LlaveSecundaria.setSelected(false);
                } // Fin If
            } // Fin If
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Crear_CrearCampoActionPerformed

    private void Modificar_CampoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Modificar_CampoItemStateChanged
        try {
            Campos campo_modificar;
            String nombre_campo_modificar;
            nombre_campo_modificar = (String) Modificar_Campo.getSelectedItem();
            campo_modificar = MatchNombreCampo(nombre_campo_modificar);
            if (campo_modificar != null) {
                Modificar_Nombre.setText(campo_modificar.getNombre());
                Modificar_CB_Campo.setSelectedItem(campo_modificar.getTipo_de_dato());
                Modificar_Longitud.setValue(campo_modificar.getLongitud());
                Modificar_LlavePrimaria.setSelected(campo_modificar.isLlavePrimaria());
                Modificar_LlaveSecundaria.setSelected(campo_modificar.isLlave_secundaria());
                campo_actual = campo_modificar;
                boolean hayllaveSecundaria = false;
                for (int i = 0; i < campos_actuales.size(); i++) {
                    if (campos_actuales.get(i).isLlave_secundaria()) {
                        hayllaveSecundaria = true;
                    } // Fin If
                } // Fin For
                if (hayllaveSecundaria == true && campo_modificar.isLlave_secundaria() == true) {
                    Modificar_LlaveSecundaria.setEnabled(true);
                } else if (hayllaveSecundaria == true && campo_modificar.isLlave_secundaria() == false) {
                    Modificar_LlaveSecundaria.setEnabled(false);
                } else {
                    Modificar_LlaveSecundaria.setEnabled(true);
                } // Fin If
                if (campo_modificar.isLlavePrimaria()) {
                    Modificar_LlaveSecundaria.setEnabled(false);
                } // Fin If
            } // Fin If 
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Modificar_CampoItemStateChanged

    private void Modificar_BTNModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Modificar_BTNModificarActionPerformed
        if (Modificar_Campo.getSelectedIndex() >= 1) {
            try {
                guardado = true;
                boolean existe = false;
                String nombre;
                int longitud;
                String tipo_de_dato;
                boolean llave_primaria = false;
                boolean llave_secundaria = false;
                nombre = Modificar_Nombre.getText();
                // VALIDACION QUE SE PUEDE BORRAR O CAMBIAR
                for (int i = 0; i < campos_actuales.size(); i++) {
                    if (i != Modificar_Campo.getSelectedIndex() - 1) {
                        if (campos_actuales.get(i).getNombre().equals(nombre)) {
                            existe = true;
                        } // Fin If
                    } // Fin If
                } // Fin For
                tipo_de_dato = (String) Modificar_CB_Campo.getSelectedItem();
                longitud = Integer.parseInt(Modificar_Longitud.getValue().toString());
                if (Modificar_LlavePrimaria.isSelected()) {
                    llave_primaria = true;
                } // Fin If
                if (Modificar_LlaveSecundaria.isSelected()) {
                    llave_secundaria = true;
                } // Fin If
                if (existe == false) {
                    if (nombre.equals("")) {
                        JOptionPane.showMessageDialog(null, "Debe ingresar un nombre para el campo");
                        Modificar_Nombre.setText("");
                        Modificar_CB_Campo.setSelectedIndex(0);
                        Modificar_Longitud.setValue(1);
                        Modificar_LlavePrimaria.setSelected(false);
                        Modificar_LlaveSecundaria.setSelected(false);
                        Modificar_Campo.setSelectedIndex(0);
                    } else if (longitud < 1) {
                        JOptionPane.showMessageDialog(null, "La longitud de un campo no puede ser negativa");
                        Modificar_Nombre.setText("");
                        Modificar_CB_Campo.setSelectedIndex(0);
                        Modificar_Longitud.setValue(1);
                        Modificar_LlavePrimaria.setSelected(false);
                        Modificar_LlaveSecundaria.setSelected(false);
                        Modificar_Campo.setSelectedIndex(0);
                    } else {
                        for (Campos campo : campos_actuales) {
                            if (campo.getID() == campo_actual.getID()) {
                                campo.setNombre(nombre);
                                campo.setTipo_de_dato(tipo_de_dato);
                                campo.setLongitud(longitud);
                                campo.setLlave_primaria(llave_primaria);
                                campo.setLlave_secundaria(llave_secundaria);
                            } // Fin If
                        } // Fin For
                        formatear_CBbox_Modificar();
                        formatear_CBbox_borrar();
                        cambios_txt();
                        Modificar_Nombre.setText("");
                        Modificar_CB_Campo.setSelectedIndex(0);
                        Modificar_Longitud.setValue(1);
                        Modificar_LlavePrimaria.setSelected(false);
                        Modificar_LlaveSecundaria.setSelected(false);
                        Modificar_Campo.setSelectedIndex(0);
                        JOptionPane.showMessageDialog(this, "¡Se ha modificado el campo exitosamente!");
                        semodifico = true;
                    } // Fin If
                } else {
                    JOptionPane.showMessageDialog(null, "No se puede modificar el campo porque ya existe un campo con el mismo nombre");
                    Modificar_Nombre.setText("");
                    Modificar_CB_Campo.setSelectedIndex(0);
                    Modificar_Longitud.setValue(1);
                    Modificar_LlavePrimaria.setSelected(false);
                    Modificar_LlaveSecundaria.setSelected(false);
                    Modificar_Campo.setSelectedIndex(0);
                } // Fin If
            } catch (Exception e) {
                e.printStackTrace();
            } // Fin Try Catch
        } else {
            JOptionPane.showMessageDialog(this, "Porfavor seleccione un campo para que sea modificado");
        } // Fin If
    }//GEN-LAST:event_Modificar_BTNModificarActionPerformed

    private void Borrar_CB_CampoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_Borrar_CB_CampoItemStateChanged
        try {
            Campos campo_borrar;
            String nombre_campo_borrar;
            nombre_campo_borrar = (String) Borrar_CB_Campo.getSelectedItem();
            campo_borrar = MatchNombreCampo(nombre_campo_borrar);
            if (campo_borrar != null) {
                campo_actual = campo_borrar;
            } // Fin If
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Borrar_CB_CampoItemStateChanged

    private void Borrar_BorrarCampoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Borrar_BorrarCampoActionPerformed
        if (Borrar_CB_Campo.getSelectedIndex() > 0) {
            try {
                boolean llave_primaria = false;
                for (int i = 0; i < campos_actuales.size(); i++) {
                    if (campos_actuales.get(i).getNombre() == campo_actual.getNombre()) {
                        llave_primaria = campos_actuales.get(i).isLlavePrimaria();
                    } // Fin If              
                } // Fin For
                if (llave_primaria) {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar el campo debido a que es llave primaria");
                    Borrar_CB_Campo.setSelectedIndex(0);
                } else {
                    guardado = true;
                    for (int i = 0; i < campos_actuales.size(); i++) {
                        if (campos_actuales.get(i).getNombre() == campo_actual.getNombre()) {
                            campos_actuales.remove(i);
                        } // Fin If              
                    } // Fin For
                    cambios_txt();
                    seborro = true;
                    formatear_CBbox_Modificar();
                    formatear_CBbox_borrar();
                    JOptionPane.showMessageDialog(this, "¡Se ha eliminado el campo exitosamente!");
                } // Fin If
            } catch (Exception e) {
                e.printStackTrace();
            } // Fin Try Catch
        } else {
            JOptionPane.showMessageDialog(this, "Porfavor seleccione un campo para que sea eliminado");
        } // Fin If
    }//GEN-LAST:event_Borrar_BorrarCampoActionPerformed

    private void Campos_SalvarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_SalvarArchivoActionPerformed
        try {
            // Actualiza el Text Area
            FileReader fr = null;
            BufferedReader br = null;
            fr = new FileReader(archivo_actual.getArchivo());
            br = new BufferedReader(fr);
            TA_ArchivoAbierto.setText("");
            String linea;
            while ((linea = br.readLine()) != null) {
                TA_ArchivoAbierto.append(linea);
            } // Fin While
            try {
                br.close();
                fr.close();
            } catch (Exception e) {
                e.printStackTrace();
            } // Fin Try Catch
            // Actualiza el file dentro del archivo binario
            EscribirCamposBinario();
            formatear_CBbox_Modificar();
            formatear_CBbox_borrar();
            listar_campos();
            if (secreo == true || semodifico == true || seborro == true) {
                JOptionPane.showMessageDialog(null, "Cambios Efectuados Correctamente");
            } // Fin If
            secreo = false;
            semodifico = false;
            seborro = false;
            guardado = false;
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch   
    }//GEN-LAST:event_Campos_SalvarArchivoActionPerformed

    private void Campos_CerrarArchivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Campos_CerrarArchivoActionPerformed
        try {
            if (guardado == true) {
                if (JOptionPane.showConfirmDialog(null, "Desea guardar los cambios en el archivo?", "Confirmacion", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                    // Actualiza el text area
                    FileReader fr = null;
                    BufferedReader br = null;
                    fr = new FileReader(archivo_actual.getArchivo());
                    br = new BufferedReader(fr);
                    TA_ArchivoAbierto.setText("");
                    String linea;
                    while ((linea = br.readLine()) != null) {
                        TA_ArchivoAbierto.append(linea);
                    } // Fin While
                    try {
                        br.close();
                        fr.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    } // Fin Try Catch
                    // Actualiza el file dentro del archivo binario
                    EscribirCamposBinario();
                    JOptionPane.showMessageDialog(this, "¡Se ha guardado el archivo exitosamente!");
                } else {
                    FileWriter fw = null;
                    BufferedWriter bw = null;
                    fw = new FileWriter(archivo_actual.getArchivo());
                    bw = new BufferedWriter(fw);
                    bw.write(TA_ArchivoAbierto.getText());
                    TA_ArchivoAbierto.setText("");
                    bw.flush();
                    MA.cargarArchivo();
                    for (Archivo archivo : MA.getLista_archivos()) {
                        if (archivo.getID() == archivo_actual.getID()) {
                            archivo.setArchivo(archivo_actual.getArchivo());
                            break;
                        } // Fin If
                    } // Fin For
                    MA.escribirArchivo();
                    try {
                        bw.close();
                        fw.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    } // Fin Try Catch
                } // Fin If
            } else {
                FileWriter fw = null;
                BufferedWriter bw = null;
                fw = new FileWriter(archivo_actual.getArchivo());
                bw = new BufferedWriter(fw);
                bw.write(TA_ArchivoAbierto.getText());
                TA_ArchivoAbierto.setText("");
                bw.flush();
                MA.cargarArchivo();
                for (Archivo archivo : MA.getLista_archivos()) {
                    if (archivo.getID() == archivo_actual.getID()) {
                        archivo.setArchivo(archivo_actual.getArchivo());
                        break;
                    } // Fin If
                } // Fin For
                MA.escribirArchivo();
                try {
                    bw.close();
                    fw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                } // Fin Try Catch
            } // Fin If
            GuardarArchivo = null;
            archivo_actual = null;
            campos_actuales.clear();
            MenuCampos.setVisible(false);
            this.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    }//GEN-LAST:event_Campos_CerrarArchivoActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }
    private Archivo archivo = new Archivo();
    private Archivo archivo_actual;
    private Campos campo_actual;
    private ArrayList<Campos> campos_actuales = new ArrayList();
    private Archivo_Manager MA = new Archivo_Manager("./Archivos.mda");
    private boolean guardado = false;
    private boolean semodifico = false;
    private boolean secreo = false;
    private boolean seborro = false;
    private String GuardarArchivo;
    private String llaveprimariaTemp;
    private String llavesecundariaTemp;
    
    public void limpiarArchivosEliminados(String archivoBinario) {
        try {
            // Cargar lista desde binario
            MA.cargarArchivo(); 
            ArrayList<Archivo> listaActual = MA.getLista_archivos();
            // Crear nueva lista con solo los archivos que existen físicamente
            ArrayList<Archivo> listaFiltrada = new ArrayList<>();
            for (Archivo arch : listaActual) {
                if (arch.getArchivo().exists()) {
                    listaFiltrada.add(arch);
                } else {
                    System.out.println("Archivo eliminado: " + arch.getArchivo().getAbsolutePath());
                }
            }
            // Reemplazar la lista y guardar de nuevo
            MA.setLista_archivos(listaFiltrada);
            MA.escribirArchivo();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public int GenerarIDCampo() {
        // CAMBIAR
        boolean valid;
        while (true) {
            valid = true;
            int ran;
            ran = 1 + random.nextInt(1000);
            for (Campos campo : archivo_actual.getCampos()) {
                if (campo.getID() == ran) {
                    valid = false;
                    break;
                } // Fin If
            } // Fin For
            if (valid) {
                return ran;
            } // Fin If
        } // Fin While
    } // Fin Generar ID Campo
    
    void EscribirCamposBinario() {
        try {
            archivo_actual.setCampos(campos_actuales);
            FileWriter fw = null;
            BufferedWriter bw = null;
            fw = new FileWriter(archivo_actual.getArchivo());
            bw = new BufferedWriter(fw);
            bw.write(TA_ArchivoAbierto.getText());
            bw.flush();
            MA.cargarArchivo();
            for (Archivo archivo : MA.getLista_archivos()) {
                if (archivo.getID() == archivo_actual.getID()) {
                    archivo.setArchivo(archivo_actual.getArchivo());
                    archivo.setCampos(campos_actuales);
                    break;
                } // Fin If
            } // Fin For
            MA.escribirArchivo();
            try {
                bw.close();
                fw.close();
            } catch (Exception e) {
                e.printStackTrace();
            } // Fin Try Catch
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    } // Fin Escribir Campos Binario
    
    void escribir_archivo_txt(String linea) {
        // Forma de Escribir:
        FileWriter fw = null;
        BufferedWriter bw = null;
        try {
            fw = new FileWriter(archivo_actual.getArchivo(), true);
            bw = new BufferedWriter(fw);
            bw.write(linea);
            bw.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
        try {
            bw.close();
            fw.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        } // Fin Try Catch
    } // Fin Escribir Archivo Txt
    
    public void cambios_txt() {
        // Forma de Escribir:
        FileWriter fw = null;
        BufferedWriter bw = null;
        try {
            String linea = "";
            for (int i = 0; i < campos_actuales.size(); i++) {
                linea += campos_actuales.get(i).campo_para_archivo();
            } // Fin For
            fw = new FileWriter(archivo_actual.getArchivo());
            bw = new BufferedWriter(fw);
            bw.write(linea);
            bw.flush();
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
        try {
            bw.close();
            fw.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        } // Fin Try Catch
    } // Fin Cambips Txt
        
    void añadir_campo_txt(Campos campo) {
        String linea = campo.campo_para_archivo();
        escribir_archivo_txt(linea);
        JOptionPane.showMessageDialog(this, "Se ha creado el campo exitosamente!");
    } // Fin Añadir Campo Txt
    
    public Campos MatchNombreCampo(String name) {
        for (Campos campos : campos_actuales) {
            if (campos.getNombre().equals(name)) {
                return campos;
            } // Fin If
        } // Fin For
        return null;
    } // Fin Match Nombre Campo
    
    void formatear_CBbox_Modificar() {
        DefaultComboBoxModel modelo = new DefaultComboBoxModel();
        modelo.addElement("Seleccione");
        for (int i = 0; i < campos_actuales.size(); i++) {
            Campos campo_temporal = campos_actuales.get(i);
            modelo.addElement(campo_temporal.getNombre());
        }// Fin If
        Modificar_Campo.setModel(modelo);
    } // Fin Formatear Combo Box Modificar
    
    void formatear_CBbox_borrar() {
        DefaultComboBoxModel modelo = new DefaultComboBoxModel();
        modelo.addElement("Seleccione");
        for (int i = 0; i < campos_actuales.size(); i++) {
            Campos campo_temporal = campos_actuales.get(i);
            modelo.addElement(campo_temporal.getNombre());
        }// Fin If
        Borrar_CB_Campo.setModel(modelo);
    } // Fin Formatear Combo Box Borrar
    
    void listar_campos() {
        try {
            Listar_ListadoCampos.setText("");
            for (int i = 0; i < archivo_actual.getCampos().size(); i++) {
                Listar_ListadoCampos.append(archivo_actual.getCampos().get(i).toString());
            } // Fin For
        } catch (Exception e) {
            e.printStackTrace();
        } // Fin Try Catch
    } // Fin Listar Campos
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BR_Buscar;
    private javax.swing.JComboBox<String> BR_Registros;
    private javax.swing.JButton BR_Salir;
    private javax.swing.JTable BR_Tabla;
    private javax.swing.JTextField BR_TextField;
    private javax.swing.JButton Borrar_BorrarCampo;
    private javax.swing.JComboBox<String> Borrar_CB_Campo;
    private javax.swing.JButton Borrar_Salir;
    private javax.swing.JButton CR_Agregar1;
    private javax.swing.JButton CR_Salir1;
    private javax.swing.JTable CR_Tabla;
    private javax.swing.JButton Campos_Borrar;
    private javax.swing.JButton Campos_CerrarArchivo;
    private javax.swing.JButton Campos_Crear;
    private javax.swing.JButton Campos_ListarCampos;
    private javax.swing.JButton Campos_Modificar;
    private javax.swing.JButton Campos_SalvarArchivo;
    private javax.swing.JComboBox<String> Crear_CB_Datos;
    private javax.swing.JButton Crear_CrearCampo;
    private javax.swing.JRadioButton Crear_LlavePrimaria;
    private javax.swing.JRadioButton Crear_LlaveSecundaria;
    private javax.swing.JSpinner Crear_Longitud;
    private javax.swing.JTextField Crear_Nombre;
    private javax.swing.JButton Crear_Salir;
    private javax.swing.JButton CreateFile;
    private javax.swing.JButton ER_Buscar;
    private javax.swing.JButton ER_Eliminar;
    private javax.swing.JComboBox<String> ER_Registros;
    private javax.swing.JButton ER_Salir;
    private javax.swing.JTable ER_Tabla;
    private javax.swing.JTextField ER_Textfield;
    private javax.swing.JButton Exit;
    private javax.swing.JLabel JL_11;
    private javax.swing.JLabel JL_14;
    private javax.swing.JLabel JL_15;
    private javax.swing.JLabel JL_16;
    private javax.swing.JLabel JL_18;
    private javax.swing.JLabel JL_22;
    private javax.swing.JLabel JL_5;
    private javax.swing.JLabel JL_7;
    private javax.swing.JLabel JL_8;
    private javax.swing.JLabel JL_9;
    private javax.swing.JButton LR_Salir;
    private javax.swing.JTable LR_Tabla;
    private javax.swing.JTextArea Listar_ListadoCampos;
    private javax.swing.JButton Listar_Salir;
    private javax.swing.JButton MR_Buscar;
    private javax.swing.JButton MR_Modificar;
    private javax.swing.JComboBox<String> MR_Registros;
    private javax.swing.JButton MR_Salir;
    private javax.swing.JTable MR_Tabla;
    private javax.swing.JTextField MR_Textfield;
    private javax.swing.JDialog MenuBorrarCampos;
    private javax.swing.JDialog MenuBorrarRegistro;
    private javax.swing.JDialog MenuBuscarRegistro;
    private javax.swing.JFrame MenuCampos;
    private javax.swing.JDialog MenuCrearCampos;
    private javax.swing.JDialog MenuCrearRegistro;
    private javax.swing.JDialog MenuListarCampos;
    private javax.swing.JDialog MenuListarRegistro;
    private javax.swing.JDialog MenuModificarCampos;
    private javax.swing.JDialog MenuModificarRegistro;
    private javax.swing.JFrame MenuRegistros;
    private javax.swing.JFrame MenuSecundario;
    private javax.swing.JPanel MenuSecundarioPanel;
    private javax.swing.JButton MenuSecundario_Campos;
    private javax.swing.JButton MenuSecundario_Indices;
    private javax.swing.JButton MenuSecundario_Registros;
    private javax.swing.JButton MenuSecundario_Salir;
    private javax.swing.JButton MenuSecundario_Utilidades;
    private javax.swing.JButton Modificar_BTNModificar;
    private javax.swing.JComboBox<String> Modificar_CB_Campo;
    private javax.swing.JComboBox<String> Modificar_Campo;
    private javax.swing.JRadioButton Modificar_LlavePrimaria;
    private javax.swing.JRadioButton Modificar_LlaveSecundaria;
    private javax.swing.JSpinner Modificar_Longitud;
    private javax.swing.JTextField Modificar_Nombre;
    private javax.swing.JButton Modificar_Registros;
    private javax.swing.JButton Modificar_Salir;
    private javax.swing.JButton Open;
    private javax.swing.JPanel PanelMenuRegistros;
    private javax.swing.JButton Registros_Borrar;
    private javax.swing.JButton Registros_Buscar;
    private javax.swing.JButton Registros_Crear;
    private javax.swing.JButton Registros_Cruzar;
    private javax.swing.JButton Registros_Listar;
    private javax.swing.JButton Registros_Salir;
    private javax.swing.JTextArea TA_ArchivoAbierto;
    private javax.swing.JButton Test;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jP_CrearCampo;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JPanel jPanel49;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JPanel jPanel52;
    private javax.swing.JPanel jPanel53;
    private javax.swing.JPanel jPanel54;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel65;
    private javax.swing.JPanel jPanel66;
    private javax.swing.JPanel jPanel67;
    private javax.swing.JPanel jPanel68;
    private javax.swing.JPanel jPanel69;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel70;
    private javax.swing.JPanel jPanel71;
    private javax.swing.JPanel jPanel72;
    private javax.swing.JPanel jPanel73;
    private javax.swing.JPanel jPanel74;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    // End of variables declaration//GEN-END:variables
}
