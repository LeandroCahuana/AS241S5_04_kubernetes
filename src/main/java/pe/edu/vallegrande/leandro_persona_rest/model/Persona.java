package pe.edu.vallegrande.leandro_persona_rest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("PERSONAS")
public class Persona {

    @Id
    private Long id;

    private String nombre;
    private String apellido;
    private String email;
}
