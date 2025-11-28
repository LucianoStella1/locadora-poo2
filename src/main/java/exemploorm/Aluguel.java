package br.edu.ifrs.veranopolis.exemploorm;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "aluguel")
public class Aluguel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String status;
    private Integer quilometragemInicial;
    private Integer quilometragemFinal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id")
    private Veiculo veiculo;

    public Aluguel() {}

    public Aluguel(LocalDate dataInicio, LocalDate dataFim, String status,
                   Integer quilometragemInicial, Integer quilometragemFinal){
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.status = status;
        this.quilometragemInicial = quilometragemInicial;
        this.quilometragemFinal = quilometragemFinal;
    }

    // getters / setters
    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public LocalDate getDataInicio(){ return dataInicio; }
    public void setDataInicio(LocalDate d){ this.dataInicio = d; }
    public LocalDate getDataFim(){ return dataFim; }
    public void setDataFim(LocalDate d){ this.dataFim = d; }
    public String getStatus(){ return status; }
    public void setStatus(String s){ this.status = s; }
    public Integer getQuilometragemInicial(){ return quilometragemInicial; }
    public void setQuilometragemInicial(Integer q){ this.quilometragemInicial = q; }
    public Integer getQuilometragemFinal(){ return quilometragemFinal; }
    public void setQuilometragemFinal(Integer q){ this.quilometragemFinal = q; }
    public Usuario getUsuario(){ return usuario; }
    public void setUsuario(Usuario usuario){ this.usuario = usuario; }
    public Veiculo getVeiculo(){ return veiculo; }
    public void setVeiculo(Veiculo veiculo){ this.veiculo = veiculo; }

    @Override
    public String toString() {
        return "Aluguel{" + "id=" + id + ", dataInicio=" + dataInicio + ", dataFim=" + dataFim +
                ", status=" + status + ", quilometragemInicial=" + quilometragemInicial +
                ", quilometragemFinal=" + quilometragemFinal + '}';
    }
}