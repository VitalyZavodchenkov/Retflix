package by.zavodchenkov.by.zavodchenkov.service;

import by.zavodchenkov.by.zavodchenkov.dto.EpisodeDTO;
import by.zavodchenkov.by.zavodchenkov.entity.Episode;
import by.zavodchenkov.by.zavodchenkov.entity.Serial;
import by.zavodchenkov.by.zavodchenkov.exception.EpisodeNotFountException;
import by.zavodchenkov.by.zavodchenkov.mapper.EpisodeMapper;
import by.zavodchenkov.by.zavodchenkov.repository.EpisodeRepository;
import by.zavodchenkov.by.zavodchenkov.repository.SerialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EpisodeService {
    private final EpisodeMapper episodeMapper;
    private final EpisodeRepository episodeRepository;
    private final SerialRepository serialRepository;

    public void addEpisode(EpisodeDTO episodeDTO) {
        Serial serial = serialRepository.findById(episodeDTO.serialID()).get();
        Episode episode = episodeMapper.episodeDTOtoEpisode(episodeDTO);
        if (serial.getEpisodes().size() != 0) {
            serial.setRate(serial.getRate() + episode.getRate() / serial.getEpisodes().size());
        }
        episodeRepository.save(episode);
    }

    public EpisodeDTO showEpisode(Integer Id) {
        Optional<Episode> episodes = episodeRepository.findById(Id);
        Episode episode = episodes.orElseThrow(() -> new EpisodeNotFountException("эпизод с id:" + Id + "не существует"));
        return episodeMapper.episodetoEpisodeDTO(episode);
    }

}
