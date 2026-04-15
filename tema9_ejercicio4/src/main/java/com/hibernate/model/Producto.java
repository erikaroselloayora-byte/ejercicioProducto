package com.hibernate.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import jakarta.persistence.JoinColumn;


@Entity
@Table(name = "Producto")

@Getter @Setter @ToString @NoArgsConstructor
public class Producto {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	int id;
	
	@Column(name = "nombre")
	String nombre;
	
	@Column(name = "unidades")
	int unidades;
	
	@Column(name = "precio")
	double precio;
	

	
	public Producto(String nombre, int unidades, double precio) {
		this.nombre = nombre;
		this.unidades = unidades;
		this.precio = precio;
	}
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
	    name = "producto_empresa",
	    joinColumns = @JoinColumn(name = "producto_id"),
	    inverseJoinColumns = @JoinColumn(name = "empresa_id")
	)
	private List<Empresa> empresas = new ArrayList<>();

	
	

}


