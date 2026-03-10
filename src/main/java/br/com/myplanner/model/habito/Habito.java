package br.com.myplanner.model.habito;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import br.com.myplanner.model.genericos.Frequencia;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="HABITO")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Habito {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	
	private String descricao;
	
	@Column(name = "frequencia_tipo")
	private Frequencia frequenciaTipo;
	
	private int meta_valor;
	
	@Column( name= "data_criacao")
	private LocalDate dataCriacao;
	
	private boolean ativo;
	
	@OneToMany(mappedBy="habito")
	List<RegistroHabito> lista = new ArrayList<RegistroHabito>();
	
	
}
