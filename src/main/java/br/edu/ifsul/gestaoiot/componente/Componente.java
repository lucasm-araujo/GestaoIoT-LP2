package br.edu.ifsul.gestaoiot.componente;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
@Entity @Table(name="Componente")
public class Componente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 @Column(name="idComponente")
 private Integer id;
 @Column(name="nome", nullable=false, length=100)
 private String nome;
 @Column(name="tipo", nullable=false, length=100)
 private String tipo;
 @Column(name="fabricante", nullable=false, length=100)
 private String fabricante;
 @Column(name="modelo", nullable=false, length=100)
 private String modelo;
 @Column(name="quantidade_estoque", nullable=false)
 private Integer quantidadeEstoque;

 public Componente(DadosCadastroComponente dados) {
  this.nome = dados.nome();
  this.tipo = dados.tipo();
  this.fabricante = dados.fabricante();
  this.modelo = dados.modelo();
  this.quantidadeEstoque = dados.quantidadeEstoque();
 }

 public void atualiza(DadosAlteraComponente dados) {
  if (dados.nome() != null) this.nome = dados.nome();
  if (dados.tipo() != null) this.tipo = dados.tipo();
  if (dados.fabricante() != null) this.fabricante = dados.fabricante();
  if (dados.modelo() != null) this.modelo = dados.modelo();
  if (dados.quantidadeEstoque() != null) this.quantidadeEstoque = dados.quantidadeEstoque();
 }
}
