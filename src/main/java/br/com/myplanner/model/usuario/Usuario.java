package br.com.myplanner.model.usuario;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import br.com.myplanner.model.meta.Metas;
import br.com.myplanner.model.tarefa.Tarefas;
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

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="MP_USUARIO")
public class Usuario implements UserDetails {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="nome_completo")
	private String nomecompleto;
	private String email;
	private String telefone;
	private String senha;
	UsuarioRole role;
	@OneToMany(mappedBy = "usuario")
	List<Tarefas> tarefas = new ArrayList<Tarefas>();
	
	@OneToMany(mappedBy = "usuario")
	List<Metas> metas = new ArrayList<Metas>();
	
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		if(role.equals("ADMIN")) return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
		return List.of(new SimpleGrantedAuthority("ROLE_USER"));
	}
	@Override
	public @Nullable String getPassword() {
		
		return senha;
	}
	@Override
	public String getUsername() {
		
		return email;
	}
	public Usuario(String email, String senha) {
		super();
		this.email = email;
		this.senha = senha;
	}
	
	
	
	
}
