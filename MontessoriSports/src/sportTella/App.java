package sportTella;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

public class App extends JFrame {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new App().setVisible(true);
			}
		});
	}

	private JTextField txtNombre;
	private JTextField txtApellidos;
	private JTextField txtTelefono;
	private JTextField txtEdad;
	private JComboBox<String> cmbCuota;
	private JTable tablaSocios;
	private DefaultTableModel modeloSocios;
	private String[] cuotas = { "Básica", "Completa", "Estudiante" };
	//las actividades para las reservas y mas
	private String[] actividades = { "Yoga", "Spinning", "Pilates", "CrossFit", "Zumba" };
	private int[] aforos = { 15, 20, 12, 10, 25 };
	private JTable tablaActividades;
	private DefaultTableModel modeloActividades;
	
	//los dias y lo del formulario de reservas
	private String[] dias = { "Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo" };
	private JComboBox<String> cmbSocios;
	private JComboBox<String> cmbActividades;
	private JComboBox<String> cmbDias;
	private JSpinner spnPlazas;
	private JTable tablaReservas;
	private DefaultTableModel dtmReservas;
	
	public App() {
		setTitle("Sport Tella");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(900, 600);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		// El menu
		JMenuBar barraMenu = new JMenuBar();

		JMenu menuArchivo = new JMenu("Archivo");
		JMenuItem itemSalir = new JMenuItem("Salir");
		menuArchivo.add(itemSalir);

		JMenu menuAyuda = new JMenu("Ayuda");
		JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
		menuAyuda.add(itemAcercaDe);

		barraMenu.add(menuArchivo);
		barraMenu.add(menuAyuda);
		add(barraMenu, BorderLayout.NORTH);

		itemSalir.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		itemAcercaDe.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(App.this, "Sport Tella\nGestión del gimnasio\nErika Tella",
						"Acerca de", JOptionPane.INFORMATION_MESSAGE);
			}
		});


		JPanel panelSocios = new JPanel(new BorderLayout(10, 10));
		panelSocios.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));


		JLabel lblTitulo = new JLabel("GESTIÓN DE SOCIOS", SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
		panelSocios.add(lblTitulo, BorderLayout.NORTH);


		JPanel panelIzquierda = new JPanel(new BorderLayout(10, 10));

		JPanel formulario = new JPanel(new GridLayout(5, 2, 5, 5));
		txtNombre = new JTextField();
		txtApellidos = new JTextField();
		txtTelefono = new JTextField();
		txtEdad = new JTextField();
		cmbCuota = new JComboBox<String>(cuotas);

		formulario.add(new JLabel("Nombre:"));
		formulario.add(txtNombre);
		formulario.add(new JLabel("Apellidos:"));
		formulario.add(txtApellidos);
		formulario.add(new JLabel("Teléfono:"));
		formulario.add(txtTelefono);
		formulario.add(new JLabel("Edad:"));
		formulario.add(txtEdad);
		formulario.add(new JLabel("Tipo de cuota:"));
		formulario.add(cmbCuota);
		panelIzquierda.add(formulario, BorderLayout.NORTH);

		JPanel botones = new JPanel(new GridLayout(4, 1, 5, 5));
		JButton btnAlta = new JButton("Dar de alta");
		JButton btnModificar = new JButton("Modificar");
		JButton btnEliminar = new JButton("Eliminar");
		JButton btnLimpiar = new JButton("Limpiar");
		botones.add(btnAlta);
		botones.add(btnModificar);
		botones.add(btnEliminar);
		botones.add(btnLimpiar);
		panelIzquierda.add(botones, BorderLayout.CENTER);


		JPanel zonaIzquierda = new JPanel(new BorderLayout());
		zonaIzquierda.add(panelIzquierda, BorderLayout.NORTH);
		panelSocios.add(zonaIzquierda, BorderLayout.WEST);


		String[] columnas = { "Nombre", "Apellidos", "Teléfono", "Edad", "Cuota" };


		modeloSocios = new DefaultTableModel(columnas, 0);

		tablaSocios = new JTable(modeloSocios);
		tablaSocios.setRowHeight(25);
		JScrollPane scrollTabla = new JScrollPane(tablaSocios);
		panelSocios.add(scrollTabla, BorderLayout.CENTER);



		tablaSocios.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				int fila = tablaSocios.getSelectedRow();
				if (fila != -1) {
					txtNombre.setText((String) modeloSocios.getValueAt(fila, 0));
					txtApellidos.setText((String) modeloSocios.getValueAt(fila, 1));
					txtTelefono.setText((String) modeloSocios.getValueAt(fila, 2));
					txtEdad.setText("" + modeloSocios.getValueAt(fila, 3));
					cmbCuota.setSelectedItem(modeloSocios.getValueAt(fila, 4));
				}
			}
		});

		btnAlta.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (datosCorrectos()) {
					String nombre = txtNombre.getText().trim();
					String apellidos = txtApellidos.getText().trim();
					String telefono = txtTelefono.getText().trim();

					// -1 porque al dar de alta no hay que saltarse ninguna fila
					if (!existeSocio(nombre, apellidos, telefono, -1)) {
						modeloSocios.addRow(new Object[] { nombre, apellidos, telefono,
								Integer.parseInt(txtEdad.getText().trim()), cmbCuota.getSelectedItem() });
						JOptionPane.showMessageDialog(App.this, "Socio dado de alta.", "Alta",
								JOptionPane.INFORMATION_MESSAGE);
						limpiarFormulario();
					}
					
					// lo añado tambien al desplegable de reservas que sino no sale en el desplegable claro.....
					cmbSocios.addItem(nombre + " " + apellidos);
				}
			}
		});

		btnModificar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaSocios.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(App.this, "Selecciona un socio de la tabla.", "Modificar",
							JOptionPane.ERROR_MESSAGE);
				} else if (datosCorrectos()) {
					String nombre = txtNombre.getText().trim();
					String apellidos = txtApellidos.getText().trim();
					String telefono = txtTelefono.getText().trim();
					// quito el nombre viejo del desplegable y pongo el nuevo
					cmbSocios.removeItem(modeloSocios.getValueAt(fila, 0) + " " + modeloSocios.getValueAt(fila, 1));
					cmbSocios.addItem(nombre + " " + apellidos);

					if (!existeSocio(nombre, apellidos, telefono, fila)) {
						modeloSocios.setValueAt(nombre, fila, 0);
						modeloSocios.setValueAt(apellidos, fila, 1);
						modeloSocios.setValueAt(telefono, fila, 2);
						modeloSocios.setValueAt(Integer.parseInt(txtEdad.getText().trim()), fila, 3);
						modeloSocios.setValueAt(cmbCuota.getSelectedItem(), fila, 4);
						JOptionPane.showMessageDialog(App.this, "Socio modificado.", "Modificar",
								JOptionPane.INFORMATION_MESSAGE);
						limpiarFormulario();
					}
				}
			}
		});

		btnEliminar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int fila = tablaSocios.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(App.this, "Selecciona un socio de la tabla.", "Eliminar",
							JOptionPane.ERROR_MESSAGE);
				} else {
					int respuesta = JOptionPane.showConfirmDialog(App.this, "¿Seguro que quieres eliminar este socio?",
							"Eliminar", JOptionPane.YES_NO_OPTION);
					if (respuesta == JOptionPane.YES_OPTION) {
						// lo quito tambien del desplegable de reservas
						cmbSocios.removeItem(modeloSocios.getValueAt(fila, 0) + " " + modeloSocios.getValueAt(fila, 1));
						modeloSocios.removeRow(fila);
						limpiarFormulario();
					}
				}
			}
		});

		btnLimpiar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limpiarFormulario();
			}
		});


		// RESERVAS
		JPanel panelReservas = new JPanel(new BorderLayout(10, 10));
		panelReservas.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		// EL TITULO
		JLabel lblTituloReservas = new JLabel("ACTIVIDADES Y RESERVAS", SwingConstants.CENTER);
		lblTituloReservas.setFont(new Font("Arial", Font.BOLD, 20));
		panelReservas.add(lblTituloReservas, BorderLayout.NORTH);

		// las actividades
		JPanel panelCatalogo = new JPanel(new BorderLayout(5, 5));
		panelCatalogo.add(new JLabel("Catálogo de actividades"), BorderLayout.NORTH);

		String[] columnasActividades = { "Actividad", "Aforo máximo" };
		modeloActividades = new DefaultTableModel(columnasActividades, 0);

		// Relleno la tabla
		for (int i = 0; i < actividades.length; i++) {
			modeloActividades.addRow(new Object[] { actividades[i], aforos[i] });
		}

		tablaActividades = new JTable(modeloActividades);
		tablaActividades.setRowHeight(25);
		JScrollPane scrollActividades = new JScrollPane(tablaActividades);
		panelCatalogo.add(scrollActividades, BorderLayout.CENTER);

		JPanel centroReservas = new JPanel(new GridLayout(1, 2, 10, 10));
		centroReservas.add(panelCatalogo);
		// el formulario de reservas
		JPanel panelFormReservas = new JPanel(new BorderLayout(10, 10));

		JPanel formReserva = new JPanel(new GridLayout(5, 2, 5, 5));

		JLabel lblSocio = new JLabel("Socio:");
		cmbSocios = new JComboBox<String>();
		formReserva.add(lblSocio);
		formReserva.add(cmbSocios);

		JLabel lblActividad = new JLabel("Actividad:");
		cmbActividades = new JComboBox<String>(actividades);
		formReserva.add(lblActividad);
		formReserva.add(cmbActividades);

		JLabel lblDia = new JLabel("Día:");
		cmbDias = new JComboBox<String>(dias);
		formReserva.add(lblDia);
		formReserva.add(cmbDias);

		JLabel lblPlazas = new JLabel("Plazas:");
		SpinnerNumberModel modeloPlazas = new SpinnerNumberModel(1, 1, 10, 1);
		
		spnPlazas = new JSpinner(modeloPlazas);
		formReserva.add(lblPlazas);
		formReserva.add(spnPlazas);

		JLabel lblBlanco = new JLabel("");
		JButton btnReservar = new JButton("Reservar");
		formReserva.add(lblBlanco);
		formReserva.add(btnReservar);

		panelFormReservas.add(formReserva, BorderLayout.NORTH);

		// La tabla de reservas
		String[] columnasReservas = { "Socio", "Actividad", "Día", "Plazas" };
		dtmReservas = new DefaultTableModel(columnasReservas, 0);
		tablaReservas = new JTable(dtmReservas);
		tablaReservas.setRowHeight(25);
		JScrollPane scrollReservas = new JScrollPane(tablaReservas);
		panelFormReservas.add(scrollReservas, BorderLayout.CENTER);

		centroReservas.add(panelFormReservas);
		panelReservas.add(centroReservas, BorderLayout.CENTER);
		
		// Boton de reservar
		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// si no hay socios no deja reservar
				if (cmbSocios.getSelectedItem() == null) {
					JOptionPane.showMessageDialog(App.this, "Primero tienes que dar de alta algún socio.", "Reserva",
							JOptionPane.ERROR_MESSAGE);
				} else {
					int plazas = (Integer) spnPlazas.getValue();
					dtmReservas.addRow(new Object[] { cmbSocios.getSelectedItem(), cmbActividades.getSelectedItem(),
							cmbDias.getSelectedItem(), plazas });
					JOptionPane.showMessageDialog(App.this, "Reserva realizada.", "Reserva",
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});

		JPanel panelGraficas = new JPanel(new BorderLayout());
		panelGraficas.add(new JLabel("Gráficas", SwingConstants.CENTER), BorderLayout.CENTER);

		JPanel panelOcupacion = new JPanel(new BorderLayout());
		panelOcupacion.add(new JLabel("Ocupación", SwingConstants.CENTER), BorderLayout.CENTER);

		JTabbedPane pestanas = new JTabbedPane();
		pestanas.addTab("Socios", panelSocios);
		pestanas.addTab("Reservas", panelReservas);
		pestanas.addTab("Gráficas", panelGraficas);
		pestanas.addTab("Ocupación", panelOcupacion);
		add(pestanas, BorderLayout.CENTER);
	}

	// Comprueba que no haya campos vacíos y que la edad sea un número válido
	private boolean datosCorrectos() {
		if (txtNombre.getText().trim().isEmpty() || txtApellidos.getText().trim().isEmpty()
				|| txtTelefono.getText().trim().isEmpty() || txtEdad.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Rellena todos los campos.", "Datos incompletos",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		try {
			int edad = Integer.parseInt(txtEdad.getText().trim());
			if (edad <= 0) {
				JOptionPane.showMessageDialog(this, "La edad tiene que ser mayor que 0.", "Edad incorrecta",
						JOptionPane.ERROR_MESSAGE);
				return false;
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "La edad tiene que ser un número entero.", "Edad incorrecta",
					JOptionPane.ERROR_MESSAGE);
			return false;
		}
		return true;
	}

	// filaIgnorar sirve para que al modificar no se compare el socio consigo mismo.
	private boolean existeSocio(String nombre, String apellidos, String telefono, int filaIgnorar) {
		for (int i = 0; i < modeloSocios.getRowCount(); i++) {
			if (i != filaIgnorar) {
				String nombreFila = (String) modeloSocios.getValueAt(i, 0);
				String apellidosFila = (String) modeloSocios.getValueAt(i, 1);
				String telefonoFila = (String) modeloSocios.getValueAt(i, 2);

				if (telefonoFila.equals(telefono)) {
					JOptionPane.showMessageDialog(this, "Ya existe un socio con ese teléfono.", "Socio duplicado",
							JOptionPane.ERROR_MESSAGE);
					return true;
				}
				if (nombreFila.equalsIgnoreCase(nombre) && apellidosFila.equalsIgnoreCase(apellidos)) {
					JOptionPane.showMessageDialog(this, "Ya existe un socio con ese nombre y apellidos.",
							"Socio duplicado", JOptionPane.ERROR_MESSAGE);
					return true;
				}
			}
		}
		return false;
	}

	private void limpiarFormulario() {
		txtNombre.setText("");
		txtApellidos.setText("");
		txtTelefono.setText("");
		txtEdad.setText("");
		cmbCuota.setSelectedIndex(0);
		tablaSocios.clearSelection();
	}
}
