package ca.sheridancollege.olivarju.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.sheridancollege.olivarju.domains.Place;
import ca.sheridancollege.olivarju.repositories.PlaceRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PlaceServiceImpl implements PlaceService {
	
	private final PlaceRepository placeRepository;

	@Override
	public List<Place> getAllPlaces() {
		return placeRepository.findAll();
	}

	@Override
	public Place addPlace(Place place) {
	    place.setMongoId(null);
	    if (place.getUserId() == null) {
	        place.setUserId("mock-user-1");
	    }
	    if (place.getPhotos() == null) {
	        place.setPhotos(List.of());
	    }
	    if (place.getLocation() != null && place.getLocation().getType() == null) {
	        place.getLocation().setType("Point");
	    }
	    return placeRepository.save(place);
	}

}
