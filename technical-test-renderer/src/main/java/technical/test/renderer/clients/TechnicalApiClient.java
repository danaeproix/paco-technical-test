package technical.test.renderer.clients;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import technical.test.renderer.properties.TechnicalApiProperties;
import technical.test.renderer.viewmodels.FlightViewModel;

@Component
@Slf4j
public class TechnicalApiClient {

    private final TechnicalApiProperties technicalApiProperties;
    private final WebClient webClient;

    public TechnicalApiClient(TechnicalApiProperties technicalApiProperties, final WebClient.Builder webClientBuilder) {
        this.technicalApiProperties = technicalApiProperties;
        this.webClient = webClientBuilder.build();
    }

    public Flux<FlightViewModel> getFlights() {
        return webClient
                .get()
                .uri(technicalApiProperties.getUrl() + technicalApiProperties.getFlightPath())
                .retrieve()
                .bodyToFlux(FlightViewModel.class);
    }

    public Mono<FlightViewModel> createFlight(FlightViewModel flightViewModel)  {
        return webClient
                .post()
                .uri(technicalApiProperties.getUrl() + technicalApiProperties.getFlightPath())
                .bodyValue(flightViewModel)
                .retrieve()
                .bodyToMono(FlightViewModel.class);
    }

    public Flux<FlightViewModel> getFlights(Double minPrice, Double maxPrice, String origin, String destination) {
        UriComponentsBuilder builder = UriComponentsBuilder
                .fromHttpUrl(technicalApiProperties.getUrl() + technicalApiProperties.getFlightPath());
        //TODO better
        if (minPrice != null) {
            builder.queryParam("minPrice", minPrice);
        }
        if (maxPrice != null) {
            builder.queryParam("maxPrice", maxPrice);
        }
        if (origin != null && !origin.isEmpty()) {
            builder.queryParam("origin", origin);
        }
        if (destination != null && !destination.isEmpty()) {
            builder.queryParam("destination", destination);
        }

        return webClient.get()
                .uri(builder.toUriString())
                .retrieve()
                .bodyToFlux(FlightViewModel.class);
    }
}
