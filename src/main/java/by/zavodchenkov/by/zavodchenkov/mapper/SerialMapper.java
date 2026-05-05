package by.zavodchenkov.by.zavodchenkov.mapper;

import by.zavodchenkov.by.zavodchenkov.dto.SerialDTO;
import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper (componentModel ="spring",uses=EpisodeMapper.class)
public interface SerialMapper {
    Serial serialDTOtoSerial(SerialDTO serialDTO);
    SerialDTO serialtoSerialDTO(Serial serial);
    List<SerialDTO> toListSerialDTO(List<Serial> serials);
}
