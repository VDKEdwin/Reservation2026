package be.edwin.pid.repository;

import be.edwin.pid.model.Location;
import be.edwin.pid.model.Representation;
import be.edwin.pid.model.Show;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface RepresentationRepository extends CrudRepository<Representation, Long> {
    List<Representation> findByShow(Show show);
    List<Representation> findByLocation(Location location);
    List<Representation> findByWhen(LocalDateTime when);
}