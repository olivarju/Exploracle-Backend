package ca.sheridancollege.olivarju.domains;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import ca.sheridancollege.olivarju.controllers.GeoJsonLocation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "locations")
public class Place {

	@Id
    private String mongoId;

    @Field("id")
    private String id;

    private String userId;
    private String name;
    private String description;
    private String category;
    private String address;
    private List<String> photos;
    private GeoJsonLocation location;
}
