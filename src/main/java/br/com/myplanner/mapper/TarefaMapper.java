package br.com.myplanner.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import br.com.myplanner.dto.request.TarefaRequestDTO;
import br.com.myplanner.dto.response.TarefasResponse;
import br.com.myplanner.model.tarefa.Tarefas;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TarefaMapper {
	
	@Mapping(target = "id", ignore =true)
	Tarefas paraTarefaRequest(TarefaRequestDTO request);

	TarefasResponse paraTarefaResponse(Tarefas request);
	
	List<TarefasResponse> paraListaTarefaResponse(List<Tarefas> request);
	
}
