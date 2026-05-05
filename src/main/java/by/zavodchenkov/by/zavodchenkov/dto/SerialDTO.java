package by.zavodchenkov.by.zavodchenkov.dto;

import java.util.List;


public record SerialDTO(
        Integer id,
        String name,
        Integer ageRestriction,
        List<EpisodeDTO>episodes,
        Integer rate){

}
