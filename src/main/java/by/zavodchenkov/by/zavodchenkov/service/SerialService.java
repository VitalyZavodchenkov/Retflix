package by.zavodchenkov.by.zavodchenkov.service;

import by.zavodchenkov.by.zavodchenkov.dto.SerialDTO;
import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import by.zavodchenkov.by.zavodchenkov.exception.SerialNotFoundException;
import by.zavodchenkov.by.zavodchenkov.mapper.SerialMapper;
import by.zavodchenkov.by.zavodchenkov.repository.SerialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SerialService {
    private final SerialRepository serialRepository;
    private final SerialMapper serialMapper;

    public void addSerial(SerialDTO serialDTO) {
        Serial serial = serialMapper.serialDTOtoSerial(serialDTO);
        serialRepository.save(serial);
    }

    public SerialDTO showSerialByID(Integer Id) {
        Optional<Serial> series = serialRepository.findById(Id);
        Serial serial = series.orElseThrow(()->new SerialNotFoundException("сериал с id:"+Id+"не существует"));
        return serialMapper.serialtoSerialDTO(serial);
    }

    public Page<SerialDTO> showSerials(String name, Pageable pageable){
        List<Serial> serials = serialRepository.searchSerial(name, pageable.getPageSize(), pageable.getOffset());
        List<SerialDTO> serialsDTO = serialMapper.toListSerialDTO(serials);
        return new PageImpl<>(serialsDTO, pageable, serialRepository.totalPageSize(name));
    }
}
