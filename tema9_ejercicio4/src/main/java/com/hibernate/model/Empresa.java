package com.hibernate.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "Empresa")
@Getter @Setter @ToString @NoArgsConstructor
public class Empresa {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	int id;

	@Column(name = "nombre")
	String nombre;
	
	@Column(name = "año")
	int año;
	
	
	public Empresa( String nombre, int año) {
		
		this.nombre = nombre;
		this.año = año;
	}

	@ManyToMany(mappedBy = "empresas", fetch = FetchType.EAGER)
	private List<Producto> productos = new ArrayList<>();


	
}
