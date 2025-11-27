// RM564317 - Brayan dos Santos Sousa
package com.fiap.ddd.model;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "DDD_SUB_ALUNOS")
public class AlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CODIGO")
    private Long codigo;

    @NotBlank
    private String nome;

    @NotNull
    @Positive
    private Integer idade;

    @NotNull
    @PastOrPresent
    @Column(name="DATA_DE_NASCIMENTO")
    private LocalDate dataDeNascimento;

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long c) { this.codigo = c; }
    public String getNome() { return nome; }
    public void setNome(String n) { this.nome = n; }
    public Integer getIdade() { return idade; }
    public void setIdade(Integer i) { this.idade = i; }
    public LocalDate getDataDeNascimento() { return dataDeNascimento; }
    public void setDataDeNascimento(LocalDate d) { this.dataDeNascimento = d; }
}
