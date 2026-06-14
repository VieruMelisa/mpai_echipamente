package org.example.modelechipamente.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EchipamentRequest {
    private String nume;
    private String descriere;
    private boolean disponibil;
}
