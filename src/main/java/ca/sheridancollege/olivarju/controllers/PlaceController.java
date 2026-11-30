package ca.sheridancollege.olivarju.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.sheridancollege.olivarju.domains.Place;
import ca.sheridancollege.olivarju.services.PlaceService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/places")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class PlaceController {
	
	private final PlaceService placeService;

    @GetMapping
    public ResponseEntity<List<Place>> getAllPlaces() {
        return ResponseEntity.ok(placeService.getAllPlaces());
    }

    @PostMapping
    public ResponseEntity<Place> addPlace(@RequestBody Place place) {
        return new ResponseEntity<>(placeService.addPlace(place), HttpStatus.CREATED);
    }

}
