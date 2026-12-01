
package br.com.faztudo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import java.math.BigDecimal;

@Entity
@Table(name = "servicos")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório!")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "A descrição é obrigatória!")
    @Column(nullable = false, length = 1000)
    private String descricao;

    @NotBlank(message = "A categoria é obrigatória!")
    @Column(nullable = false)
    private String categoria;

    @NotNull(message = "O preço é obrigatório!")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero!")
    @Column(nullable = false)
    private BigDecimal preco;

    @NotBlank(message = "O bairro é obrigatório!")
    @Column(nullable = false)
    private String bairro;

    @Column(nullable = false)
    private String status = "ABERTO";

    @ManyToOne
    @JoinColumn(name = "contratante_id", nullable = false)
    private Usuario contratante;

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Usuario getContratante() {
        return contratante;
    }

    public void setContratante(Usuario contratante) {
        this.contratante = contratante;
    }
}
