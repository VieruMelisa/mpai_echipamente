package org.example.modelechipamente.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClientResponse {
    private Long id;
    private String nume;
    private String email;
    private List<CerereResponse> cerere;

    public ClientResponse(Long id, String nume, String email) {
        this.id = id;
        this.nume = nume;
        this.email = email;
    }
}
