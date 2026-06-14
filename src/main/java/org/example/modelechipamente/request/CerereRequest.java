package org.example.modelechipamente.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.modelechipamente.model.StareCerere;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CerereRequest {
    private String data;
    private Long clientId;
    private Long echipamentId;
    private StareCerere stare;
}
