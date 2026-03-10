package br.com.myplanner.model.tarefa;

import java.time.LocalDate;
import java.time.LocalDateTime;

import br.com.myplanner.model.usuario.Usuario;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

@Entity
@Table(name = "TAREFAS")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Tarefas {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String titulo;
	@Column(nullable = false)
	private String descricao;
	@Enumerated(EnumType.STRING)
	private Prioridade prioridade; // Baixa, Média, Alta
	@Enumerated(EnumType.STRING)
	private StatusTarefa status = StatusTarefa.PENDENTE;
	@Column(name="data_vencimento")
	private LocalDate prazo; // Para aparecer na "Agenda" da imagem
	
	@Column(name="data_criacao")
	private LocalDateTime dataCriacao = LocalDateTime.now();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_usuario",nullable=false)
	Usuario usuario;
}
