import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class Endereco {

    private String cep;
    @JsonProperty("logradouro")
    private String rua;
    private String bairro;
    private String localidade;
    private String uf;


}
