package by.zavodchenkov.by.zavodchenkov.service;

import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import by.zavodchenkov.by.zavodchenkov.repository.SerialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SerialGenerator {
    private final SerialRepository serialRepository;
    public void generate(){
        for (int i = 0; i < 1000000; i++) {
            String name = "serial" + i;
            Serial mySerial = new Serial();
            mySerial.setName(name);
            serialRepository.save(mySerial);
        }
    };
}
