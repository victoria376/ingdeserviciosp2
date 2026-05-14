package ingdeservicios.ingdeserviciosp2;

import java.io.Serializable;
import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SourceType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "registros_parking")
public class RegistroParking_mvzc0002 implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private boolean entrada;
    private String matricula;

    // El valor lo gestiona la base de datos automáticamente
    @CreationTimestamp(source = SourceType.DB)
    private Timestamp hora;

    // Constructor vacío obligatorio para JPA
    public RegistroParking_mvzc0002() {
    }

    // Constructor con parámetros (sin id ni hora, ya que se autogeneran)
    public RegistroParking_mvzc0002(boolean entrada, String matricula) {
        this.entrada = entrada;
        this.matricula = matricula;
    }

    // --- GETTERS Y SETTERS ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public boolean isEntrada() { return entrada; }
    public void setEntrada(boolean entrada) { this.entrada = entrada; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public Timestamp getHora() { return hora; }
    public void setHora(Timestamp hora) { this.hora = hora; }
}