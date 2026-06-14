package org.example.modelechipamente.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EchipamentResponse {
    private Long id;
    private String nume;
    private String descriere;
    private boolean disponibil;
}
