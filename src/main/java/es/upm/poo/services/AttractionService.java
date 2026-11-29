package es.upm.poo.services;

import es.upm.poo.data.model.Attraction;
import es.upm.poo.data.model.Zone;
import es.upm.poo.data.repositories.AttractionRepository;
import es.upm.poo.data.repositories.ZoneRepository;
import es.upm.poo.services.exceptions.NotFoundException;

import java.util.List;

public class AttractionService {

    private final AttractionRepository attractionRepository;
    private final ZoneRepository zoneRepository;

    public AttractionService(AttractionRepository attractionRepository, ZoneRepository zoneRepository) {
        this.attractionRepository = attractionRepository;
        this.zoneRepository = zoneRepository;
    }

    public Attraction create(Attraction attraction) {
        return this.attractionRepository.create(attraction);
    }

    public Attraction createInZone(Attraction attraction, Long zoneId) {
        Zone zone = this.zoneRepository.read(zoneId)
                .orElseThrow(() -> new NotFoundException("zone not found with id: " + zoneId));
        Attraction createdAttraction = this.attractionRepository.create(attraction);
        this.zoneRepository.addAttraction(zone, createdAttraction);
        return createdAttraction;
    }

    public List<Attraction> findAll() {
        return this.attractionRepository.findAll();
    }
}
