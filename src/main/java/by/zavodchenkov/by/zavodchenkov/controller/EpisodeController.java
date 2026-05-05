package by.zavodchenkov.by.zavodchenkov.controller;

import by.zavodchenkov.by.zavodchenkov.dto.EpisodeDTO;
import by.zavodchenkov.by.zavodchenkov.service.EpisodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequestMapping ("/episodes")
@RestController
@RequiredArgsConstructor
public class EpisodeController {
    private final EpisodeService episodeService;

    @GetMapping ("/{Id}")
    public EpisodeDTO getEpisode(@PathVariable Integer Id) {
        return episodeService.showEpisode(Id);

    }

    @PostMapping
    public void postEpisode(@RequestBody EpisodeDTO episodeDTO) {
        episodeService.addEpisode(episodeDTO);
    }
}
