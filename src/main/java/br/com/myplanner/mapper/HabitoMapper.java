package br.com.myplanner.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import br.com.myplanner.dto.request.HabitoRequest;
import br.com.myplanner.dto.response.HabitosResponse;
import br.com.myplanner.model.habito.Habito;
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface HabitoMapper {

	@Mapping(target="id", ignore=true)
	Habito paraHabito(HabitoRequest requestDTO);


	HabitosResponse paraHabitosResponse(Habito habito);

	List<HabitosResponse> paraLisHabitosResponse(List<Habito> habito);

}
