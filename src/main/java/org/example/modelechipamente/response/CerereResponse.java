package org.example.modelechipamente.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.modelechipamente.model.StareCerere;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CerereResponse {
    private Long id;
    private String data;
    private String numeClient;
    private String numeEchipament;
    private StareCerere stare;
}
