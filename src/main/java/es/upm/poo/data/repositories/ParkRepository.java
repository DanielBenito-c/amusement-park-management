package es.upm.poo.data.repositories;

import es.upm.poo.data.model.Park;
import es.upm.poo.data.model.Zone;

public interface ParkRepository extends GenericRepository<Park> {
    Zone addZone(Park park, String name, String theme);
}
