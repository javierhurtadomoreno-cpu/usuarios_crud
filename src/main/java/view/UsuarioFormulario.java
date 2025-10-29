/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import model.Usuario;
import service.UsuarioService;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Interfaz gráfica de usuario para la gestión del CRUD de usuarios.
 * Proporciona una ventana con formularios para crear, editar, consultar y eliminar usuarios.
 * Incluye gestión completa de contraseñas con campos seguros.
 * 
 * @author Javier
 */
public class UsuarioFormulario extends JFrame {
    
    /**
     * Servicio para realizar operaciones de negocio con usuarios
     */
    private final UsuarioService usuarioService;
    
    /**
     * Modelo de tabla para mostrar la lista de usuarios
     */
    private DefaultTableModel tableModel;
    
    /**
     * Constructor que inicializa la interfaz gráfica.
     * Crea el servicio de usuarios, configura la tabla y carga los usuarios existentes.
     */
    public UsuarioFormulario() {
        usuarioService = new UsuarioService();
        initComponents();
        configurarTabla();
        cargarUsuarios();
    }
    
    /**
     * Nombres de las columnas de la tabla de usuarios
     */
    private static final String[] COLUMN_NAMES = {"ID", "Nombre", "Correo", "Contraseña"};
    
    /**
     * Configura el modelo de tabla con las columnas necesarias.
     * La tabla se establece como no editable directamente.
     */
    private void configurarTabla() {
        tableModel = new DefaultTableModel(
            new Object[][]{},
            COLUMN_NAMES
        ) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaUsuarios.setModel(tableModel);
    }
    
    /**
     * Valor por defecto para ocultar contraseñas en la tabla
     */
    private static final String PASSWORD_MASK = "****";
    
    /**
     * Carga todos los usuarios desde la base de datos y los muestra en la tabla.
     * Las contraseñas se muestran como asteriscos por seguridad.
     */
    private void cargarUsuarios() {
        List<Usuario> usuarios = usuarioService.obtenerUsuarios();
        tableModel.setRowCount(0);
        for (Usuario usuario : usuarios) {
            tableModel.addRow(new Object[]{
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getCorreo(),
                PASSWORD_MASK
            });
        }
    }
    
    /**
     * Limpia todos los campos del formulario.
     * Se utiliza al cancelar o después de guardar un usuario.
     */
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtCorreo.setText("");
        txtContrasena.setText("");
    }
    
    /**
     * Habilita o deshabilita los campos del formulario según el parámetro.
     * Controla el estado de edición de los campos de texto y botones relacionados.
     * 
     * @param habilitar true para habilitar la edición, false para deshabilitarla
     */
    private void habilitarEdicion(boolean habilitar) {
        txtNombre.setEnabled(habilitar);
        txtCorreo.setEnabled(habilitar);
        txtContrasena.setEnabled(habilitar);
        btnGuardar.setEnabled(habilitar);
        btnCancelar.setEnabled(habilitar);
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaUsuarios = new javax.swing.JTable();
        txtId = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtId.setEnabled(false);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CRUD de Usuarios - Gestión de Contraseñas");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Gestión de Usuarios");

        jLabel2.setText("ID:");

        jLabel3.setText("Correo:");

        jLabel4.setText("Contraseña:");

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        btnNuevo.setText("Nuevo Usuario");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        tablaUsuarios.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tablaUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaUsuariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaUsuarios);

        jLabel5.setText("Nombre:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 680, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnGuardar)
                                    .addComponent(btnCancelar))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnNuevo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                .addContainerGap())
        );

        habilitarEdicion(false);
        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    /**
     * Maneja el evento de guardar usuario.
     * Valida que todos los campos estén completos y realiza la inserción o actualización
     * según si el campo ID está vacío (nuevo usuario) o tiene un valor (actualización).
     * 
     * @param evt Evento de acción del botón Guardar
     */
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        String nombre = txtNombre.getText().trim();
        String correo = txtCorreo.getText().trim();
        String contrasena = new String(txtContrasena.getPassword()).trim();
        
        // Validar que todos los campos estén completos
        if (nombre.isEmpty() || correo.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Por favor complete todos los campos", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String idStr = txtId.getText().trim();
        
        if (idStr.isEmpty()) {
            // Crear nuevo usuario
            Usuario nuevoUsuario = new Usuario(0, nombre, correo, contrasena);
            usuarioService.agregarUsuario(nuevoUsuario);
            JOptionPane.showMessageDialog(this, 
                "Usuario creado exitosamente", 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            // Actualizar usuario existente
            try {
                int idUsuario = Integer.parseInt(idStr);
                boolean exito = usuarioService.modificarUsuario(idUsuario, nombre, correo, contrasena);
                if (exito) {
                    JOptionPane.showMessageDialog(this, 
                        "Usuario actualizado exitosamente", 
                        "Éxito", 
                        JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Error al actualizar el usuario", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, 
                    "ID de usuario inválido", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
        
        limpiarCampos();
        habilitarEdicion(false);
        cargarUsuarios();
    }                                          

    /**
     * Maneja el evento de cancelar la edición.
     * Limpia los campos y deshabilita la edición.
     * 
     * @param evt Evento de acción del botón Cancelar
     */
    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        limpiarCampos();
        habilitarEdicion(false);
    }                                           

    /**
     * Maneja el evento de crear un nuevo usuario.
     * Limpia los campos, habilita la edición y coloca el foco en el campo nombre.
     * 
     * @param evt Evento de acción del botón Nuevo Usuario
     */
    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {                                         
        limpiarCampos();
        habilitarEdicion(true);
        txtNombre.requestFocus();
    }                                        

    /**
     * Maneja el evento de editar un usuario existente.
     * Carga los datos del usuario seleccionado en la tabla en los campos del formulario
     * para su edición. Requiere que se haya seleccionado un usuario de la tabla.
     * 
     * @param evt Evento de acción del botón Editar
     */
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                          
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor seleccione un usuario de la tabla", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Obtener ID del usuario seleccionado de la tabla
        int idUsuario = (Integer) tableModel.getValueAt(filaSeleccionada, 0);
        
        // Buscar el usuario completo en la base de datos para obtener todos los datos incluyendo la contraseña
        List<Usuario> usuarios = usuarioService.obtenerUsuarios();
        Usuario usuarioSeleccionado = null;
        for (Usuario usuario : usuarios) {
            if (usuario.getIdUsuario() == idUsuario) {
                usuarioSeleccionado = usuario;
                break;
            }
        }
        
        // Cargar los datos del usuario en los campos del formulario
        if (usuarioSeleccionado != null) {
            txtId.setText(String.valueOf(usuarioSeleccionado.getIdUsuario()));
            txtNombre.setText(usuarioSeleccionado.getNombre());
            txtCorreo.setText(usuarioSeleccionado.getCorreo());
            txtContrasena.setText(usuarioSeleccionado.getContrasena());
            habilitarEdicion(true);
        }
    }                                         

    /**
     * Maneja el evento de eliminar un usuario.
     * Muestra un diálogo de confirmación antes de eliminar al usuario seleccionado.
     * Requiere que se haya seleccionado un usuario de la tabla.
     * 
     * @param evt Evento de acción del botón Eliminar
     */
    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        int filaSeleccionada = tablaUsuarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, 
                "Por favor seleccione un usuario de la tabla", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int idUsuario = (Integer) tableModel.getValueAt(filaSeleccionada, 0);
        String nombre = (String) tableModel.getValueAt(filaSeleccionada, 1);
        
        // Solicitar confirmación antes de eliminar
        int respuesta = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar al usuario: " + nombre + "?", 
            "Confirmar eliminación", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.QUESTION_MESSAGE);
        
        if (respuesta == JOptionPane.YES_OPTION) {
            boolean exito = usuarioService.borrarUsuario(idUsuario);
            if (exito) {
                JOptionPane.showMessageDialog(this, 
                    "Usuario eliminado exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                cargarUsuarios();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Error al eliminar el usuario", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }                                           

    /**
     * Maneja el evento de doble clic en la tabla de usuarios.
     * Permite editar un usuario haciendo doble clic sobre la fila correspondiente.
     * 
     * @param evt Evento de mouse al hacer clic en la tabla
     */
    private void tablaUsuariosMouseClicked(java.awt.event.MouseEvent evt) {                                           
        if (evt.getClickCount() == 2) {
            btnEditarActionPerformed(null);
        }
    }                                          

    /**
     * Método principal para ejecutar la aplicación de forma independiente.
     * Configura el aspecto visual Nimbus y muestra la ventana principal.
     * 
     * @param args Argumentos de la línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        try {
            // Configurar el aspecto visual Nimbus si está disponible
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException 
                | javax.swing.UnsupportedLookAndFeelException ex) {
            Logger.getLogger(UsuarioFormulario.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        // Crear y mostrar la ventana principal
        SwingUtilities.invokeLater(() -> {
            new UsuarioFormulario().setVisible(true);
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaUsuarios;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration                   
}

