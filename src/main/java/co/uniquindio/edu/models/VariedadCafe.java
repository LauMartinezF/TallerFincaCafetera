package co.uniquindio.edu.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Comment;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Variedad Café")
@Comment("Esto es una tabla de las variedades del café del Uberrimo")
public class VariedadCafe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "Nombre Café", nullable = false)
    @Comment("Nombre del café producido en el uberrimo")
    private String nombre;

    @Column (name = "Origen Café", nullable = false)
    @Comment("Origen del café producido en el uberrimo")
    private String origen;

    @Column (name = "Altitud Optima", nullable = false)
    @Comment("Altitud Optima del café producido en el uberrimo")
    private int altitudOptima;

}
