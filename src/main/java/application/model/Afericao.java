package application.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
@Table(name = "afericoes")
public class Afericao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_sensor", nullable = false)
    @JsonProperty("id_sensor")
    private String idSensor;

    @Column(nullable = false)
    private String unidade;

    @Column(nullable = false)
    private String valor;

    public Afericao() {}

    public Afericao(Long id, String idSensor, String unidade, String valor) {
        this.id = id;
        this.idSensor = idSensor;
        this.unidade = unidade;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIdSensor() {
        return idSensor;
    }

    public void setIdSensor(String idSensor) {
        this.idSensor = idSensor;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }
}
