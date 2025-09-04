package technical.test.api.representation;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class FlightRepresentation {
    //TODO add validation - min price - departure < arrival 
    private UUID id;
    private LocalDateTime departure;
    private LocalDateTime arrival;
    private double price;
    private AirportRepresentation origin;
    private AirportRepresentation destination;
    private String image;
}
