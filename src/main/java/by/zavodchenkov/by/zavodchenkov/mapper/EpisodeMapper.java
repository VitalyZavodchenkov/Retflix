package by.zavodchenkov.by.zavodchenkov.mapper;

import by.zavodchenkov.by.zavodchenkov.dto.EpisodeDTO;
import by.zavodchenkov.by.zavodchenkov.entity.Episode;
import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EpisodeMapper {
    @Mapping(target = "serial", source = "serialID")
    Episode episodeDTOtoEpisode(EpisodeDTO episodeDTO);

    @Mapping(target = "serialID", source = "serial")
    EpisodeDTO episodetoEpisodeDTO(Episode episode);

    default Serial toSerial(Integer serialID) {
        Serial serial = new Serial();
        serial.setId(serialID);
        return serial;
    }

    default Integer toSerialID(Serial serial) {
        return serial.getId();
    }

}
