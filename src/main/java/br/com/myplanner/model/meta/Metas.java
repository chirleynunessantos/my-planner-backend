package br.com.myplanner.model.meta;

import java.time.LocalDate;
import java.util.List;

import br.com.myplanner.model.genericos.Frequencia;
import br.com.myplanner.model.tarefa.Tarefas;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.model.usuario.UsuarioRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="MP_METAS")
public class Metas {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String titulo ;
	
	private String descricao;
	
	private String categoria;
	
	@Column(name="data_inicio")
	private LocalDate dataInicio;
	
	@Column(name="data_prazo")
	private LocalDate dataPrazo;	
	
	private Frequencia frequencia;
	
	@ManyToOne(fetch= FetchType.LAZY)
	@JoinColumn(name="id_usuario", nullable= false)
	Usuario usuario;
}
