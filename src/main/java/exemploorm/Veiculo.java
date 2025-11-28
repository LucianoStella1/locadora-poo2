package br.edu.ifrs.veranopolis.exemploorm;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "veiculo")
public class Veiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String placa;
    private String marca;
    private String modelo;
    private Integer ano;
    private String cor;

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Aluguel> alugueis = new ArrayList<>();

    public Veiculo() {}

    public Veiculo(String placa, String marca, String modelo, Integer ano, String cor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
    }

    // getters / setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getPlaca(){ return placa; }
    public void setPlaca(String placa){ this.placa = placa; }
    public String getMarca(){ return marca; }
    public void setMarca(String marca){ this.marca = marca; }
    public String getModelo(){ return modelo; }
    public void setModelo(String modelo){ this.modelo = modelo; }
    public Integer getAno(){ return ano; }
    public void setAno(Integer ano){ this.ano = ano; }
    public String getCor(){ return cor; }
    public void setCor(String cor){ this.cor = cor; }
    public List<Aluguel> getAlugueis(){ return alugueis; }
    public void setAlugueis(List<Aluguel> alugueis){ this.alugueis = alugueis; }

    @Override
    public String toString() {
        return "Veiculo{" + "id=" + id + ", placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + ", ano=" + ano + ", cor=" + cor + '}';
    }
}