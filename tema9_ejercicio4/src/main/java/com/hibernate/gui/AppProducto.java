package com.hibernate.gui;

import java.awt.EventQueue;
import java.util.List;

//cambios para entornos 
//cositas

import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import com.hibernate.dao.EmpresaDAO;
import com.hibernate.dao.ProductoDAO;
import com.hibernate.model.Empresa;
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

	private DefaultTableModel modelo;

	EmpresaDAO empresaDAO = new EmpresaDAO();
	Empresa m = null;
	private List<Empresa> empr;

	Producto productoSeleccionado = null;
	Empresa empresaSeleccionada = null;
	private DefaultTableModel modeloRelaciones;
	private JTable tablaRelaciones;

	private DefaultTableModel model;
	private JFrame frame;
	private JTable table;
	private JTextField textFieldId;
	private JTextField textFieldNombre;
	private JTextField textFieldUnidades;
	private JTextField textFieldPrecio;
	private JTable table_1;
	private JTextField textFieldIdEmpresa;
	private JTextField textFieldNombreEmpresa;
	private JTextField textFieldAño;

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

	private void mostrarTablaEmpresa() {
		empr = empresaDAO.selectAllEmpresas();
		modelo.setRowCount(0);
		for (int i = 0; i < empr.size(); i++) {
			modelo.addRow(new Object[] { empr.get(i).getId(), empr.get(i).getNombre(), empr.get(i).getAño() });
		}
	}

	private void mostrarRelaciones() {
		modeloRelaciones.setRowCount(0);
		List<Producto> todos = productoDAO.selectAllProductos();
		for (Producto p : todos) {
			for (Empresa e : p.getEmpresas()) {
				modeloRelaciones.addRow(new Object[] {
						p.getId(), p.getNombre(),
						e.getId(), e.getNombre()
				});
			}
		}
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 635, 820);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		// ── TABLA PRODUCTOS ──────────────────────────────────────────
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
				productoSeleccionado = prod.get(index);
			}
		});

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(32, 29, 238, 152);
		frame.getContentPane().add(scrollPane);

		// Campos producto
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

		// Botones CRUD producto
		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (textFieldNombre.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "nombre vacío");
				} else if (textFieldUnidades.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "unidades vacias");
				} else if (textFieldPrecio.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "precio vacío");
				} else if (!textFieldUnidades.getText().matches("\\d+")) {
					JOptionPane.showMessageDialog(frame, "las unidades tiene que ser un número ");
				} else {
					p = new Producto(textFieldNombre.getText(), Integer.parseInt(textFieldUnidades.getText()),
							Double.parseDouble(textFieldPrecio.getText()));
					productoDAO.insertProducto(p);
					mostrarTodo();
				}
			}
		});
		btnInsertar.setBounds(165, 209, 105, 27);
		frame.getContentPane().add(btnInsertar);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (textFieldNombre.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "nombre vacío");
				} else if (textFieldUnidades.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "unidades vacias");
				} else if (textFieldPrecio.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "precio vacío");
				} else if (!textFieldUnidades.getText().matches("\\d+")) {
					JOptionPane.showMessageDialog(frame, "las unidades tiene que ser un número ");
				} else {
					p = productoDAO.selectProductoById(Integer.parseInt(textFieldId.getText()));
					p.setNombre(textFieldNombre.getText());
					p.setUnidades(Integer.parseInt(textFieldUnidades.getText()));
					p.setPrecio(Double.parseDouble(textFieldPrecio.getText()));
					productoDAO.updateProducto(p);
					mostrarTodo();
				}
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

		// Filtro y compra
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] { "todos", "sin stock", "caros", "baratos" }));
		comboBox.setBounds(23, 454, 114, 26);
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
		btnFiltrar.setBounds(23, 491, 114, 27);
		frame.getContentPane().add(btnFiltrar);

		JSpinner spinner = new JSpinner();
		spinner.setModel(new SpinnerNumberModel(Integer.valueOf(0), null, null, Integer.valueOf(1)));
		spinner.setBounds(197, 456, 28, 22);
		frame.getContentPane().add(spinner);

		JButton btnComprar = new JButton("Comprar");
		btnComprar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				p = productoDAO.selectProductoById(Integer.parseInt(textFieldId.getText()));
				int unidadesDisponibles = p.getUnidades();
				int unidadesComprar = (int) spinner.getValue();
				int unidadesVendidas = unidadesComprar;
				if (unidadesDisponibles < unidadesComprar) {
					unidadesVendidas = 0;
				}
				double importeTotal = unidadesVendidas * p.getPrecio();
				p.setUnidades(unidadesDisponibles - unidadesVendidas);
				productoDAO.updateProducto(p);
				JOptionPane.showMessageDialog(frame, "El importe total ha sido de " + importeTotal);
				mostrarTodo();
			}
		});
		btnComprar.setBounds(165, 491, 105, 27);
		frame.getContentPane().add(btnComprar);

		// ── TABLA EMPRESAS ───────────────────────────────────────────
		textFieldIdEmpresa = new JTextField();
		textFieldIdEmpresa.setBounds(341, 244, 105, 20);
		frame.getContentPane().add(textFieldIdEmpresa);
		textFieldIdEmpresa.setColumns(10);

		textFieldNombreEmpresa = new JTextField();
		textFieldNombreEmpresa.setBounds(341, 304, 105, 20);
		frame.getContentPane().add(textFieldNombreEmpresa);
		textFieldNombreEmpresa.setColumns(10);

		textFieldAño = new JTextField();
		textFieldAño.setBounds(341, 359, 105, 20);
		frame.getContentPane().add(textFieldAño);
		textFieldAño.setColumns(10);

		modelo = new DefaultTableModel();
		modelo.addColumn("ID");
		modelo.addColumn("Nombre");
		modelo.addColumn("Año");

		mostrarTablaEmpresa();

		table_1 = new JTable(modelo);
		table_1.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
		table_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int index = table_1.getSelectedRow();
				empresaSeleccionada = empr.get(index);
				TableModel modelo = table_1.getModel();
				textFieldIdEmpresa.setText(modelo.getValueAt(index, 0).toString());
				textFieldNombreEmpresa.setText(modelo.getValueAt(index, 1).toString());
				textFieldAño.setText(modelo.getValueAt(index, 2).toString());
			}
		});

		JScrollPane scrollPane1 = new JScrollPane(table_1);
		scrollPane1.setBounds(324, 30, 224, 151);
		frame.getContentPane().add(scrollPane1);

		// Botones CRUD empresa
		JButton btnInsertarEmpresa = new JButton("Insertar");
		btnInsertarEmpresa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (textFieldNombreEmpresa.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "nombre vacío");
				} else if (textFieldAño.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "el campo del año esta vacío");
				} else if (!textFieldAño.getText().matches("\\d+")) {
					JOptionPane.showMessageDialog(frame, "el año tiene que ser un número ");
				} else {
					m = new Empresa(textFieldNombreEmpresa.getText(), Integer.parseInt(textFieldAño.getText()));
					empresaDAO.insertEmpresa(m);
					mostrarTablaEmpresa();
				}
			}
		});
		btnInsertarEmpresa.setBounds(475, 243, 89, 23);
		frame.getContentPane().add(btnInsertarEmpresa);

		JButton btnActualizarEmpresa = new JButton("Actualizar");
		btnActualizarEmpresa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (textFieldNombreEmpresa.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "nombre vacío");
				} else if (textFieldAño.getText().isEmpty()) {
					JOptionPane.showMessageDialog(frame, "el campo del año esta vacío");
				} else if (!textFieldAño.getText().matches("\\d+")) {
					JOptionPane.showMessageDialog(frame, "el año tiene que ser un número ");
				} else {
					m = empresaDAO.selectEmpresaById(Integer.parseInt(textFieldIdEmpresa.getText()));
					m.setNombre(textFieldNombreEmpresa.getText());
					m.setAño(Integer.parseInt(textFieldAño.getText()));
					empresaDAO.updateEmpresa(m);
					mostrarTablaEmpresa();
				}
			}
		});
		btnActualizarEmpresa.setBounds(475, 303, 105, 23);
		frame.getContentPane().add(btnActualizarEmpresa);

		JButton btnBorrarEmpresa = new JButton("Borrar");
		btnBorrarEmpresa.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				empresaDAO.deleteEmpresa(Integer.parseInt(textFieldIdEmpresa.getText()));
				mostrarTablaEmpresa();
			}
		});
		btnBorrarEmpresa.setBounds(475, 358, 89, 23);
		frame.getContentPane().add(btnBorrarEmpresa);

		JLabel lblNewLabel_3 = new JLabel("ID");
		lblNewLabel_3.setBounds(373, 227, 46, 14);
		frame.getContentPane().add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Nombre");
		lblNewLabel_4.setBounds(373, 289, 60, 14);
		frame.getContentPane().add(lblNewLabel_4);

		JLabel lblNewLabel_5 = new JLabel("Año");
		lblNewLabel_5.setBounds(373, 336, 46, 14);
		frame.getContentPane().add(lblNewLabel_5);

		

		modeloRelaciones = new DefaultTableModel();
		modeloRelaciones.addColumn("ID Producto");
		modeloRelaciones.addColumn("Producto");
		modeloRelaciones.addColumn("ID Empresa");
		modeloRelaciones.addColumn("Empresa");

		tablaRelaciones = new JTable(modeloRelaciones);
		tablaRelaciones.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

		JScrollPane scrollRelaciones = new JScrollPane(tablaRelaciones);
		scrollRelaciones.setBounds(32, 555, 560, 150);
		frame.getContentPane().add(scrollRelaciones);

		JButton btnAñadir = new JButton("Añadir relación");
		btnAñadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (productoSeleccionado == null || empresaSeleccionada == null) {
					JOptionPane.showMessageDialog(frame, "Selecciona un producto y una empresa");
					return;
				}
				productoDAO.addEmpresa(productoSeleccionado.getId(), empresaSeleccionada.getId());
				mostrarRelaciones();
			}
		});
		btnAñadir.setBounds(32, 715, 150, 27);
		frame.getContentPane().add(btnAñadir);

		JButton btnEliminarRelacion = new JButton("Eliminar relación");
		btnEliminarRelacion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int fila = tablaRelaciones.getSelectedRow();
				if (fila == -1) {
					JOptionPane.showMessageDialog(frame, "Selecciona una relación de la tabla");
					return;
				}
				int prodId = (int) modeloRelaciones.getValueAt(fila, 0);
				int empId = (int) modeloRelaciones.getValueAt(fila, 2);
				productoDAO.removeEmpresa(prodId, empId);
				mostrarRelaciones();
			}
		});
		btnEliminarRelacion.setBounds(200, 715, 150, 27);
		frame.getContentPane().add(btnEliminarRelacion);

		mostrarRelaciones();
	}
}
