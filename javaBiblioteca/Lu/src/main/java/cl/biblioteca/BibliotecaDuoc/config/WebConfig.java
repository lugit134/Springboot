import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

public class WebConfig {

    
    
    @Configuration
    public class WebClientConfig {
    
    
        @Bean
        public WebClient pokeApiWebClient(WebClient.Builder builder) {
            return builder.baseUrl("https://pokeapi.co/api/v2").build();
        }
    }

    
}
