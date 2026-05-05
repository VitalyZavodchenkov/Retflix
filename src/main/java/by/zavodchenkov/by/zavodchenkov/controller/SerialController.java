package by.zavodchenkov.by.zavodchenkov.controller;

import by.zavodchenkov.by.zavodchenkov.dto.SerialDTO;
import by.zavodchenkov.by.zavodchenkov.service.SerialGenerator;
import by.zavodchenkov.by.zavodchenkov.service.SerialService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin ("*")
@RequestMapping ("/serials")
@RestController
@RequiredArgsConstructor
public class SerialController {
    private final SerialService serialService;
    private final SerialGenerator serialGenerator;

    @GetMapping ("/{Id}")
    public SerialDTO getSerial(@PathVariable Integer Id) {
        return serialService.showSerialByID(Id);
    }

    @GetMapping
    public Page<SerialDTO> getSerialsByName(@RequestParam String name, Pageable pageable) {
        return serialService.showSerials(name, pageable);
    }

    @PostMapping
    public void postSerial(@RequestBody SerialDTO serialDTO) {
        serialService.addSerial(serialDTO);
    }

    @PostMapping ("/generate")
    public void generateSerial() {
        serialGenerator.generate();
    }


}
