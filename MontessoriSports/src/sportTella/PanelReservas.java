package sportTella;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class PanelReservas extends JPanel {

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

	public PanelReservas() {
		// RESERVAS
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

		// EL TITULO
		JLabel lblTituloReservas = new JLabel("ACTIVIDADES Y RESERVAS", SwingConstants.CENTER);
		lblTituloReservas.setFont(new Font("Arial", Font.BOLD, 20));
		add(lblTituloReservas, BorderLayout.NORTH);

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
		add(centroReservas, BorderLayout.CENTER);

		// Boton de reservar
		btnReservar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// si no hay socios no deja reservar
				if (cmbSocios.getSelectedItem() == null) {
					JOptionPane.showMessageDialog(PanelReservas.this, "Primero tienes que dar de alta algún socio.",
							"Reserva", JOptionPane.ERROR_MESSAGE);
				} else {
					String socio = (String) cmbSocios.getSelectedItem();
					String actividad = (String) cmbActividades.getSelectedItem();
					String dia = (String) cmbDias.getSelectedItem();
					int plazas = (Integer) spnPlazas.getValue();

					dtmReservas.addRow(new Object[] { socio, actividad, dia, plazas });
					JOptionPane.showMessageDialog(PanelReservas.this, "Reserva realizada.", "Reserva",
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
	}

	// Socios llama a estos dos para actualizarse 
	public void anadirSocio(String nombreCompleto) {
		cmbSocios.addItem(nombreCompleto);
	}

	public void quitarSocio(String nombreCompleto) {
		cmbSocios.removeItem(nombreCompleto);
	}
}
