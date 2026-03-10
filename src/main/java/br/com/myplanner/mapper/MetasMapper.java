package br.com.myplanner.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import br.com.myplanner.dto.request.MetasRequest;
import br.com.myplanner.dto.response.MetasResponse;
import br.com.myplanner.model.meta.Metas;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MetasMapper {

	@Mapping(target="id", ignore=true)
	Metas paraMetas(MetasRequest request);

	MetasResponse paraMetasResponse(Metas metas);

	List<MetasResponse> paraListaMetasResponse(List<Metas> metas);
}
