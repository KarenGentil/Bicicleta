package br.com.bicicletaria.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "bicicleta")
public class Bicicleta implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "numero_serie", length = 17,nullable = false, unique = true )
    private String numeroSerie;
    @Column(length = 50, nullable = false)
    private String marca;
    @Column(length = 50, nullable = false)
    private String cor;
    @Column(nullable = false, name = "tamanho_aro")
    private int tamanhoAro;
    @Column(nullable = false)
    private double peso;
    @Column(nullable = false)
    private int marcha;
    @Column(length = 16, nullable = false)
    private String genero;
    @Column(nullable = false, name = "data_cadastro")
    private Date dataCadastro;
    @Column(length = 11, nullable = false, name = "faxa_etaria")
    private String faxaEtaria;
    @Column(length = 30,nullable = false)
    private String material;
    @Column(length = 60, nullable = false)
    private String descricao;
    @Column(length = 20, nullable = false)
    private String tipoFreio;
    @Column(length = 20, nullable = false)
    private String tipoPneu;

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getTamanhoAro() {
        return tamanhoAro;
    }

    public void setTamanhoAro(int tamanhoAro) {
        this.tamanhoAro = tamanhoAro;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getMarcha() {
        return marcha;
    }

    public void setMarcha(int marcha) {
        this.marcha = marcha;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public String getFaxaEtaria() {
        return faxaEtaria;
    }

    public void setFaxaEtaria(String faxaEtaria) {
        this.faxaEtaria = faxaEtaria;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipoFreio() {
        return tipoFreio;
    }

    public void setTipoFreio(String tipoFreio) {
        this.tipoFreio = tipoFreio;
    }

    public String getTipoPneu() {
        return tipoPneu;
    }

    public void setTipoPneu(String tipoPneu) {
        this.tipoPneu = tipoPneu;
    }

    public Long getId() {
        return id;
    }


}