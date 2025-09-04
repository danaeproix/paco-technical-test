package technical.test.api.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import technical.test.api.record.FlightRecord;
import technical.test.api.repository.FlightRepository;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FlightService {
    private final FlightRepository flightRepository;

    public Flux<FlightRecord> getAllFlights() {
        return flightRepository.findAll();
    }

    public Mono<FlightRecord> saveFlight(FlightRecord flightRecord) {
        if (flightRecord.getId() == null) {
            flightRecord.setId(UUID.randomUUID());
        }
        return flightRepository.save(flightRecord);
    }

    public Flux<FlightRecord> getFlights(Double minPrice, Double maxPrice, String origin, String destination) {
        // TODO should use criteria and custom repository
        return flightRepository.findAll().filter(f -> (minPrice == null || f.getPrice() >= minPrice) &&
                (maxPrice == null || f.getPrice() <= maxPrice) &&
                (origin == null || f.getOrigin().equalsIgnoreCase(origin)) &&
                (destination == null || f.getDestination().equalsIgnoreCase(destination)));}

}
