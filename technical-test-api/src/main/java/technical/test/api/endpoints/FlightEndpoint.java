package technical.test.api.endpoints;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import technical.test.api.facade.FlightFacade;
import technical.test.api.representation.FlightRepresentation;

@RestController
@RequestMapping("/flight")
@RequiredArgsConstructor
public class FlightEndpoint {
    private final FlightFacade flightFacade;

    @GetMapping
    public Flux<FlightRepresentation> getFlights(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String destination
    ) {
        if (minPrice == null && maxPrice == null && origin == null && destination == null) {
            return flightFacade.getAllFlights();
        }
        return flightFacade.getFlights(minPrice, maxPrice, origin, destination);
    }

    @PostMapping
    public Mono<FlightRepresentation> createFlight(@Valid @RequestBody FlightRepresentation flightRep) {
        return flightFacade.createFlight(flightRep);
    }
}
