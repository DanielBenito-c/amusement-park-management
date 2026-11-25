package es.upm.poo.data.repositories;

import es.upm.poo.data.model.Attraction;
import es.upm.poo.data.model.Zone;

public interface ZoneRepository extends GenericRepository<Zone> {
    void addAttraction(Zone zone, Attraction createdAttraction);
}
