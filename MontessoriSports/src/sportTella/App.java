package sportTella;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class App extends JFrame {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new App().setVisible(true);
			}
		});
	}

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

		// Primero reservas porque socios la necesita
		PanelReservas panelReservas = new PanelReservas();
		PanelSocios panelSocios = new PanelSocios(panelReservas);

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
}
