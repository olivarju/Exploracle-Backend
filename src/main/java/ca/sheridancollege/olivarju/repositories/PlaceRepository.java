package ca.sheridancollege.olivarju.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.olivarju.domains.Place;

@Repository
public interface PlaceRepository extends MongoRepository<Place, String> {

}
