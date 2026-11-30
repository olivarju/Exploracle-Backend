package ca.sheridancollege.olivarju.services;

import java.util.List;

import ca.sheridancollege.olivarju.domains.Place;

public interface PlaceService {
	
	List<Place> getAllPlaces();
    Place addPlace(Place place);
}
