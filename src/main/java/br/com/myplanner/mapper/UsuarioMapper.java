package br.com.myplanner.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import br.com.myplanner.dto.request.UsuarioRequest;
import br.com.myplanner.dto.response.UsuarioResponse;
import br.com.myplanner.model.usuario.Usuario;

@Mapper(componentModel= MappingConstants.ComponentModel.SPRING)
public interface UsuarioMapper {

	@Mapping(target="id",ignore = true)
	Usuario paraUsuario(UsuarioRequest request);
	
	UsuarioResponse paraUsuarioResponse(Usuario usuario);
	
	List<UsuarioResponse> paraListaUsuarioResponse(List<Usuario> usuario);
}
