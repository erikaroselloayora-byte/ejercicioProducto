package com.hibernate.gui;

import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import com.hibernate.dao.ProductoDAO;
import com.hibernate.model.Producto;

import javax.swing.JScrollPane;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class AppProducto {

	ProductoDAO productoDAO = new ProductoDAO();
	Producto p = null;
	private List<Producto> prod;

	private DefaultTableModel model;

	private JFrame frame;
	private JTable table;
	private JScrollPane scrollPane;
	private JTextField textFieldId;
	private JTextField textFieldNombre;
	private JTextField textFieldUnidades;
	private JTextField textFieldPrecio;
	private JTextField textFieldComprar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppProducto window = new AppProducto();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public AppProducto() {
		initialize();
	}

	private void mostrarTodo() {

		prod = productoDAO.selectAllProductos();
		model.setRowCount(0);
		for (int i = 0; i < prod.size(); i++) {

			model.addRow(new Object[] { prod.get(i).getId(), prod.get(i).getNombre(), prod.get(i).getUnidades(),
					prod.get(i).getPrecio() });

		}
	}
	
	private void mostrarTablaFiltrada() {
		model.setRowCount(0);
		for (int i = 0; i < prod.size(); i++) {

			model.addRow(new Object[] { prod.get(i).getId(), prod.get(i).getNombre(), prod.get(i).getUnidades(),
					prod.get(i).getPrecio() });

		}
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 541, 478);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		model = new DefaultTableModel();
		model.addColumn("ID");
		model.addColumn("Nombre");
		model.addColumn("Unidades");
		model.addColumn("Precio");

		mostrarTodo();

		table = new JTable(model);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = table.getSelectedRow();
				TableModel model = table.getModel();
				textFieldId.setText(model.getValueAt(index, 0).toString());
				textFieldNombre.setText(model.getValueAt(index, 1).toString());
				textFieldUnidades.setText(model.getValueAt(index, 2).toString());
				textFieldPrecio.setText(model.getValueAt(index, 3).toString());
			}
		});

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(32, 29, 238, 152);

		frame.getContentPane().add(scrollPane);

		textFieldId = new JTextField();
		textFieldId.setEditable(false);
		textFieldId.setBounds(23, 212, 114, 21);
		frame.getContentPane().add(textFieldId);
		textFieldId.setColumns(10);

		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(23, 265, 114, 21);
		frame.getContentPane().add(textFieldNombre);
		textFieldNombre.setColumns(10);

		textFieldUnidades = new JTextField();
		textFieldUnidades.setBounds(23, 323, 114, 21);
		frame.getContentPane().add(textFieldUnidades);
		textFieldUnidades.setColumns(10);

		textFieldPrecio = new JTextField();
		textFieldPrecio.setBounds(23, 379, 114, 21);
		frame.getContentPane().add(textFieldPrecio);
		textFieldPrecio.setColumns(10);

		JLabel lblNewLabel = new JLabel("ID");
		lblNewLabel.setBounds(50, 193, 60, 17);
		frame.getContentPane().add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("Nombre");
		lblNewLabel_1.setBounds(50, 246, 60, 17);
		frame.getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Unidades");
		lblNewLabel_2.setBounds(50, 306, 60, 17);
		frame.getContentPane().add(lblNewLabel_2);

		JLabel lblPrecio = new JLabel("Precio");
		lblPrecio.setBounds(50, 361, 60, 17);
		frame.getContentPane().add(lblPrecio);

		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				p = new Producto(textFieldNombre.getText(), Integer.parseInt(textFieldUnidades.getText()),
						Double.parseDouble(textFieldPrecio.getText()));

				productoDAO.insertProducto(p);

				mostrarTodo();

			}
		});
		btnInsertar.setBounds(165, 209, 105, 27);
		frame.getContentPane().add(btnInsertar);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				p = productoDAO.selectProductoById(Integer.parseInt(textFieldId.getText()));

				p.setNombre(textFieldNombre.getText());
				p.setUnidades(Integer.parseInt(textFieldUnidades.getText()));
				p.setPrecio(Double.parseDouble(textFieldPrecio.getText()));

				productoDAO.updateProducto(p);
				mostrarTodo();

			}
		});
		btnActualizar.setBounds(165, 296, 105, 27);
		frame.getContentPane().add(btnActualizar);

		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				productoDAO.deleteProducto(Integer.parseInt(textFieldId.getText()));
				mostrarTodo();
			}
		});
		btnBorrar.setBounds(165, 376, 105, 27);
		frame.getContentPane().add(btnBorrar);

		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "todos", "sin stock", "caros", "baratos" }));
		comboBox.setBounds(333, 29, 114, 26);
		frame.getContentPane().add(comboBox);

		
		JButton btnFiltrar = new JButton("Filtrar");
		btnFiltrar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

				int opcion = comboBox.getSelectedIndex();

				switch (opcion) {

				case 1:

					prod = productoDAO.selectSinStock();

					break;
				case 2:

					prod = productoDAO.selectCaros();

					break;
				case 3:

					prod = productoDAO.selectBaratos();

					break;

				case 0:
					mostrarTodo();
				}
				mostrarTablaFiltrada();
			}
		});
		btnFiltrar.setBounds(333, 83, 114, 27);
		frame.getContentPane().add(btnFiltrar);
		
		textFieldComprar = new JTextField();
		textFieldComprar.setBounds(333, 162, 114, 21);
		frame.getContentPane().add(textFieldComprar);
		textFieldComprar.setColumns(10);
		
		JSpinner spinner = new JSpinner();
		spinner.setModel(new SpinnerNumberModel(Integer.valueOf(0), null, null, Integer.valueOf(1)));
		spinner.setBounds(459, 162, 28, 22);
		frame.getContentPane().add(spinner);
		
		JButton btnComprar = new JButton("Comprar");
		btnComprar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
		p =productoDAO.selectProductoById(Integer.parseInt(textFieldId.getText()));
				
		int unidadesDisponibles = p.getUnidades();
			
	 //   int unidadesComprar = Integer.parseInt(textFieldComprar.getText());
		
		int unidadesComprar =(int) spinner.getValue();
		
		int unidadesVendidas=unidadesComprar;
		
		if (unidadesDisponibles<unidadesComprar) {
			
			unidadesVendidas=0;
						
		}
		
		double importeTotal=unidadesVendidas*p.getPrecio();
		
		
		p.setUnidades(unidadesDisponibles-unidadesVendidas);
		
		
		productoDAO.updateProducto(p);
	    
	    
		JOptionPane.showMessageDialog(frame, "El importe total ha sido de "+importeTotal);
		
		mostrarTodo();
			}
		});
		btnComprar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnComprar.setBounds(333, 209, 105, 27);
		frame.getContentPane().add(btnComprar);
		
		
		

	}
}
